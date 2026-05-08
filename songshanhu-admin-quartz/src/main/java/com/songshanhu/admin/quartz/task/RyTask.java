package com.songshanhu.admin.quartz.task;

import org.springframework.stereotype.Component;
import com.songshanhu.admin.common.utils.StringUtils;

/**
 * 瀹氭椂浠诲姟璋冨害娴嬭瘯
 * 
 * @author songshanhu
 */
@Component("ryTask")
public class RyTask
{
    public void ryMultipleParams(String s, Boolean b, Long l, Double d, Integer i)
    {
        System.out.println(StringUtils.format("执行多参方法：字符串类型{}，布尔类型{}，长整型{}，浮点型{}，整型{}", s, b, l, d, i));
    }

    public void ryParams(String params)
    {
        System.out.println("执行有参方法：" + params);
    }

    public void ryNoParams()
    {
        System.out.println("执行无参方法");
    }
}

