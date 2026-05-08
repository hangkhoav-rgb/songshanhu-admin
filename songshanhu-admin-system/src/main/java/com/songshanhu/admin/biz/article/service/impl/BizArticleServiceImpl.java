package com.songshanhu.admin.biz.article.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import com.songshanhu.admin.biz.article.domain.BizArticle;
import com.songshanhu.admin.biz.article.domain.BizArticleReview;
import com.songshanhu.admin.biz.article.mapper.BizArticleMapper;
import com.songshanhu.admin.biz.article.mapper.BizArticleReviewMapper;
import com.songshanhu.admin.biz.article.service.IBizArticleService;
import com.songshanhu.admin.common.utils.SecurityUtils;

@Service
public class BizArticleServiceImpl implements IBizArticleService
{
    private final BizArticleMapper bizArticleMapper;
    private final BizArticleReviewMapper bizArticleReviewMapper;

    public BizArticleServiceImpl(BizArticleMapper bizArticleMapper, BizArticleReviewMapper bizArticleReviewMapper)
    {
        this.bizArticleMapper = bizArticleMapper;
        this.bizArticleReviewMapper = bizArticleReviewMapper;
    }

    @Override
    public List<BizArticle> selectBizArticleList(BizArticle query)
    {
        return bizArticleMapper.selectBizArticleList(query);
    }

    @Override
    public BizArticle selectBizArticleById(Long id)
    {
        return bizArticleMapper.selectBizArticleById(id);
    }

    @Override
    public int offline(Long articleId, String reason)
    {
        BizArticle a = new BizArticle();
        a.setId(articleId);
        a.setStatus(0);
        int rows = bizArticleMapper.updateBizArticleStatus(a);
        BizArticleReview r = new BizArticleReview();
        r.setArticleId(articleId);
        r.setReviewer(SecurityUtils.getUsername());
        r.setResult("OFFLINE");
        r.setReason(StringUtils.hasText(reason) ? reason : "下架");
        bizArticleReviewMapper.insertBizArticleReview(r);
        return rows;
    }

    @Override
    public int review(Long articleId, boolean approved, String reason)
    {
        BizArticleReview r = new BizArticleReview();
        r.setArticleId(articleId);
        r.setReviewer(SecurityUtils.getUsername());
        if (approved)
        {
            r.setResult("APPROVED");
            r.setReason(StringUtils.hasText(reason) ? reason : "通过");
            bizArticleReviewMapper.insertBizArticleReview(r);
            return 1;
        }
        r.setResult("REJECTED");
        r.setReason(StringUtils.hasText(reason) ? reason : "驳回");
        bizArticleReviewMapper.insertBizArticleReview(r);
        BizArticle a = new BizArticle();
        a.setId(articleId);
        a.setStatus(0);
        return bizArticleMapper.updateBizArticleStatus(a);
    }

    @Override
    public List<BizArticleReview> selectBizArticleReviewList(BizArticleReview query)
    {
        return bizArticleReviewMapper.selectBizArticleReviewList(query);
    }

    @Override
    public List<BizArticleReview> selectPendingBizArticleReviewList(BizArticleReview query)
    {
        return bizArticleReviewMapper.selectPendingBizArticleReviewList(query);
    }
}
