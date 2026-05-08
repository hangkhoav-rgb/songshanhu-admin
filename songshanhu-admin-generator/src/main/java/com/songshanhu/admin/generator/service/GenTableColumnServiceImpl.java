package com.songshanhu.admin.generator.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.songshanhu.admin.common.core.text.Convert;
import com.songshanhu.admin.generator.domain.GenTableColumn;
import com.songshanhu.admin.generator.mapper.GenTableColumnMapper;

/**
 * 涓氬姟瀛楁 鏈嶅姟灞傚疄鐜?
 * 
 * @author songshanhu
 */
@Service
public class GenTableColumnServiceImpl implements IGenTableColumnService 
{
	@Autowired
	private GenTableColumnMapper genTableColumnMapper;

	/**
     * 鏌ヨ涓氬姟瀛楁鍒楄〃
     * 
     * @param tableId 涓氬姟瀛楁缂栧彿
     * @return 涓氬姟瀛楁闆嗗悎
     */
	@Override
	public List<GenTableColumn> selectGenTableColumnListByTableId(Long tableId)
	{
	    return genTableColumnMapper.selectGenTableColumnListByTableId(tableId);
	}
	
    /**
     * 鏂板涓氬姟瀛楁
     * 
     * @param genTableColumn 涓氬姟瀛楁淇℃伅
     * @return 缁撴灉
     */
	@Override
	public int insertGenTableColumn(GenTableColumn genTableColumn)
	{
	    return genTableColumnMapper.insertGenTableColumn(genTableColumn);
	}
	
	/**
     * 淇敼涓氬姟瀛楁
     * 
     * @param genTableColumn 涓氬姟瀛楁淇℃伅
     * @return 缁撴灉
     */
	@Override
	public int updateGenTableColumn(GenTableColumn genTableColumn)
	{
	    return genTableColumnMapper.updateGenTableColumn(genTableColumn);
	}

	/**
     * 鍒犻櫎涓氬姟瀛楁瀵硅薄
     * 
     * @param ids 闇€瑕佸垹闄ょ殑鏁版嵁ID
     * @return 缁撴灉
     */
	@Override
	public int deleteGenTableColumnByIds(String ids)
	{
		return genTableColumnMapper.deleteGenTableColumnByIds(Convert.toLongArray(ids));
	}
}

