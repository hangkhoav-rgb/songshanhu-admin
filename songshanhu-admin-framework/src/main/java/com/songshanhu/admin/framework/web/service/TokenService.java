package com.songshanhu.admin.framework.web.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.songshanhu.admin.common.constant.CacheConstants;
import com.songshanhu.admin.common.constant.Constants;
import com.songshanhu.admin.common.core.domain.model.LoginUser;
import com.songshanhu.admin.common.core.redis.RedisCache;
import com.songshanhu.admin.common.utils.ServletUtils;
import com.songshanhu.admin.common.utils.StringUtils;
import com.songshanhu.admin.common.utils.http.UserAgentUtils;
import com.songshanhu.admin.common.utils.ip.AddressUtils;
import com.songshanhu.admin.common.utils.ip.IpUtils;
import com.songshanhu.admin.common.utils.uuid.IdUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import jakarta.servlet.http.HttpServletRequest;

/**
 * token楠岃瘉澶勭悊
 * 
 * @author songshanhu
 */
@Component
public class TokenService
{
    private static final Logger log = LoggerFactory.getLogger(TokenService.class);

    // 浠ょ墝鑷畾涔夋爣璇?
    @Value("${token.header}")
    private String header;

    // 浠ょ墝绉橀挜
    @Value("${token.secret}")
    private String secret;

    // 浠ょ墝鏈夋晥鏈燂紙榛樿30鍒嗛挓锛?
    @Value("${token.expireTime}")
    private int expireTime;

    protected static final long MILLIS_SECOND = 1000;

    protected static final long MILLIS_MINUTE = 60 * MILLIS_SECOND;

    private static final Long MILLIS_MINUTE_TWENTY = 20 * 60 * 1000L;

    @Autowired
    private RedisCache redisCache;

    /**
     * 鑾峰彇鐢ㄦ埛韬唤淇℃伅
     * 
     * @return 鐢ㄦ埛淇℃伅
     */
    public LoginUser getLoginUser(HttpServletRequest request)
    {
        // 鑾峰彇璇锋眰鎼哄甫鐨勪护鐗?
        String token = getToken(request);
        if (StringUtils.isNotEmpty(token))
        {
            try
            {
                Claims claims = parseToken(token);
                // 瑙ｆ瀽瀵瑰簲鐨勬潈闄愪互鍙婄敤鎴蜂俊鎭?
                String uuid = (String) claims.get(Constants.LOGIN_USER_KEY);
                String userKey = getTokenKey(uuid);
                LoginUser user = redisCache.getCacheObject(userKey);
                return user;
            }
            catch (Exception e)
            {
                log.error("鑾峰彇鐢ㄦ埛淇℃伅寮傚父'{}'", e.getMessage());
            }
        }
        return null;
    }

    /**
     * 璁剧疆鐢ㄦ埛韬唤淇℃伅
     */
    public void setLoginUser(LoginUser loginUser)
    {
        if (StringUtils.isNotNull(loginUser) && StringUtils.isNotEmpty(loginUser.getToken()))
        {
            refreshToken(loginUser);
        }
    }

    /**
     * 鍒犻櫎鐢ㄦ埛韬唤淇℃伅
     */
    public void delLoginUser(String token)
    {
        if (StringUtils.isNotEmpty(token))
        {
            String userKey = getTokenKey(token);
            redisCache.deleteObject(userKey);
        }
    }

    /**
     * 鍒涘缓浠ょ墝
     * 
     * @param loginUser 鐢ㄦ埛淇℃伅
     * @return 浠ょ墝
     */
    public String createToken(LoginUser loginUser)
    {
        String token = IdUtils.fastUUID();
        loginUser.setToken(token);
        setUserAgent(loginUser);
        refreshToken(loginUser);

        Map<String, Object> claims = new HashMap<>();
        claims.put(Constants.LOGIN_USER_KEY, token);
        claims.put(Constants.JWT_USERNAME, loginUser.getUsername());
        return createToken(claims);
    }

    /**
     * 楠岃瘉浠ょ墝鏈夋晥鏈燂紝鐩稿樊涓嶈冻20鍒嗛挓锛岃嚜鍔ㄥ埛鏂扮紦瀛?
     * 
     * @param loginUser 鐧诲綍淇℃伅
     * @return 浠ょ墝
     */
    public void verifyToken(LoginUser loginUser)
    {
        long expireTime = loginUser.getExpireTime();
        long currentTime = System.currentTimeMillis();
        if (expireTime - currentTime <= MILLIS_MINUTE_TWENTY)
        {
            refreshToken(loginUser);
        }
    }

