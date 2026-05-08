package com.songshanhu.admin.generator.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.Velocity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.songshanhu.admin.common.constant.Constants;
import com.songshanhu.admin.common.constant.GenConstants;
import com.songshanhu.admin.common.core.text.CharsetKit;
import com.songshanhu.admin.common.exception.ServiceException;
import com.songshanhu.admin.common.utils.StringUtils;
import com.songshanhu.admin.generator.domain.GenTable;
import com.songshanhu.admin.generator.domain.GenTableColumn;
import com.songshanhu.admin.generator.mapper.GenTableColumnMapper;
import com.songshanhu.admin.generator.mapper.GenTableMapper;
import com.songshanhu.admin.generator.util.GenUtils;
import com.songshanhu.admin.generator.util.VelocityInitializer;
import com.songshanhu.admin.generator.util.VelocityUtils;

/**
 * 涓氬姟 鏈嶅姟灞傚疄鐜?
 * 
 * @author songshanhu
 */
@Service
public class GenTableServiceImpl implements IGenTableService
{
    private static final Logger log = LoggerFactory.getLogger(GenTableServiceImpl.class);

    @Autowired
    private GenTableMapper genTableMapper;

    @Autowired
    private GenTableColumnMapper genTableColumnMapper;

    /**
     * 鏌ヨ涓氬姟淇℃伅
     * 
     * @param id 涓氬姟ID
     * @return 涓氬姟淇℃伅
     */
    @Override
    public GenTable selectGenTableById(Long id)
    {
        GenTable genTable = genTableMapper.selectGenTableById(id);
        setTableFromOptions(genTable);
        return genTable;
    }

    /**
     * 鏌ヨ涓氬姟鍒楄〃
     * 
     * @param genTable 涓氬姟淇℃伅
     * @return 涓氬姟闆嗗悎
     */
    @Override
    public List<GenTable> selectGenTableList(GenTable genTable)
    {
        return genTableMapper.selectGenTableList(genTable);
    }

    /**
     * 鏌ヨ鎹簱鍒楄〃
     * 
     * @param genTable 涓氬姟淇℃伅
     * @return 鏁版嵁搴撹〃闆嗗悎
     */
    @Override
    public List<GenTable> selectDbTableList(GenTable genTable)
    {
        return genTableMapper.selectDbTableList(genTable);
    }

    /**
     * 鏌ヨ鎹簱鍒楄〃
     * 
     * @param tableNames 琛ㄥ悕绉扮粍
     * @return 鏁版嵁搴撹〃闆嗗悎
     */
    @Override
    public List<GenTable> selectDbTableListByNames(String[] tableNames)
    {
        return genTableMapper.selectDbTableListByNames(tableNames);
    }

    /**
     * 鏌ヨ鎵€鏈夎〃淇℃伅
     * 
     * @return 琛ㄤ俊鎭泦鍚?
     */
    @Override
    public List<GenTable> selectGenTableAll()
    {
        return genTableMapper.selectGenTableAll();
    }

    /**
     * 淇敼涓氬姟
     * 
     * @param genTable 涓氬姟淇℃伅
     * @return 缁撴灉
     */
    @Override
    @Transactional
    public void updateGenTable(GenTable genTable)
    {
        String options = JSON.toJSONString(genTable.getParams());
        genTable.setOptions(options);
        int row = genTableMapper.updateGenTable(genTable);
        if (row > 0)
        {
            for (GenTableColumn genTableColumn : genTable.getColumns())
            {
                genTableColumnMapper.updateGenTableColumn(genTableColumn);
            }
        }
    }

    /**
     * 鍒犻櫎涓氬姟瀵硅薄
     * 
     * @param tableIds 闇€瑕佸垹闄ょ殑鏁版嵁ID
     * @return 缁撴灉
     */
    @Override
    @Transactional
    public void deleteGenTableByIds(Long[] tableIds)
    {
        genTableMapper.deleteGenTableByIds(tableIds);
        genTableColumnMapper.deleteGenTableColumnByIds(tableIds);
    }

    /**
     * 鍒涘缓琛?
     *
     * @param sql 鍒涘缓琛ㄨ鍙?
     * @return 缁撴灉
     */
    @Override
    public boolean createTable(String sql)
    {
        return genTableMapper.createTable(sql) == 0;
    }

