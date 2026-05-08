package com.songshanhu.admin.system.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import jakarta.validation.Validator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import com.songshanhu.admin.common.annotation.DataScope;
import com.songshanhu.admin.common.constant.UserConstants;
import com.songshanhu.admin.common.core.domain.entity.SysRole;
import com.songshanhu.admin.common.core.domain.entity.SysUser;
import com.songshanhu.admin.common.exception.ServiceException;
import com.songshanhu.admin.common.utils.SecurityUtils;
import com.songshanhu.admin.common.utils.StringUtils;
import com.songshanhu.admin.common.utils.bean.BeanValidators;
import com.songshanhu.admin.common.utils.spring.SpringUtils;
import com.songshanhu.admin.system.domain.SysPost;
import com.songshanhu.admin.system.domain.SysUserPost;
import com.songshanhu.admin.system.domain.SysUserRole;
import com.songshanhu.admin.system.mapper.SysPostMapper;
import com.songshanhu.admin.system.mapper.SysRoleMapper;
import com.songshanhu.admin.system.mapper.SysUserMapper;
import com.songshanhu.admin.system.mapper.SysUserPostMapper;
import com.songshanhu.admin.system.mapper.SysUserRoleMapper;
import com.songshanhu.admin.system.service.ISysConfigService;
import com.songshanhu.admin.system.service.ISysDeptService;
import com.songshanhu.admin.system.service.ISysUserService;

/**
 * 鐢ㄦ埛 涓氬姟灞傚鐞?
 * 
 * @author songshanhu
 */
@Service
public class SysUserServiceImpl implements ISysUserService
{
    private static final Logger log = LoggerFactory.getLogger(SysUserServiceImpl.class);

    @Autowired
    private SysUserMapper userMapper;

    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private SysPostMapper postMapper;

    @Autowired
    private SysUserRoleMapper userRoleMapper;

    @Autowired
    private SysUserPostMapper userPostMapper;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private ISysDeptService deptService;

    @Autowired
    protected Validator validator;

    /**
     * 鏍规嵁鏉′欢鍒嗛〉鏌ヨ鐢ㄦ埛鍒楄〃
     * 
     * @param user 鐢ㄦ埛淇℃伅
     * @return 鐢ㄦ埛淇℃伅闆嗗悎淇℃伅
     */
    @Override
    @DataScope(deptAlias = "d", userAlias = "u")
    public List<SysUser> selectUserList(SysUser user)
    {
        return userMapper.selectUserList(user);
    }

    /**
     * 鏍规嵁鏉′欢鍒嗛〉鏌ヨ宸插垎閰嶇敤鎴疯鑹插垪琛?
     * 
     * @param user 鐢ㄦ埛淇℃伅
     * @return 鐢ㄦ埛淇℃伅闆嗗悎淇℃伅
     */
    @Override
    @DataScope(deptAlias = "d", userAlias = "u")
    public List<SysUser> selectAllocatedList(SysUser user)
    {
        return userMapper.selectAllocatedList(user);
    }

    /**
     * 鏍规嵁鏉′欢鍒嗛〉鏌ヨ鏈垎閰嶇敤鎴疯鑹插垪琛?
     * 
     * @param user 鐢ㄦ埛淇℃伅
     * @return 鐢ㄦ埛淇℃伅闆嗗悎淇℃伅
     */
    @Override
    @DataScope(deptAlias = "d", userAlias = "u")
    public List<SysUser> selectUnallocatedList(SysUser user)
    {
        return userMapper.selectUnallocatedList(user);
    }

    /**
     * 閫氳繃鐢ㄦ埛鍚嶆煡璇㈢敤鎴?
     * 
     * @param userName 鐢ㄦ埛鍚?
     * @return 鐢ㄦ埛瀵硅薄淇℃伅
     */
    @Override
    public SysUser selectUserByUserName(String userName)
    {
        return userMapper.selectUserByUserName(userName);
    }

    /**
     * 閫氳繃鐢ㄦ埛ID鏌ヨ鐢ㄦ埛
     * 
     * @param userId 鐢ㄦ埛ID
     * @return 鐢ㄦ埛瀵硅薄淇℃伅
     */
    @Override
    public SysUser selectUserById(Long userId)
    {
        return userMapper.selectUserById(userId);
    }

