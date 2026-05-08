package com.songshanhu.admin.web.controller.system;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.songshanhu.admin.common.config.SongshanhuAdminConfig;
import com.songshanhu.admin.common.core.domain.AjaxResult;
import com.songshanhu.admin.common.core.domain.entity.SysUser;
import com.songshanhu.admin.common.utils.SecurityUtils;
import com.songshanhu.admin.common.utils.StringUtils;
import com.songshanhu.admin.system.service.ISysUserService;

/**
 * 棣栭〉
 *
 * @author songshanhu
 */
@RestController
public class SysIndexController
{
    /** 绯荤粺鍩虹閰嶇疆 */
    @Autowired
    private SongshanhuAdminConfig adminConfig;

    @Autowired
    private ISysUserService userService;

    /**
     * 璁块棶棣栭〉锛屾彁绀鸿
     */
    @RequestMapping("/")
    public String index()
    {
        return StringUtils.format("欢迎使用{}，当前版本：v{}，请通过前端地址访问。", adminConfig.getName(), adminConfig.getVersion());
    }

    /**
     * 瑙ｉ攣灞忓箷
     */
    @PostMapping("/unlockscreen")
    public AjaxResult unlockScreen(@RequestBody Map<String, String> body)
    {
        String password = body.get("password");
        if (StringUtils.isEmpty(password))
        {
            return AjaxResult.error("瀵嗙爜涓嶈兘涓虹┖");
        }
        String username = SecurityUtils.getUsername();
        SysUser user = userService.selectUserByUserName(username);
        if (user == null)
        {
            return AjaxResult.error("服务端超时，请重新登录");
        }
        if (!SecurityUtils.matchesPassword(password, user.getPassword()))
        {
            return AjaxResult.error("瀵嗙爜閿欒锛岃閲嶆柊杈撳叆");
        }

        return AjaxResult.success("瑙ｉ攣鎴愬姛");
    }
}

