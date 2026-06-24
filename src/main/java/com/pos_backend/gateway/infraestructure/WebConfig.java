package com.pos_backend.gateway.infraestructure;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final EmpresaIdInterceptor empresaIdInterceptor;

    public WebConfig(EmpresaIdInterceptor empresaIdInterceptor) {
        this.empresaIdInterceptor = empresaIdInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(empresaIdInterceptor);
    }
}