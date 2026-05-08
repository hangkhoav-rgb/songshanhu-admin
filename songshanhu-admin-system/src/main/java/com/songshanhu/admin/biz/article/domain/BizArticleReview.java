package com.songshanhu.admin.biz.article.domain;

import com.songshanhu.admin.common.core.domain.BaseEntity;

public class BizArticleReview extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private Long articleId;

    private String reviewer;

    private String result;

    private String reason;

    private Integer hitLevel;

    private String hitWords;

    private String articleTitle;

    private String authorName;

    private Integer articleStatus;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getArticleId()
    {
        return articleId;
    }

    public void setArticleId(Long articleId)
    {
        this.articleId = articleId;
    }

    public String getReviewer()
    {
        return reviewer;
    }

    public void setReviewer(String reviewer)
    {
        this.reviewer = reviewer;
    }

    public String getResult()
    {
        return result;
    }

    public void setResult(String result)
    {
        this.result = result;
    }

    public String getReason()
    {
        return reason;
    }

    public void setReason(String reason)
    {
        this.reason = reason;
    }

    public Integer getHitLevel()
    {
        return hitLevel;
    }

    public void setHitLevel(Integer hitLevel)
    {
        this.hitLevel = hitLevel;
    }

    public String getHitWords()
    {
        return hitWords;
    }

    public void setHitWords(String hitWords)
    {
        this.hitWords = hitWords;
    }

    public String getArticleTitle()
    {
        return articleTitle;
    }

    public void setArticleTitle(String articleTitle)
    {
        this.articleTitle = articleTitle;
    }

    public String getAuthorName()
    {
        return authorName;
    }

    public void setAuthorName(String authorName)
    {
        this.authorName = authorName;
    }

    public Integer getArticleStatus()
    {
        return articleStatus;
    }

    public void setArticleStatus(Integer articleStatus)
    {
        this.articleStatus = articleStatus;
    }
}
