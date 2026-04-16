package com.example.session9miniprj.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebInit extends AbstractAnnotationConfigDispatcherServletInitializer {
    @Override
    protected Class<?> @Nullable [] getRootConfigClasses() {
        return new Class[0];
    }

    @Override
    protected Class<?> @Nullable [] getServletConfigClasses() {
        return new Class[]{AppConfig.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }


    //upload

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        // dia chi luu tam thoi
        // dung luong toi da 25MB
        // gioi han file request gui len
        // muon luu vao file tam kick co bao nhieu
        registration.setMultipartConfig(
                new MultipartConfigElement(
                        "/",
                        25 * 1024 * 1024L,
                        25 * 1024 * 1024L,
                        0
                )
        );
    }
}
