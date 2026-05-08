package com.songshanhu.admin.web.controller.system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.songshanhu.admin.common.core.controller.BaseController;
import com.songshanhu.admin.common.core.domain.AjaxResult;
import com.songshanhu.admin.common.core.domain.model.RegisterBody;
import com.songshanhu.admin.common.utils.StringUtils;
import com.songshanhu.admin.framework.web.service.SysRegisterService;
import com.songshanhu.admin.system.service.ISysConfigService;

/**
 * 娉ㄥ唽楠岃瘉
 * 
 * @author songshanhu
 */
@RestController
public class SysRegisterController extends BaseController
{
    @Autowired
    private SysRegisterService registerService;

    @Autowired
    private ISysConfigService configService;

    @PostMapping("/register")
    public AjaxResult register(@RequestBody RegisterBody user)
    {
        if (!("true".equals(configService.selectConfigByKey("sys.account.registerUser"))))
        {
            return error("褰撳墠绯荤粺娌℃湁寮€鍚敞鍐屽姛鑳斤紒");
        }
        String msg = registerService.register(user);
        return StringUtils.isEmpty(msg) ? success() : error(msg);
    }
}

