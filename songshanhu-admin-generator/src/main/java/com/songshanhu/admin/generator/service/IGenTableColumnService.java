package com.songshanhu.admin.generator.service;

import java.util.List;
import com.songshanhu.admin.generator.domain.GenTableColumn;

/**
 * 涓氬姟瀛楁 鏈嶅姟灞?
 * 
 * @author songshanhu
 */
public interface IGenTableColumnService
{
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
     * 鍒犻櫎涓氬姟瀛楁淇℃伅
     * 
     * @param ids 闇€瑕佸垹闄ょ殑鏁版嵁ID
     * @return 缁撴灉
     */
    public int deleteGenTableColumnByIds(String ids);
}

