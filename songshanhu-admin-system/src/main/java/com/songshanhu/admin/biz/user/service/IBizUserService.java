package com.songshanhu.admin.biz.user.service;

import java.util.List;
import com.songshanhu.admin.biz.user.domain.BizUser;

public interface IBizUserService
{
    public List<BizUser> selectBizUserList(BizUser query);

    public BizUser selectBizUserById(Long id);

    public int ban(Long userId, String reason);

    public int unban(Long userId, String reason);
}

