package com.songshanhu.admin.web.core.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.songshanhu.admin.common.config.SongshanhuAdminConfig;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

/**
 * Swagger2鐨勬帴鍙ｉ厤缃?
 * 
 * @author songshanhu
 */
@Configuration
public class SwaggerConfig
{
    /** 绯荤粺鍩虹閰嶇疆 */
    @Autowired
    private SongshanhuAdminConfig adminConfig;
    
    /**
     * 鑷畾涔夌殑 OpenAPI 瀵硅薄
     */
    @Bean
    public OpenAPI customOpenApi()
    {
        return new OpenAPI().components(new Components()
            // 璁剧疆璁よ瘉鐨勮姹傚ご
            .addSecuritySchemes("apikey", securityScheme()))
            .addSecurityItem(new SecurityRequirement().addList("apikey"))
            .info(getApiInfo());
    }
    
    @Bean
    public SecurityScheme securityScheme()
    {
        return new SecurityScheme()
            .type(SecurityScheme.Type.APIKEY)
            .name("Authorization")
            .in(SecurityScheme.In.HEADER)
            .scheme("Bearer");
    }
    
    /**
     * 娣诲姞鎽樿淇℃伅
     */
    public Info getApiInfo()
    {
        return new Info()
            // 璁剧疆鏍囬
            .title("鏍囬锛氭澗灞辨箹鍗氬绠＄悊绯荤粺_鎺ュ彛鏂囨。")
            // 鎻忚堪
            .description("鎻忚堪锛氭澗灞辨箹鍗氬绠＄悊绯荤粺鍚庡彴鎺ュ彛鏂囨。")
            // 浣滆€呬俊鎭?
            .contact(new Contact().name(adminConfig.getName()))
            // 鐗堟湰
            .version("鐗堟湰鍙?" + adminConfig.getVersion());
    }
}

