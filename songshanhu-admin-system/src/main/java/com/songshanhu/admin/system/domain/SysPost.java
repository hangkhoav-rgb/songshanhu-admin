package com.songshanhu.admin.system.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.songshanhu.admin.common.annotation.Excel;
import com.songshanhu.admin.common.annotation.Excel.ColumnType;
import com.songshanhu.admin.common.core.domain.BaseEntity;

/**
 * 宀椾綅琛?sys_post
 * 
 * @author songshanhu
 */
public class SysPost extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 宀椾綅搴忓彿 */
    @Excel(name = "宀椾綅搴忓彿", cellType = ColumnType.NUMERIC)
    private Long postId;

    /** 宀椾綅缂栫爜 */
    @Excel(name = "宀椾綅缂栫爜")
    private String postCode;

    /** 宀椾綅鍚嶇О */
    @Excel(name = "宀椾綅鍚嶇О")
    private String postName;

    /** 宀椾綅鎺掑簭 */
    @Excel(name = "宀椾綅鎺掑簭")
    private Integer postSort;

    /** 状态（0正常 1停用） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    /** 鐢ㄦ埛鏄惁瀛樺湪姝ゅ矖浣嶆爣璇?榛樿涓嶅瓨鍦?*/
    private boolean flag = false;

    public Long getPostId()
    {
        return postId;
    }

    public void setPostId(Long postId)
    {
        this.postId = postId;
    }

    @NotBlank(message = "岗位编码不能为空")
    @Size(min = 0, max = 64, message = "岗位编码长度不能超过64个字符")
    public String getPostCode()
    {
        return postCode;
    }

    public void setPostCode(String postCode)
    {
        this.postCode = postCode;
    }

    @NotBlank(message = "岗位名称不能为空")
    @Size(min = 0, max = 50, message = "岗位名称长度不能超过50个字符")
    public String getPostName()
    {
        return postName;
    }

    public void setPostName(String postName)
    {
        this.postName = postName;
    }

    @NotNull(message = "显示顺序不能为空")
    public Integer getPostSort()
    {
        return postSort;
    }

    public void setPostSort(Integer postSort)
    {
        this.postSort = postSort;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public boolean isFlag()
    {
        return flag;
    }

    public void setFlag(boolean flag)
    {
        this.flag = flag;
    }
    
    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("postId", getPostId())
            .append("postCode", getPostCode())
            .append("postName", getPostName())
            .append("postSort", getPostSort())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}