    /**
     * 瀵煎叆琛ㄧ粨鏋?
     * 
     * @param tableList 瀵煎叆琛ㄥ垪琛?
     */
    @Override
    @Transactional
    public void importGenTable(List<GenTable> tableList, String tplWebType, String operName)
    {
        try
        {
            for (GenTable table : tableList)
            {
                String tableName = table.getTableName();
                table.setTplWebType(tplWebType);
                GenUtils.initTable(table, operName);
                int row = genTableMapper.insertGenTable(table);
                if (row > 0)
                {
                    // 淇濆瓨鍒椾俊鎭?
                    List<GenTableColumn> genTableColumns = genTableColumnMapper.selectDbTableColumnsByName(tableName);
                    for (GenTableColumn column : genTableColumns)
                    {
                        GenUtils.initColumnField(column, table);
                        genTableColumnMapper.insertGenTableColumn(column);
                    }
                }
            }
        }
        catch (Exception e)
        {
            throw new ServiceException("导入失败：" + e.getMessage());
        }
    }

    /**
     * 棰勮浠ｇ爜
     * 
     * @param tableId 琛ㄧ紪鍙?
     * @return 棰勮鏁版嵁鍒楄〃
     */
    @Override
    public Map<String, String> previewCode(Long tableId)
    {
        Map<String, String> dataMap = new LinkedHashMap<>();
        // 鏌ヨ琛ㄤ俊鎭?
        GenTable table = genTableMapper.selectGenTableById(tableId);
        // 璁剧疆涓诲瓙琛ㄤ俊鎭?
        setSubTable(table);
        // 璁剧疆涓婚敭鍒椾俊鎭?
        setPkColumn(table);
        VelocityInitializer.initVelocity();

        VelocityContext context = VelocityUtils.prepareContext(table);

        // 鑾峰彇妯℃澘鍒楄〃
        List<String> templates = VelocityUtils.getTemplateList(table);
        for (String template : templates)
        {
            // 娓叉煋妯℃澘
            StringWriter sw = new StringWriter();
            Template tpl = Velocity.getTemplate(template, Constants.UTF8);
            tpl.merge(context, sw);
            dataMap.put(template, sw.toString());
        }
        return dataMap;
    }

    /**
     * 鐢熸垚浠ｇ爜锛堜笅杞芥柟寮忥級
     * 
     * @param tableName 琛ㄥ悕绉?
     * @return 鏁版嵁
     */
    @Override
    public byte[] downloadCode(String tableName)
    {
        return downloadCode(new String[] { tableName });
    }

    /**
     * 鐢熸垚浠ｇ爜锛堣嚜瀹氫箟璺緞锛?
     * 
     * @param tableName 琛ㄥ悕绉?
     */
    @Override
    public void generatorCode(String tableName)
    {
        // 鏌ヨ琛ㄤ俊鎭?
        GenTable table = genTableMapper.selectGenTableByName(tableName);
        // 璁剧疆涓诲瓙琛ㄤ俊鎭?
        setSubTable(table);
        // 璁剧疆涓婚敭鍒椾俊鎭?
        setPkColumn(table);

        VelocityInitializer.initVelocity();

        VelocityContext context = VelocityUtils.prepareContext(table);

        // 鑾峰彇妯℃澘鍒楄〃
        List<String> templates = VelocityUtils.getTemplateList(table);
        for (String template : templates)
        {
            if (!StringUtils.containsAny(template, "sql.vm", "api.js.vm", "api.ts.vm", "type.ts.vm", "index.ts.vm", "index.vue.vm", "index-tree.vue.vm", "view.vue.vm"))
            {
                // 娓叉煋妯℃澘
                StringWriter sw = new StringWriter();
                Template tpl = Velocity.getTemplate(template, Constants.UTF8);
                tpl.merge(context, sw);
                try
                {
                    String path = getGenPath(table, template);
                    FileUtils.writeStringToFile(new File(path), sw.toString(), CharsetKit.UTF_8);
                }
                catch (IOException e)
                {
                    throw new ServiceException("娓叉煋妯℃澘澶辫触锛岃〃鍚嶏細" + table.getTableName());
                }
            }
        }
    }

