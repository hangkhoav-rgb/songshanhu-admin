package com.songshanhu.admin.web.controller.biz;

import java.util.List;
import jakarta.validation.constraints.NotNull;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.songshanhu.admin.biz.article.domain.BizArticle;
import com.songshanhu.admin.biz.article.domain.BizArticleReview;
import com.songshanhu.admin.biz.article.service.IBizArticleService;
import com.songshanhu.admin.common.annotation.Log;
import com.songshanhu.admin.common.core.controller.BaseController;
import com.songshanhu.admin.common.core.domain.AjaxResult;
import com.songshanhu.admin.common.core.page.TableDataInfo;
import com.songshanhu.admin.common.enums.BusinessType;

@Validated
@RestController
@RequestMapping("/biz/article")
public class BizArticleController extends BaseController
{
    private final IBizArticleService bizArticleService;

    public BizArticleController(IBizArticleService bizArticleService)
    {
        this.bizArticleService = bizArticleService;
    }

    @PreAuthorize("@ss.hasPermi('biz:article:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizArticle query)
    {
        startPage();
        List<BizArticle> list = bizArticleService.selectBizArticleList(query);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('biz:article:query')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Long id)
    {
        return AjaxResult.success(bizArticleService.selectBizArticleById(id));
    }

    @PreAuthorize("@ss.hasPermi('biz:article:query')")
    @GetMapping("/review/list")
    public TableDataInfo reviewList(BizArticleReview query)
    {
        startPage();
        List<BizArticleReview> list = bizArticleService.selectBizArticleReviewList(query);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('biz:article:query')")
    @GetMapping("/review/pending")
    public TableDataInfo pendingReviewList(BizArticleReview query)
    {
        startPage();
        List<BizArticleReview> list = bizArticleService.selectPendingBizArticleReviewList(query);
        return getDataTable(list);
    }

    @Log(title = "文章管理", businessType = BusinessType.UPDATE)
    @PreAuthorize("@ss.hasPermi('biz:article:review')")
    @PutMapping("/review")
    public AjaxResult review(@Validated @RequestBody ReviewReq req)
    {
        return toAjax(bizArticleService.review(req.getArticleId(), Boolean.TRUE.equals(req.getApproved()), req.getReason()));
    }

    @Log(title = "文章管理", businessType = BusinessType.UPDATE)
    @PreAuthorize("@ss.hasPermi('biz:article:offline')")
    @PutMapping("/offline")
    public AjaxResult offline(@Validated @RequestBody OfflineReq req)
    {
        return toAjax(bizArticleService.offline(req.getArticleId(), req.getReason()));
    }

    public static class ReviewReq
    {
        @NotNull
        private Long articleId;

        @NotNull
        private Boolean approved;

        private String reason;

        public Long getArticleId()
        {
            return articleId;
        }

        public void setArticleId(Long articleId)
        {
            this.articleId = articleId;
        }

        public Boolean getApproved()
        {
            return approved;
        }

        public void setApproved(Boolean approved)
        {
            this.approved = approved;
        }

        public String getReason()
        {
            return reason;
        }

        public void setReason(String reason)
        {
            this.reason = reason;
        }
    }

    public static class OfflineReq
    {
        @NotNull
        private Long articleId;

        private String reason;

        public Long getArticleId()
        {
            return articleId;
        }

        public void setArticleId(Long articleId)
        {
            this.articleId = articleId;
        }

        public String getReason()
        {
            return reason;
        }

        public void setReason(String reason)
        {
            this.reason = reason;
        }
    }
}
