package com.songshanhu.admin.common.exception.file;

import com.songshanhu.admin.common.exception.base.BaseException;

/**
 * 鏂囦欢淇℃伅寮傚父绫?
 * 
 * @author songshanhu
 */
public class FileException extends BaseException
{
    private static final long serialVersionUID = 1L;

    public FileException(String code, Object[] args)
    {
        super("file", code, args, null);
    }

}