    /**
     * 鍚屾鏁版嵁搴?
     * 
     * @param tableName 琛ㄥ悕绉?
     */
    @Override
    @Transactional
    public void synchDb(String tableName)
    {
        GenTable table = genTableMapper.selectGenTableByName(tableName);
        List<GenTableColumn> tableColumns = table.getColumns();
        Map<String, GenTableColumn> tableColumnMap = tableColumns.stream().collect(Collectors.toMap(GenTableColumn::getColumnName, Function.identity()));

        List<GenTableColumn> dbTableColumns = genTableColumnMapper.selectDbTableColumnsByName(tableName);
        if (StringUtils.isEmpty(dbTableColumns))
        {
            throw new ServiceException("鍚屾鏁版嵁澶辫触锛屽師琛ㄧ粨鏋勪笉瀛樺湪");
        }
        List<String> dbTableColumnNames = dbTableColumns.stream().map(GenTableColumn::getColumnName).collect(Collectors.toList());

        dbTableColumns.forEach(column -> {
            GenUtils.initColumnField(column, table);
            if (tableColumnMap.containsKey(column.getColumnName()))
            {
                GenTableColumn prevColumn = tableColumnMap.get(column.getColumnName());
                column.setColumnId(prevColumn.getColumnId());
                if (column.isList())
                {
                    // 濡傛灉鏄垪琛紝缁х画淇濈暀鏌ヨ鏂瑰紡/瀛楀吀绫诲瀷閫夐」
                    column.setDictType(prevColumn.getDictType());
                    column.setQueryType(prevColumn.getQueryType());
                }
                if (StringUtils.isNotEmpty(prevColumn.getIsRequired()) && !column.isPk()
                        && (column.isInsert() || column.isEdit())
                        && ((column.isUsableColumn()) || (!column.isSuperColumn())))
                {
                    // 濡傛灉鏄?鏂板/淇敼&闈炰富閿?闈炲拷鐣ュ強鐖跺睘鎬?锛岀户缁繚鐣欏繀濉?鏄剧ず绫诲瀷閫夐」
                    column.setIsRequired(prevColumn.getIsRequired());
                    column.setHtmlType(prevColumn.getHtmlType());
                }
                genTableColumnMapper.updateGenTableColumn(column);
            }
            else
            {
                genTableColumnMapper.insertGenTableColumn(column);
            }
        });

        List<GenTableColumn> delColumns = tableColumns.stream().filter(column -> !dbTableColumnNames.contains(column.getColumnName())).collect(Collectors.toList());
        if (StringUtils.isNotEmpty(delColumns))
        {
            genTableColumnMapper.deleteGenTableColumns(delColumns);
        }
    }

    /**
     * 鎵归噺鐢熸垚浠ｇ爜锛堜笅杞芥柟寮忥級
     * 
     * @param tableNames 琛ㄦ暟缁?
     * @return 鏁版嵁
     */
    @Override
    public byte[] downloadCode(String[] tableNames)
    {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        ZipOutputStream zip = new ZipOutputStream(outputStream);
        Map<String, StringBuffer> typeFiles = new HashMap<>();
        for (String tableName : tableNames)
        {
            generatorCode(tableName, zip, typeFiles);
        }
        for (Map.Entry<String, StringBuffer> entry : typeFiles.entrySet())
        {
            writeToZip(zip, entry.getKey(), entry.getValue().toString());
        }
        IOUtils.closeQuietly(zip);
        return outputStream.toByteArray();
    }

    /**
     * 鏌ヨ琛ㄤ俊鎭苟鐢熸垚浠ｇ爜
     */
    private void generatorCode(String tableName, ZipOutputStream zip, Map<String, StringBuffer> typeFiles)
    {
        // 鏌ヨ琛ㄤ俊鎭?
        GenTable table = genTableMapper.selectGenTableByName(tableName);
        // 璁剧疆涓诲瓙琛ㄤ俊鎭?
        setSubTable(table);
        // 璁剧疆涓婚敭鍒椾俊鎭?
        setPkColumn(table);

        VelocityInitializer.initVelocity();

        VelocityContext context = VelocityUtils.prepareContext(table);

        // 鑾峰彇妯℃澘鍒楄〃
        List<String> templates = VelocityUtils.getTemplateList(table);
        for (String template : templates)
        {
            // 娓叉煋妯℃澘
            StringWriter sw = new StringWriter();
            Template tpl = Velocity.getTemplate(template, Constants.UTF8);
            tpl.merge(context, sw);
            String fileName = VelocityUtils.getFileName(template, table);
            // index-bak.ts 妯＄増锛岃拷鍔犲唴瀹?
            if (fileName.contains("index-bak.ts"))
            {
                if (!typeFiles.containsKey(fileName))
                {
                    typeFiles.put(fileName, new StringBuffer(sw.toString()));
                }
                else
                {
                    Arrays.stream(sw.toString().split("\n")).filter(line -> line.startsWith("export * from")).forEach(line -> typeFiles.get(fileName).append("\n").append(line));
                }
            }
            else
            {
                // 鍏朵粬鏂囦欢姝ｅ父娣诲姞
                writeToZip(zip, fileName, sw.toString());
            }
        }
    }

    /**
     * 灏嗗瓧绗︿覆鍐呭鍐欏叆ZIP杈撳嚭娴?
     * 
     * @param zip ZIP杈撳嚭娴?
     * @param fileName ZIP鏉＄洰鍚嶇О锛堝嵆鏂囦欢鍚嶏級
     * @param content 瑕佸啓鍏ョ殑鍐呭
     */
    private void writeToZip(ZipOutputStream zip, String fileName, String content)
    {
        try
        {
            zip.putNextEntry(new ZipEntry(fileName));
            IOUtils.write(content, zip, Constants.UTF8);
            zip.flush();
            zip.closeEntry();
        }
        catch (IOException e)
        {
            log.error("鍐欏叆ZIP鏂囦欢澶辫触锛屾枃浠跺悕: " + fileName, e);
        }
    }

