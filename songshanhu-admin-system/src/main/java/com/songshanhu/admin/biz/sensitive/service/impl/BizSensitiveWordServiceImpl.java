package com.songshanhu.admin.biz.sensitive.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.songshanhu.admin.biz.sensitive.domain.BizSensitiveWord;
import com.songshanhu.admin.biz.sensitive.mapper.BizSensitiveWordMapper;
import com.songshanhu.admin.biz.sensitive.service.IBizSensitiveWordService;
import com.songshanhu.admin.common.utils.SecurityUtils;

@Service
public class BizSensitiveWordServiceImpl implements IBizSensitiveWordService
{
    private final BizSensitiveWordMapper bizSensitiveWordMapper;

    public BizSensitiveWordServiceImpl(BizSensitiveWordMapper bizSensitiveWordMapper)
    {
        this.bizSensitiveWordMapper = bizSensitiveWordMapper;
    }

    @Override
    public List<BizSensitiveWord> selectBizSensitiveWordList(BizSensitiveWord query)
    {
        return bizSensitiveWordMapper.selectBizSensitiveWordList(query);
    }

    @Override
    public BizSensitiveWord selectBizSensitiveWordById(Long id)
    {
        return bizSensitiveWordMapper.selectBizSensitiveWordById(id);
    }

    @Override
    public int insertBizSensitiveWord(BizSensitiveWord word)
    {
        word.setCreateBy(SecurityUtils.getUsername());
        return bizSensitiveWordMapper.insertBizSensitiveWord(word);
    }

    @Override
    public int updateBizSensitiveWord(BizSensitiveWord word)
    {
        word.setUpdateBy(SecurityUtils.getUsername());
        return bizSensitiveWordMapper.updateBizSensitiveWord(word);
    }

    @Override
    public int deleteBizSensitiveWordByIds(Long[] ids)
    {
        return bizSensitiveWordMapper.deleteBizSensitiveWordByIds(ids);
    }
}

