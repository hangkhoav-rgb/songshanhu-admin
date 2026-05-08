package com.songshanhu.admin.web.controller.biz;

import java.util.List;
import jakarta.validation.constraints.NotNull;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.songshanhu.admin.biz.user.domain.BizUser;
import com.songshanhu.admin.biz.user.service.IBizUserService;
import com.songshanhu.admin.common.annotation.Log;
import com.songshanhu.admin.common.core.controller.BaseController;
import com.songshanhu.admin.common.core.domain.AjaxResult;
import com.songshanhu.admin.common.core.page.TableDataInfo;
import com.songshanhu.admin.common.enums.BusinessType;

@Validated
@RestController
@RequestMapping("/biz/user")
public class BizUserController extends BaseController
{
    private final IBizUserService bizUserService;

    public BizUserController(IBizUserService bizUserService)
    {
        this.bizUserService = bizUserService;
    }

    @PreAuthorize("@ss.hasPermi('biz:user:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizUser query)
    {
        startPage();
        List<BizUser> list = bizUserService.selectBizUserList(query);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('biz:user:query')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Long id)
    {
        return AjaxResult.success(bizUserService.selectBizUserById(id));
    }

    @Log(title = "业务用户管理", businessType = BusinessType.UPDATE)
    @PreAuthorize("@ss.hasPermi('biz:user:ban')")
    @PutMapping("/ban")
    public AjaxResult ban(@Validated @RequestBody PunishReq req)
    {
        return toAjax(bizUserService.ban(req.getUserId(), req.getReason()));
    }

    @Log(title = "业务用户管理", businessType = BusinessType.UPDATE)
    @PreAuthorize("@ss.hasPermi('biz:user:unban')")
    @PutMapping("/unban")
    public AjaxResult unban(@Validated @RequestBody PunishReq req)
    {
        return toAjax(bizUserService.unban(req.getUserId(), req.getReason()));
    }

    public static class PunishReq
    {
        @NotNull
        private Long userId;

        private String reason;

        public Long getUserId()
        {
            return userId;
        }

        public void setUserId(Long userId)
        {
            this.userId = userId;
        }

        public String getReason()
        {
            return reason;
        }

        public void setReason(String reason)
        {
            this.reason = reason;
        }
    }
}

