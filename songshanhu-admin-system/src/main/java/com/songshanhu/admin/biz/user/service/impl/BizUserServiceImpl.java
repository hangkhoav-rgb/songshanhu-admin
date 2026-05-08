package com.songshanhu.admin.biz.user.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import com.songshanhu.admin.biz.user.domain.BizUser;
import com.songshanhu.admin.biz.user.domain.BizUserPunishLog;
import com.songshanhu.admin.biz.user.mapper.BizUserMapper;
import com.songshanhu.admin.biz.user.mapper.BizUserPunishLogMapper;
import com.songshanhu.admin.biz.user.service.IBizUserService;
import com.songshanhu.admin.common.utils.SecurityUtils;

@Service
public class BizUserServiceImpl implements IBizUserService
{
    private final BizUserMapper bizUserMapper;
    private final BizUserPunishLogMapper bizUserPunishLogMapper;

    public BizUserServiceImpl(BizUserMapper bizUserMapper, BizUserPunishLogMapper bizUserPunishLogMapper)
    {
        this.bizUserMapper = bizUserMapper;
        this.bizUserPunishLogMapper = bizUserPunishLogMapper;
    }

    @Override
    public List<BizUser> selectBizUserList(BizUser query)
    {
        return bizUserMapper.selectBizUserList(query);
    }

    @Override
    public BizUser selectBizUserById(Long id)
    {
        return bizUserMapper.selectBizUserById(id);
    }

    @Override
    public int ban(Long userId, String reason)
    {
        BizUserPunishLog log = new BizUserPunishLog();
        log.setUserId(userId);
        log.setAction("BAN");
        log.setReason(StringUtils.hasText(reason) ? reason : "封禁");
        log.setCreateBy(SecurityUtils.getUsername());
        return bizUserPunishLogMapper.insertBizUserPunishLog(log);
    }

    @Override
    public int unban(Long userId, String reason)
    {
        BizUserPunishLog log = new BizUserPunishLog();
        log.setUserId(userId);
        log.setAction("UNBAN");
        log.setReason(StringUtils.hasText(reason) ? reason : "解封");
        log.setCreateBy(SecurityUtils.getUsername());
        return bizUserPunishLogMapper.insertBizUserPunishLog(log);
    }
}

