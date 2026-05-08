package com.songshanhu.admin.generator.service;

import java.util.List;
import java.util.Map;
import com.songshanhu.admin.generator.domain.GenTable;

/**
 * 涓氬姟 鏈嶅姟灞?
 * 
 * @author songshanhu
 */
public interface IGenTableService
{
    /**
     * 鏌ヨ涓氬姟鍒楄〃
     * 
     * @param genTable 涓氬姟淇℃伅
     * @return 涓氬姟闆嗗悎
     */
    public List<GenTable> selectGenTableList(GenTable genTable);

    /**
     * 鏌ヨ鎹簱鍒楄〃
     * 
     * @param genTable 涓氬姟淇℃伅
     * @return 鏁版嵁搴撹〃闆嗗悎
     */
    public List<GenTable> selectDbTableList(GenTable genTable);

    /**
     * 鏌ヨ鎹簱鍒楄〃
     * 
     * @param tableNames 琛ㄥ悕绉扮粍
     * @return 鏁版嵁搴撹〃闆嗗悎
     */
    public List<GenTable> selectDbTableListByNames(String[] tableNames);

    /**
     * 鏌ヨ鎵€鏈夎〃淇℃伅
     * 
     * @return 琛ㄤ俊鎭泦鍚?
     */
    public List<GenTable> selectGenTableAll();

    /**
     * 鏌ヨ涓氬姟淇℃伅
     * 
     * @param id 涓氬姟ID
     * @return 涓氬姟淇℃伅
     */
    public GenTable selectGenTableById(Long id);

    /**
     * 淇敼涓氬姟
     * 
     * @param genTable 涓氬姟淇℃伅
     * @return 缁撴灉
     */
    public void updateGenTable(GenTable genTable);

    /**
     * 鍒犻櫎涓氬姟淇℃伅
     * 
     * @param tableIds 闇€瑕佸垹闄ょ殑琛ㄦ暟鎹甀D
     * @return 缁撴灉
     */
    public void deleteGenTableByIds(Long[] tableIds);

    /**
     * 鍒涘缓琛?
     *
     * @param sql 鍒涘缓琛ㄨ鍙?
     * @return 缁撴灉
     */
    public boolean createTable(String sql);

    /**
     * 瀵煎叆琛ㄧ粨鏋?
     *
     * @param tableList 瀵煎叆琛ㄥ垪琛?
     * @param tplWebType 鍓嶇绫诲瀷
     * @param operName 鎿嶄綔浜哄憳
     */
    public void importGenTable(List<GenTable> tableList, String tplWebType, String operName);

    /**
     * 棰勮浠ｇ爜
     * 
     * @param tableId 琛ㄧ紪鍙?
     * @return 棰勮鏁版嵁鍒楄〃
     */
    public Map<String, String> previewCode(Long tableId);

    /**
     * 鐢熸垚浠ｇ爜锛堜笅杞芥柟寮忥級
     * 
     * @param tableName 琛ㄥ悕绉?
     * @return 鏁版嵁
     */
    public byte[] downloadCode(String tableName);

    /**
     * 鐢熸垚浠ｇ爜锛堣嚜瀹氫箟璺緞锛?
     * 
     * @param tableName 琛ㄥ悕绉?
     * @return 鏁版嵁
     */
    public void generatorCode(String tableName);

    /**
     * 鍚屾鏁版嵁搴?
     * 
     * @param tableName 琛ㄥ悕绉?
     */
    public void synchDb(String tableName);

    /**
     * 鎵归噺鐢熸垚浠ｇ爜锛堜笅杞芥柟寮忥級
     * 
     * @param tableNames 琛ㄦ暟缁?
     * @return 鏁版嵁
     */
    public byte[] downloadCode(String[] tableNames);

    /**
     * 淇敼淇濆瓨鍙傛暟鏍￠獙
     * 
     * @param genTable 涓氬姟淇℃伅
     */
    public void validateEdit(GenTable genTable);
}