    /**
     * 鏌ヨ鐢ㄦ埛鎵€灞炶鑹茬粍
     * 
     * @param userName 鐢ㄦ埛鍚?
     * @return 缁撴灉
     */
    @Override
    public String selectUserRoleGroup(String userName)
    {
        List<SysRole> list = roleMapper.selectRolesByUserName(userName);
        if (CollectionUtils.isEmpty(list))
        {
            return StringUtils.EMPTY;
        }
        return list.stream().map(SysRole::getRoleName).collect(Collectors.joining(","));
    }

    /**
     * 鏌ヨ鐢ㄦ埛鎵€灞炲矖浣嶇粍
     * 
     * @param userName 鐢ㄦ埛鍚?
     * @return 缁撴灉
     */
    @Override
    public String selectUserPostGroup(String userName)
    {
        List<SysPost> list = postMapper.selectPostsByUserName(userName);
        if (CollectionUtils.isEmpty(list))
        {
            return StringUtils.EMPTY;
        }
        return list.stream().map(SysPost::getPostName).collect(Collectors.joining(","));
    }

    /**
     * 鏍￠獙鐢ㄦ埛鍚嶇О鏄惁鍞竴
     * 
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    @Override
    public boolean checkUserNameUnique(SysUser user)
    {
        Long userId = StringUtils.isNull(user.getUserId()) ? -1L : user.getUserId();
        SysUser info = userMapper.checkUserNameUnique(user.getUserName());
        if (StringUtils.isNotNull(info) && info.getUserId().longValue() != userId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 鏍￠獙鎵嬫満鍙风爜鏄惁鍞竴
     *
     * @param user 鐢ㄦ埛淇℃伅
     * @return
     */
    @Override
    public boolean checkPhoneUnique(SysUser user)
    {
        Long userId = StringUtils.isNull(user.getUserId()) ? -1L : user.getUserId();
        SysUser info = userMapper.checkPhoneUnique(user.getPhonenumber());
        if (StringUtils.isNotNull(info) && info.getUserId().longValue() != userId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 鏍￠獙email鏄惁鍞竴
     *
     * @param user 鐢ㄦ埛淇℃伅
     * @return
     */
    @Override
    public boolean checkEmailUnique(SysUser user)
    {
        Long userId = StringUtils.isNull(user.getUserId()) ? -1L : user.getUserId();
        SysUser info = userMapper.checkEmailUnique(user.getEmail());
        if (StringUtils.isNotNull(info) && info.getUserId().longValue() != userId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 鏍￠獙鐢ㄦ埛鏄惁鍏佽鎿嶄綔
     * 
     * @param user 鐢ㄦ埛淇℃伅
     */
    @Override
    public void checkUserAllowed(SysUser user)
    {
        if (StringUtils.isNotNull(user.getUserId()) && user.isAdmin())
        {
            throw new ServiceException("涓嶅厑璁告搷浣滆秴绾х鐞嗗憳鐢ㄦ埛");
        }
    }

    /**
     * 鏍￠獙鐢ㄦ埛鏄惁鏈夋暟鎹潈闄?
     * 
     * @param userId 鐢ㄦ埛id
     */
    @Override
    public void checkUserDataScope(Long userId)
    {
        if (!SecurityUtils.isAdmin())
        {
            SysUser user = new SysUser();
            user.setUserId(userId);
            List<SysUser> users = SpringUtils.getAopProxy(this).selectUserList(user);
            if (StringUtils.isEmpty(users))
            {
                throw new ServiceException("没有权限访问用户数据");
            }
        }
    }

    /**
     * 鏂板淇濆瓨鐢ㄦ埛淇℃伅
     * 
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    @Override
    @Transactional
    public int insertUser(SysUser user)
    {
        // 鏂板鐢ㄦ埛淇℃伅
        int rows = userMapper.insertUser(user);
        // 鏂板鐢ㄦ埛宀椾綅鍏宠仈
        insertUserPost(user);
        // 鏂板鐢ㄦ埛涓庤鑹茬鐞?
        insertUserRole(user);
        return rows;
    }

    /**
     * 娉ㄥ唽鐢ㄦ埛淇℃伅
     * 
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    @Override
    public boolean registerUser(SysUser user)
    {
        return userMapper.insertUser(user) > 0;
    }

    /**
     * 淇敼淇濆瓨鐢ㄦ埛淇℃伅
     * 
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    @Override
    @Transactional
    public int updateUser(SysUser user)
    {
        Long userId = user.getUserId();
        // 鍒犻櫎鐢ㄦ埛涓庤鑹插叧鑱?
        userRoleMapper.deleteUserRoleByUserId(userId);
        // 鏂板鐢ㄦ埛涓庤鑹茬鐞?
        insertUserRole(user);
        // 鍒犻櫎鐢ㄦ埛涓庡矖浣嶅叧鑱?
        userPostMapper.deleteUserPostByUserId(userId);
        // 鏂板鐢ㄦ埛涓庡矖浣嶇鐞?
        insertUserPost(user);
        return userMapper.updateUser(user);
    }

    /**
     * 鐢ㄦ埛鎺堟潈瑙掕壊
     * 
     * @param userId 鐢ㄦ埛ID
     * @param roleIds 瑙掕壊缁?
     */
    @Override
    @Transactional
    public void insertUserAuth(Long userId, Long[] roleIds)
    {
        userRoleMapper.deleteUserRoleByUserId(userId);
        insertUserRole(userId, roleIds);
    }

    /**
     * 淇敼鐢ㄦ埛鐘舵€?
     * 
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    @Override
    public int updateUserStatus(SysUser user)
    {
        return userMapper.updateUserStatus(user.getUserId(), user.getStatus());
    }

    /**
     * 淇敼鐢ㄦ埛鍩烘湰淇℃伅
     * 
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    @Override
    public int updateUserProfile(SysUser user)
    {
        return userMapper.updateUser(user);
    }

    /**
     * 淇敼鐢ㄦ埛澶村儚
     * 
     * @param userId 鐢ㄦ埛ID
     * @param avatar 澶村儚鍦板潃
     * @return 缁撴灉
     */
    @Override
    public boolean updateUserAvatar(Long userId, String avatar)
    {
        return userMapper.updateUserAvatar(userId, avatar) > 0;
    }

    /**
     * 鏇存柊鐢ㄦ埛鐧诲綍淇℃伅锛圛P鍜岀櫥褰曟椂闂达級
     * 
     * @param userId 鐢ㄦ埛ID
     * @param loginIp 鐧诲綍IP鍦板潃
     * @param loginDate 鐧诲綍鏃堕棿
     * @return 缁撴灉
     */
    public void updateLoginInfo(Long userId, String loginIp, Date loginDate)
    {
        userMapper.updateLoginInfo(userId, loginIp, loginDate);
    }

    /**
     * 閲嶇疆鐢ㄦ埛瀵嗙爜
     * 
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    @Override
    public int resetPwd(SysUser user)
    {
        return userMapper.resetUserPwd(user.getUserId(), user.getPassword());
    }

    /**
     * 閲嶇疆鐢ㄦ埛瀵嗙爜
     * 
     * @param userId 鐢ㄦ埛ID
     * @param password 瀵嗙爜
     * @return 缁撴灉
     */
    @Override
    public int resetUserPwd(Long userId, String password)
    {
        return userMapper.resetUserPwd(userId, password);
    }

    /**
     * 鏂板鐢ㄦ埛瑙掕壊淇℃伅
     * 
     * @param user 鐢ㄦ埛瀵硅薄
     */
    public void insertUserRole(SysUser user)
    {
        this.insertUserRole(user.getUserId(), user.getRoleIds());
    }

    /**
     * 鏂板鐢ㄦ埛宀椾綅淇℃伅
     * 
     * @param user 鐢ㄦ埛瀵硅薄
     */
    public void insertUserPost(SysUser user)
    {
        Long[] posts = user.getPostIds();
        if (StringUtils.isNotEmpty(posts))
        {
            // 鏂板鐢ㄦ埛涓庡矖浣嶇鐞?
            List<SysUserPost> list = new ArrayList<SysUserPost>(posts.length);
            for (Long postId : posts)
            {
                SysUserPost up = new SysUserPost();
                up.setUserId(user.getUserId());
                up.setPostId(postId);
                list.add(up);
            }
            userPostMapper.batchUserPost(list);
        }
    }

    /**
     * 鏂板鐢ㄦ埛瑙掕壊淇℃伅
     * 
     * @param userId 鐢ㄦ埛ID
     * @param roleIds 瑙掕壊缁?
     */
    public void insertUserRole(Long userId, Long[] roleIds)
    {
        if (StringUtils.isNotEmpty(roleIds))
        {
            // 鏂板鐢ㄦ埛涓庤鑹茬鐞?
            List<SysUserRole> list = new ArrayList<SysUserRole>(roleIds.length);
            for (Long roleId : roleIds)
            {
                SysUserRole ur = new SysUserRole();
                ur.setUserId(userId);
                ur.setRoleId(roleId);
                list.add(ur);
            }
            userRoleMapper.batchUserRole(list);
        }
    }

    /**
     * 閫氳繃鐢ㄦ埛ID鍒犻櫎鐢ㄦ埛
     * 
     * @param userId 鐢ㄦ埛ID
     * @return 缁撴灉
     */
    @Override
    @Transactional
    public int deleteUserById(Long userId)
    {
        // 鍒犻櫎鐢ㄦ埛涓庤鑹插叧鑱?
        userRoleMapper.deleteUserRoleByUserId(userId);
        // 鍒犻櫎鐢ㄦ埛涓庡矖浣嶈〃
        userPostMapper.deleteUserPostByUserId(userId);
        return userMapper.deleteUserById(userId);
    }

    /**
     * 鎵归噺鍒犻櫎鐢ㄦ埛淇℃伅
     * 
     * @param userIds 闇€瑕佸垹闄ょ殑鐢ㄦ埛ID
     * @return 缁撴灉
     */
    @Override
    @Transactional
    public int deleteUserByIds(Long[] userIds)
    {
        for (Long userId : userIds)
        {
            checkUserAllowed(new SysUser(userId));
            checkUserDataScope(userId);
        }
        // 鍒犻櫎鐢ㄦ埛涓庤鑹插叧鑱?
        userRoleMapper.deleteUserRole(userIds);
        // 鍒犻櫎鐢ㄦ埛涓庡矖浣嶅叧鑱?
        userPostMapper.deleteUserPost(userIds);
        return userMapper.deleteUserByIds(userIds);
    }

    /**
     * 瀵煎叆鐢ㄦ埛鏁版嵁
     * 
     * @param userList 鐢ㄦ埛鏁版嵁鍒楄〃
     * @param isUpdateSupport 鏄惁鏇存柊鏀寔锛屽鏋滃凡瀛樺湪锛屽垯杩涜鏇存柊鏁版嵁
     * @param operName 鎿嶄綔鐢ㄦ埛
     * @return 缁撴灉
     */
    @Override
    public String importUser(List<SysUser> userList, Boolean isUpdateSupport, String operName)
    {
        if (StringUtils.isNull(userList) || userList.size() == 0)
        {
            throw new ServiceException("导入用户数据不能为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (SysUser user : userList)
        {
            try
            {
                // 楠岃瘉鏄惁瀛樺湪杩欎釜鐢ㄦ埛
                SysUser u = userMapper.selectUserByUserName(user.getUserName());
                if (StringUtils.isNull(u))
                {
                    BeanValidators.validateWithException(validator, user);
                    deptService.checkDeptDataScope(user.getDeptId());
                    String password = configService.selectConfigByKey("sys.user.initPassword");
                    user.setPassword(SecurityUtils.encryptPassword(password));
                    user.setCreateBy(operName);
                    userMapper.insertUser(user);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、账号 " + user.getUserName() + " 导入成功");
                }
                else if (isUpdateSupport)
                {
                    BeanValidators.validateWithException(validator, user);
                    checkUserAllowed(u);
                    checkUserDataScope(u.getUserId());
                    deptService.checkDeptDataScope(user.getDeptId());
                    user.setUserId(u.getUserId());
                    user.setDeptId(u.getDeptId());
                    user.setUpdateBy(operName);
                    userMapper.updateUser(user);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、账号 " + user.getUserName() + " 更新成功");
                }
                else
                {
                    failureNum++;
                    failureMsg.append("<br/>" + failureNum + "、账号 " + user.getUserName() + " 已存在");
                }
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、账号 " + user.getUserName() + " 导入失败：";
                failureMsg.append(msg + e.getMessage());
                log.error(msg, e);
            }
        }
        if (failureNum > 0)
        {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        }
        else
        {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }
}

