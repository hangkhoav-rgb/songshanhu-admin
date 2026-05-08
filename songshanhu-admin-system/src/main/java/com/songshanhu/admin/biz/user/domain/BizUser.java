package com.songshanhu.admin.biz.user.domain;

import java.util.Date;
import com.songshanhu.admin.common.core.domain.BaseEntity;

public class BizUser extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private String username;

    private String nickname;

    private String avatar;

    private String gender;

    private String bio;

    private String email;

    private String role;

    private Integer banned;

    private Date banEndTime;

    private String banReason;

    private String keyword;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getUsername()
    {
        return username;
    }

    public void setUsername(String username)
    {
        this.username = username;
    }

    public String getNickname()
    {
        return nickname;
    }

    public void setNickname(String nickname)
    {
        this.nickname = nickname;
    }

    public String getAvatar()
    {
        return avatar;
    }

    public void setAvatar(String avatar)
    {
        this.avatar = avatar;
    }

    public String getGender()
    {
        return gender;
    }

    public void setGender(String gender)
    {
        this.gender = gender;
    }

    public String getBio()
    {
        return bio;
    }

    public void setBio(String bio)
    {
        this.bio = bio;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getRole()
    {
        return role;
    }

    public void setRole(String role)
    {
        this.role = role;
    }

    public Integer getBanned()
    {
        return banned;
    }

    public void setBanned(Integer banned)
    {
        this.banned = banned;
    }

    public Date getBanEndTime()
    {
        return banEndTime;
    }

    public void setBanEndTime(Date banEndTime)
    {
        this.banEndTime = banEndTime;
    }

    public String getBanReason()
    {
        return banReason;
    }

    public void setBanReason(String banReason)
    {
        this.banReason = banReason;
    }

    public String getKeyword()
    {
        return keyword;
    }

    public void setKeyword(String keyword)
    {
        this.keyword = keyword;
    }
}