    /**
     * 鍒锋柊浠ょ墝鏈夋晥鏈?
     * 
     * @param loginUser 鐧诲綍淇℃伅
     */
    public void refreshToken(LoginUser loginUser)
    {
        loginUser.setLoginTime(System.currentTimeMillis());
        loginUser.setExpireTime(loginUser.getLoginTime() + expireTime * MILLIS_MINUTE);
        // 鏍规嵁uuid灏唋oginUser缂撳瓨
        String userKey = getTokenKey(loginUser.getToken());
        redisCache.setCacheObject(userKey, loginUser, expireTime, TimeUnit.MINUTES);
    }

    /**
     * 璁剧疆鐢ㄦ埛浠ｇ悊淇℃伅
     * 
     * @param loginUser 鐧诲綍淇℃伅
     */
    public void setUserAgent(LoginUser loginUser)
    {
        String userAgent = ServletUtils.getRequest().getHeader("User-Agent");
        String ip = IpUtils.getIpAddr();
        loginUser.setIpaddr(ip);
        loginUser.setLoginLocation(AddressUtils.getRealAddressByIP(ip));
        loginUser.setBrowser(UserAgentUtils.getBrowser(userAgent));
        loginUser.setOs(UserAgentUtils.getOperatingSystem(userAgent));
    }

    /**
     * 浠庢暟鎹０鏄庣敓鎴愪护鐗?
     *
     * @param claims 鏁版嵁澹版槑
     * @return 浠ょ墝
     */
    private String createToken(Map<String, Object> claims)
    {
        String token = Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS512, secret).compact();
        return token;
    }

    /**
     * 浠庝护鐗屼腑鑾峰彇鏁版嵁澹版槑
     *
     * @param token 浠ょ墝
     * @return 鏁版嵁澹版槑
     */
    private Claims parseToken(String token)
    {
        return Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * 浠庝护鐗屼腑鑾峰彇鐢ㄦ埛鍚?
     *
     * @param token 浠ょ墝
     * @return 鐢ㄦ埛鍚?
     */
    public String getUsernameFromToken(String token)
    {
        Claims claims = parseToken(token);
        return claims.getSubject();
    }

    /**
     * 鑾峰彇璇锋眰token
     *
     * @param request
     * @return token
     */
    private String getToken(HttpServletRequest request)
    {
        String token = request.getHeader(header);
        if (StringUtils.isNotEmpty(token) && token.startsWith(Constants.TOKEN_PREFIX))
        {
            token = token.replace(Constants.TOKEN_PREFIX, "");
        }
        return token;
    }

    private String getTokenKey(String uuid)
    {
        return CacheConstants.LOGIN_TOKEN_KEY + uuid;
    }

    /**
     * 瑙掕壊鏉冮檺鍙樻洿鍚庯紝鍒锋柊鎵€鏈夋寔鏈夎瑙掕壊鐨勫湪绾跨敤鎴锋潈闄?
     *
     * @param roleId            鍙樻洿鐨勮鑹睮D
     * @param permissionService 鏉冮檺鏈嶅姟
     */
    public void refreshPermissionByRoleId(Long roleId, SysPermissionService permissionService)
    {
        // 鎵弿鎵€鏈夊湪绾?token
        String pattern = CacheConstants.LOGIN_TOKEN_KEY + "*";
        Collection<String> keys = redisCache.keys(pattern);
        if (keys == null || keys.isEmpty())
        {
            return;
        }
        for (String key : keys)
        {
            LoginUser loginUser = redisCache.getCacheObject(key);
            if (loginUser == null || loginUser.getUser() == null || loginUser.getUser().isAdmin())
            {
                // 绠＄悊鍛樻嫢鏈夋墍鏈夋潈闄愶紝璺宠繃
                continue;
            }
            // 鍒ゆ柇璇ョ敤鎴锋槸鍚︽嫢鏈夋瑙掕壊
            boolean hasRole = loginUser.getUser().getRoles() != null
                    && loginUser.getUser().getRoles().stream().anyMatch(r -> roleId.equals(r.getRoleId()));
            if (!hasRole)
            {
                continue;
            }
            // 鍒锋柊鏉冮檺缂撳瓨
            loginUser.setPermissions(permissionService.getMenuPermission(loginUser.getUser()));
            refreshToken(loginUser);
            log.info("角色[{}]权限变更，已刷新在线用户[{}]的权限缓存", roleId, loginUser.getUsername());
        }
    }
}

