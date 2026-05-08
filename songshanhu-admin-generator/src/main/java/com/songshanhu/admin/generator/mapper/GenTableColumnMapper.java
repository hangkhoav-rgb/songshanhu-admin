package com.songshanhu.admin.generator.mapper;

import java.util.List;
import com.songshanhu.admin.generator.domain.GenTableColumn;

/**
 * 涓氬姟瀛楁 鏁版嵁灞?
 * 
 * @author songshanhu
 */
public interface GenTableColumnMapper
{
    /**
     * 鏍规嵁琛ㄥ悕绉版煡璇㈠垪淇℃伅
     * 
     * @param tableName 琛ㄥ悕绉?
     * @return 鍒椾俊鎭?
     */
    public List<GenTableColumn> selectDbTableColumnsByName(String tableName);

    /**
     * 鏌ヨ涓氬姟瀛楁鍒楄〃
     * 
     * @param tableId 涓氬姟瀛楁缂栧彿
     * @return 涓氬姟瀛楁闆嗗悎
     */
    public List<GenTableColumn> selectGenTableColumnListByTableId(Long tableId);

    /**
     * 鏂板涓氬姟瀛楁
     * 
     * @param genTableColumn 涓氬姟瀛楁淇℃伅
     * @return 缁撴灉
     */
    public int insertGenTableColumn(GenTableColumn genTableColumn);

    /**
     * 淇敼涓氬姟瀛楁
     * 
     * @param genTableColumn 涓氬姟瀛楁淇℃伅
     * @return 缁撴灉
     */
    public int updateGenTableColumn(GenTableColumn genTableColumn);

    /**
     * 鍒犻櫎涓氬姟瀛楁
     * 
     * @param genTableColumns 鍒楁暟鎹?
     * @return 缁撴灉
     */
    public int deleteGenTableColumns(List<GenTableColumn> genTableColumns);

    /**
     * 鎵归噺鍒犻櫎涓氬姟瀛楁
     * 
     * @param ids 闇€瑕佸垹闄ょ殑鏁版嵁ID
     * @return 缁撴灉
     */
    public int deleteGenTableColumnByIds(Long[] ids);
}

