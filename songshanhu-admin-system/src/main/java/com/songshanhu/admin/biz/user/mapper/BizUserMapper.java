package com.songshanhu.admin.biz.user.mapper;

import java.util.List;
import com.songshanhu.admin.biz.user.domain.BizUser;

public interface BizUserMapper
{
    public List<BizUser> selectBizUserList(BizUser query);

    public BizUser selectBizUserById(Long id);
}

