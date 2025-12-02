package com.example.jobportal.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Value("${app.upload.dir}")
    private String uploadDirRoot;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // serve http://localhost:8080/uploads/resumes/<file>
        String resourceLocation = "file:" + uploadDirRoot + "/";
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(resourceLocation)
                .setCachePeriod(3600);
    }
}
