package com.songshanhu.admin.biz.user.domain;

import java.util.Date;
import com.songshanhu.admin.common.core.domain.BaseEntity;

public class BizUserPunishLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private Long userId;

    private String action;

    private String reason;

    private Date banEndTime;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public String getAction()
    {
        return action;
    }

    public void setAction(String action)
    {
        this.action = action;
    }

    public String getReason()
    {
        return reason;
    }

    public void setReason(String reason)
    {
        this.reason = reason;
    }

    public Date getBanEndTime()
    {
        return banEndTime;
    }

    public void setBanEndTime(Date banEndTime)
    {
        this.banEndTime = banEndTime;
    }
}
