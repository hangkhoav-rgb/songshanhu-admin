package com.songshanhu.admin.biz.article.mapper;

import java.util.List;
import com.songshanhu.admin.biz.article.domain.BizArticleReview;

public interface BizArticleReviewMapper
{
    public int insertBizArticleReview(BizArticleReview review);

    public List<BizArticleReview> selectBizArticleReviewList(BizArticleReview query);

    public List<BizArticleReview> selectPendingBizArticleReviewList(BizArticleReview query);
}
