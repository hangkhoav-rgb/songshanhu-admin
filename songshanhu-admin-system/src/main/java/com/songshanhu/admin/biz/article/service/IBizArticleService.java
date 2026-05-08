package com.songshanhu.admin.biz.article.service;

import java.util.List;
import com.songshanhu.admin.biz.article.domain.BizArticle;
import com.songshanhu.admin.biz.article.domain.BizArticleReview;

public interface IBizArticleService
{
    public List<BizArticle> selectBizArticleList(BizArticle query);

    public BizArticle selectBizArticleById(Long id);

    public int offline(Long articleId, String reason);

    public int review(Long articleId, boolean approved, String reason);

    public List<BizArticleReview> selectBizArticleReviewList(BizArticleReview query);

    public List<BizArticleReview> selectPendingBizArticleReviewList(BizArticleReview query);
}
