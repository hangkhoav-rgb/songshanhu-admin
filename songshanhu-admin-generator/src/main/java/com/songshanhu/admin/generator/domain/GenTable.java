package com.songshanhu.admin.generator.domain;

import java.util.List;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.apache.commons.lang3.ArrayUtils;
import com.songshanhu.admin.common.constant.GenConstants;
import com.songshanhu.admin.common.core.domain.BaseEntity;
import com.songshanhu.admin.common.utils.StringUtils;

/**
 * 涓氬姟琛?gen_table
 * 
 * @author songshanhu
 */
public class GenTable extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 缂栧彿 */
    private Long tableId;

    /** 琛ㄥ悕绉?*/
    @NotBlank(message = "表名称不能为空")
    private String tableName;

    /** 琛ㄦ弿杩?*/
    @NotBlank(message = "表描述不能为空")
    private String tableComment;

    /** 鍏宠仈鐖惰〃鐨勮〃鍚?*/
    private String subTableName;

    /** 鏈〃鍏宠仈鐖惰〃鐨勫閿悕 */
    private String subTableFkName;

    /** 瀹炰綋绫诲悕绉?棣栧瓧姣嶅ぇ鍐? */
    @NotBlank(message = "实体类名称不能为空")
    private String className;

    /** 浣跨敤鐨勬ā鏉匡紙crud鍗曡〃鎿嶄綔 tree鏍戣〃鎿嶄綔 sub涓诲瓙琛ㄦ搷浣滐級 */
    private String tplCategory;

    /** 鍓嶇绫诲瀷锛坋lement-ui妯＄増 element-plus妯＄増 element-plus-typescript妯＄増锛?*/
    private String tplWebType;

    /** 鐢熸垚鍖呰矾寰?*/
    @NotBlank(message = "生成包路径不能为空")
    private String packageName;

    /** 鐢熸垚妯″潡鍚?*/
    @NotBlank(message = "生成模块名不能为空")
    private String moduleName;

    /** 鐢熸垚涓氬姟鍚?*/
    @NotBlank(message = "生成业务名不能为空")
    private String businessName;

    /** 鐢熸垚鍔熻兘鍚?*/
    @NotBlank(message = "生成功能名不能为空")
    private String functionName;

    /** 鐢熸垚浣滆€?*/
    @NotBlank(message = "作者不能为空")
    private String functionAuthor;

    /** 琛ㄥ崟甯冨眬锛堝崟鍒?鍙屽垪 涓夊垪锛?*/
    private Integer formColNum;

    /** 鐢熸垚浠ｇ爜鏂瑰紡锛?zip鍘嬬缉鍖?1鑷畾涔夎矾寰勶級 */
    private String genType;

    /** 鐢熸垚璺緞锛堜笉濉粯璁ら」鐩矾寰勶級 */
    private String genPath;

    /** 涓婚敭淇℃伅 */
    private GenTableColumn pkColumn;

    /** 瀛愯〃淇℃伅 */
    private GenTable subTable;

    /** 琛ㄥ垪淇℃伅 */
    @Valid
    private List<GenTableColumn> columns;

    /** 鍏跺畠鐢熸垚閫夐」 */
    private String options;

    /** 鏍戠紪鐮佸瓧娈?*/
    private String treeCode;

    /** 鏍戠埗缂栫爜瀛楁 */
    private String treeParentCode;

    /** 鏍戝悕绉板瓧娈?*/
    private String treeName;

    /** 涓婄骇鑿滃崟ID瀛楁 */
    private Long parentMenuId;

    /** 涓婄骇鑿滃崟鍚嶇О瀛楁 */
    private String parentMenuName;

    /** 鏄惁鐢熸垚璇︽儏椤?*/
    private boolean isView;

    public Long getTableId()
    {
        return tableId;
    }

    public void setTableId(Long tableId)
    {
        this.tableId = tableId;
    }

    public String getTableName()
    {
        return tableName;
    }

    public void setTableName(String tableName)
    {
        this.tableName = tableName;
    }

    public String getTableComment()
    {
        return tableComment;
    }

    public void setTableComment(String tableComment)
    {
        this.tableComment = tableComment;
    }

    public String getSubTableName()
    {
        return subTableName;
    }

    public void setSubTableName(String subTableName)
    {
        this.subTableName = subTableName;
    }

    public String getSubTableFkName()
    {
        return subTableFkName;
    }

    public void setSubTableFkName(String subTableFkName)
    {
        this.subTableFkName = subTableFkName;
    }

    public String getClassName()
    {
        return className;
    }

    public void setClassName(String className)
    {
        this.className = className;
    }

    public String getTplCategory()
    {
        return tplCategory;
    }

    public void setTplCategory(String tplCategory)
    {
        this.tplCategory = tplCategory;
    }

    public String getTplWebType()
    {
        return tplWebType;
    }

    public void setTplWebType(String tplWebType)
    {
        this.tplWebType = tplWebType;
    }

    public String getPackageName()
    {
        return packageName;
    }

    public void setPackageName(String packageName)
    {
        this.packageName = packageName;
    }

    public String getModuleName()
    {
        return moduleName;
    }

    public void setModuleName(String moduleName)
    {
        this.moduleName = moduleName;
    }

    public String getBusinessName()
    {
        return businessName;
    }

    public void setBusinessName(String businessName)
    {
        this.businessName = businessName;
    }

    public String getFunctionName()
    {
        return functionName;
    }

    public void setFunctionName(String functionName)
    {
        this.functionName = functionName;
    }

    public String getFunctionAuthor()
    {
        return functionAuthor;
    }

    public void setFunctionAuthor(String functionAuthor)
    {
        this.functionAuthor = functionAuthor;
    }

    public Integer getFormColNum()
    {
        return formColNum;
    }

    public void setFormColNum(Integer formColNum)
    {
        this.formColNum = formColNum;
    }

    public String getGenType()
    {
        return genType;
    }

    public void setGenType(String genType)
    {
        this.genType = genType;
    }

    public String getGenPath()
    {
        return genPath;
    }

    public void setGenPath(String genPath)
    {
        this.genPath = genPath;
    }

    public GenTableColumn getPkColumn()
    {
        return pkColumn;
    }

    public void setPkColumn(GenTableColumn pkColumn)
    {
        this.pkColumn = pkColumn;
    }

    public GenTable getSubTable()
    {
        return subTable;
    }

    public void setSubTable(GenTable subTable)
    {
        this.subTable = subTable;
    }

    public List<GenTableColumn> getColumns()
    {
        return columns;
    }

    public void setColumns(List<GenTableColumn> columns)
    {
        this.columns = columns;
    }

    public String getOptions()
    {
        return options;
    }

    public void setOptions(String options)
    {
        this.options = options;
    }

    public String getTreeCode()
    {
        return treeCode;
    }

    public void setTreeCode(String treeCode)
    {
        this.treeCode = treeCode;
    }

    public String getTreeParentCode()
    {
        return treeParentCode;
    }

    public void setTreeParentCode(String treeParentCode)
    {
        this.treeParentCode = treeParentCode;
    }

    public String getTreeName()
    {
        return treeName;
    }

    public void setTreeName(String treeName)
    {
        this.treeName = treeName;
    }

    public Long getParentMenuId()
    {
        return parentMenuId;
    }

    public void setParentMenuId(Long parentMenuId)
    {
        this.parentMenuId = parentMenuId;
    }

    public String getParentMenuName()
    {
        return parentMenuName;
    }

    public void setParentMenuName(String parentMenuName)
    {
        this.parentMenuName = parentMenuName;
    }

    public boolean isView()
    {
        return isView;
    }

    public void setView(boolean isView)
    {
        this.isView = isView;
    }

    public boolean isSub()
    {
        return isSub(this.tplCategory);
    }

    public static boolean isSub(String tplCategory)
    {
        return tplCategory != null && StringUtils.equals(GenConstants.TPL_SUB, tplCategory);
    }

    public boolean isTree()
    {
        return isTree(this.tplCategory);
    }

    public static boolean isTree(String tplCategory)
    {
        return tplCategory != null && StringUtils.equals(GenConstants.TPL_TREE, tplCategory);
    }

    public boolean isCrud()
    {
        return isCrud(this.tplCategory);
    }

    public static boolean isCrud(String tplCategory)
    {
        return tplCategory != null && StringUtils.equals(GenConstants.TPL_CRUD, tplCategory);
    }

    public boolean isSuperColumn(String javaField)
    {
        return isSuperColumn(this.tplCategory, javaField);
    }

    public static boolean isSuperColumn(String tplCategory, String javaField)
    {
        if (isTree(tplCategory))
        {
            return StringUtils.equalsAnyIgnoreCase(javaField,
                    ArrayUtils.addAll(GenConstants.TREE_ENTITY, GenConstants.BASE_ENTITY));
        }
        return StringUtils.equalsAnyIgnoreCase(javaField, GenConstants.BASE_ENTITY);
    }
}