    /**
     * 淇敼淇濆瓨鍙傛暟鏍￠獙
     * 
     * @param genTable 涓氬姟淇℃伅
     */
    @Override
    public void validateEdit(GenTable genTable)
    {
        if (GenConstants.TPL_TREE.equals(genTable.getTplCategory()))
        {
            String options = JSON.toJSONString(genTable.getParams());
            JSONObject paramsObj = JSON.parseObject(options);
            if (StringUtils.isEmpty(paramsObj.getString(GenConstants.TREE_CODE)))
            {
                throw new ServiceException("树编码字段不能为空");
            }
            else if (StringUtils.isEmpty(paramsObj.getString(GenConstants.TREE_PARENT_CODE)))
            {
                throw new ServiceException("鏍戠埗缂栫爜瀛楁涓嶈兘涓虹┖");
            }
            else if (StringUtils.isEmpty(paramsObj.getString(GenConstants.TREE_NAME)))
            {
                throw new ServiceException("树名称字段不能为空");
            }
        }
        else if (GenConstants.TPL_SUB.equals(genTable.getTplCategory()))
        {
            if (StringUtils.isEmpty(genTable.getSubTableName()))
            {
                throw new ServiceException("关联子表的表名不能为空");
            }
            else if (StringUtils.isEmpty(genTable.getSubTableFkName()))
            {
                throw new ServiceException("瀛愯〃鍏宠仈鐨勫閿悕涓嶈兘涓虹┖");
            }
        }
    }

    /**
     * 璁剧疆涓婚敭鍒椾俊鎭?
     * 
     * @param table 涓氬姟琛ㄤ俊鎭?
     */
    public void setPkColumn(GenTable table)
    {
        for (GenTableColumn column : table.getColumns())
        {
            if (column.isPk())
            {
                table.setPkColumn(column);
                break;
            }
        }
        if (StringUtils.isNull(table.getPkColumn()))
        {
            table.setPkColumn(table.getColumns().get(0));
        }
        if (GenConstants.TPL_SUB.equals(table.getTplCategory()))
        {
            for (GenTableColumn column : table.getSubTable().getColumns())
            {
                if (column.isPk())
                {
                    table.getSubTable().setPkColumn(column);
                    break;
                }
            }
            if (StringUtils.isNull(table.getSubTable().getPkColumn()))
            {
                table.getSubTable().setPkColumn(table.getSubTable().getColumns().get(0));
            }
        }
    }

    /**
     * 璁剧疆涓诲瓙琛ㄤ俊鎭?
     * 
     * @param table 涓氬姟琛ㄤ俊鎭?
     */
    public void setSubTable(GenTable table)
    {
        String subTableName = table.getSubTableName();
        if (StringUtils.isNotEmpty(subTableName))
        {
            table.setSubTable(genTableMapper.selectGenTableByName(subTableName));
        }
    }

    /**
     * 璁剧疆浠ｇ爜鐢熸垚鍏朵粬閫夐」鍊?
     * 
     * @param genTable 璁剧疆鍚庣殑鐢熸垚瀵硅薄
     */
    public void setTableFromOptions(GenTable genTable)
    {
        JSONObject paramsObj = JSON.parseObject(genTable.getOptions());
        if (StringUtils.isNotNull(paramsObj))
        {
            String treeCode = paramsObj.getString(GenConstants.TREE_CODE);
            String treeParentCode = paramsObj.getString(GenConstants.TREE_PARENT_CODE);
            String treeName = paramsObj.getString(GenConstants.TREE_NAME);
            Long parentMenuId = paramsObj.getLongValue(GenConstants.PARENT_MENU_ID);
            String parentMenuName = paramsObj.getString(GenConstants.PARENT_MENU_NAME);
            boolean isView = paramsObj.getBooleanValue(GenConstants.GEN_VIEW);

            genTable.setTreeCode(treeCode);
            genTable.setTreeParentCode(treeParentCode);
            genTable.setTreeName(treeName);
            genTable.setParentMenuId(parentMenuId);
            genTable.setParentMenuName(parentMenuName);
            genTable.setView(isView);
        }
    }

    /**
     * 鑾峰彇浠ｇ爜鐢熸垚鍦板潃
     * 
     * @param table 涓氬姟琛ㄤ俊鎭?
     * @param template 妯℃澘鏂囦欢璺緞
     * @return 鐢熸垚鍦板潃
     */
    public static String getGenPath(GenTable table, String template)
    {
        String genPath = table.getGenPath();
        if (StringUtils.equals(genPath, "/"))
        {
            return System.getProperty("user.dir") + File.separator + "src" + File.separator + VelocityUtils.getFileName(template, table);
        }
        return genPath + File.separator + VelocityUtils.getFileName(template, table);
    }
}
