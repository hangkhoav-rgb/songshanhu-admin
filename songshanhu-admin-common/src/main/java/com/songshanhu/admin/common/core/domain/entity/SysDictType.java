package com.songshanhu.admin.common.core.domain.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.songshanhu.admin.common.annotation.Excel;
import com.songshanhu.admin.common.annotation.Excel.ColumnType;
import com.songshanhu.admin.common.core.domain.BaseEntity;

/**
 * 瀛楀吀绫诲瀷琛?sys_dict_type
 * 
 * @author songshanhu
 */
public class SysDictType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 瀛楀吀涓婚敭 */
    @Excel(name = "瀛楀吀涓婚敭", cellType = ColumnType.NUMERIC)
    private Long dictId;

    /** 瀛楀吀鍚嶇О */
    @Excel(name = "瀛楀吀鍚嶇О")
    private String dictName;

    /** 瀛楀吀绫诲瀷 */
    @Excel(name = "瀛楀吀绫诲瀷")
    private String dictType;

    /** 状态（0正常 1停用） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getDictId()
    {
        return dictId;
    }

    public void setDictId(Long dictId)
    {
        this.dictId = dictId;
    }

    @NotBlank(message = "字典名称不能为空")
    @Size(min = 0, max = 100, message = "字典名称长度不能超过100个字符")
    public String getDictName()
    {
        return dictName;
    }

    public void setDictName(String dictName)
    {
        this.dictName = dictName;
    }

    @NotBlank(message = "字典类型不能为空")
    @Size(min = 0, max = 100, message = "字典类型长度不能超过100个字符")
    @Pattern(regexp = "^[a-z][a-z0-9_]*$", message = "字典类型必须以字母开头，且只能由小写字母、数字、下划线组成")
    public String getDictType()
    {
        return dictType;
    }

    public void setDictType(String dictType)
    {
        this.dictType = dictType;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("dictId", getDictId())
            .append("dictName", getDictName())
            .append("dictType", getDictType())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}

