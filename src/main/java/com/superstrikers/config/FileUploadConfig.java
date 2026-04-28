package com.superstrikers.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import java.io.File;
import java.nio.file.Paths;

@Configuration
public class FileUploadConfig implements WebMvcConfigurer {

    @Value("${app.upload.dir:../super-strikers-frontend/public/photos}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String absolutePath = Paths.get(uploadDir).toAbsolutePath().normalize().toString();
        new File(absolutePath).mkdirs();
        registry.addResourceHandler("/photos/**")
                .addResourceLocations("file:" + absolutePath + "/");
    }

    public String getUploadDir() {
        return Paths.get(uploadDir).toAbsolutePath().normalize().toString();
    }
}
