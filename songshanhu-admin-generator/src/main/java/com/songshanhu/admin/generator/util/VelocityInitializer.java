package com.songshanhu.admin.generator.util;

import java.util.Properties;
import org.apache.velocity.app.Velocity;
import com.songshanhu.admin.common.constant.Constants;

/**
 * VelocityEngine宸ュ巶
 * 
 * @author songshanhu
 */
public class VelocityInitializer
{
    /**
     * 鍒濆鍖杤m鏂规硶
     */
    public static void initVelocity()
    {
        Properties p = new Properties();
        try
        {
            // 鍔犺浇classpath鐩綍涓嬬殑vm鏂囦欢
            p.setProperty("resource.loader.file.class", "org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader");
            // 瀹氫箟瀛楃闆?
            p.setProperty(Velocity.INPUT_ENCODING, Constants.UTF8);
            // 鍒濆鍖朧elocity寮曟搸锛屾寚瀹氶厤缃甈roperties
            Velocity.init(p);
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }
}

