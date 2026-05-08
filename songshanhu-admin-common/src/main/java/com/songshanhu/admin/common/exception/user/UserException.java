package com.songshanhu.admin.common.exception.user;

import com.songshanhu.admin.common.exception.base.BaseException;

/**
 * 鐢ㄦ埛淇℃伅寮傚父绫?
 * 
 * @author songshanhu
 */
public class UserException extends BaseException
{
    private static final long serialVersionUID = 1L;

    public UserException(String code, Object[] args)
    {
        super("user", code, args, null);
    }
}

