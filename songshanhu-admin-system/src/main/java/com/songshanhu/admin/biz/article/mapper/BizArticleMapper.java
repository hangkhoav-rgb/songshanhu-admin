package com.songshanhu.admin.biz.article.mapper;

import java.util.List;
import com.songshanhu.admin.biz.article.domain.BizArticle;

public interface BizArticleMapper
{
    public List<BizArticle> selectBizArticleList(BizArticle query);

    public BizArticle selectBizArticleById(Long id);

    public int updateBizArticleStatus(BizArticle article);
}

