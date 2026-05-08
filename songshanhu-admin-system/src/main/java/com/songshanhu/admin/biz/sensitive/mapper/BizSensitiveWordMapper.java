package com.songshanhu.admin.biz.sensitive.mapper;

import java.util.List;
import com.songshanhu.admin.biz.sensitive.domain.BizSensitiveWord;

public interface BizSensitiveWordMapper
{
    public List<BizSensitiveWord> selectBizSensitiveWordList(BizSensitiveWord query);

    public BizSensitiveWord selectBizSensitiveWordById(Long id);

    public int insertBizSensitiveWord(BizSensitiveWord word);

    public int updateBizSensitiveWord(BizSensitiveWord word);

    public int deleteBizSensitiveWordByIds(Long[] ids);
}

