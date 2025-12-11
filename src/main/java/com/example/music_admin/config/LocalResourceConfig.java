package com.example.music_admin.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//本地文件的映射    虚拟url映射本地的文件路径
@Configuration
public class LocalResourceConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/avatorImages/**").addResourceLocations("file:/Users/huanglangxuan/Study/music-server/avatorImages/");
        registry.addResourceHandler("/img/singerPic/**").addResourceLocations("file:/Users/huanglangxuan/Study/music-server/img/singerPic/");
        registry.addResourceHandler("/img/songPic/**").addResourceLocations("file:/Users/huanglangxuan/Study/music-server/img/songPic/");
        registry.addResourceHandler("/img/**").addResourceLocations("file:/Users/huanglangxuan/Study/music-server/img/");
        registry.addResourceHandler("/song/**").addResourceLocations("file:/Users/huanglangxuan/Study/music-server/song/");
        registry.addResourceHandler("/img/songListPic/**").addResourceLocations("file:/Users/huanglangxuan/Study/music-server/img/songListPic/");
    }
}