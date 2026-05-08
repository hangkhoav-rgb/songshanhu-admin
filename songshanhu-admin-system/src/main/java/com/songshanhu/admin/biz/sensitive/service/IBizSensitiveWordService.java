package com.songshanhu.admin.biz.sensitive.service;

import java.util.List;
import com.songshanhu.admin.biz.sensitive.domain.BizSensitiveWord;

public interface IBizSensitiveWordService
{
    public List<BizSensitiveWord> selectBizSensitiveWordList(BizSensitiveWord query);

    public BizSensitiveWord selectBizSensitiveWordById(Long id);

    public int insertBizSensitiveWord(BizSensitiveWord word);

    public int updateBizSensitiveWord(BizSensitiveWord word);

    public int deleteBizSensitiveWordByIds(Long[] ids);
}

