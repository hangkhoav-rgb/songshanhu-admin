package com.songshanhu.admin.generator.mapper;

import java.util.List;
import com.songshanhu.admin.generator.domain.GenTable;

/**
 * 涓氬姟 鏁版嵁灞?
 * 
 * @author songshanhu
 */
public interface GenTableMapper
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
     * 鏌ヨ琛↖D涓氬姟淇℃伅
     * 
     * @param id 涓氬姟ID
     * @return 涓氬姟淇℃伅
     */
    public GenTable selectGenTableById(Long id);

    /**
     * 鏌ヨ琛ㄥ悕绉颁笟鍔′俊鎭?
     * 
     * @param tableName 琛ㄥ悕绉?
     * @return 涓氬姟淇℃伅
     */
    public GenTable selectGenTableByName(String tableName);

    /**
     * 鏂板涓氬姟
     * 
     * @param genTable 涓氬姟淇℃伅
     * @return 缁撴灉
     */
    public int insertGenTable(GenTable genTable);

    /**
     * 淇敼涓氬姟
     * 
     * @param genTable 涓氬姟淇℃伅
     * @return 缁撴灉
     */
    public int updateGenTable(GenTable genTable);

    /**
     * 鎵归噺鍒犻櫎涓氬姟
     * 
     * @param ids 闇€瑕佸垹闄ょ殑鏁版嵁ID
     * @return 缁撴灉
     */
    public int deleteGenTableByIds(Long[] ids);

    /**
     * 鍒涘缓琛?
     *
     * @param sql 琛ㄧ粨鏋?
     * @return 缁撴灉
     */
    public int createTable(String sql);
}

