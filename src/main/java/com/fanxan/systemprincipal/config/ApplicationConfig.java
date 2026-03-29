package com.fanxan.systemprincipal.config;

import com.fanxan.systemprincipal.application.port.in.ProductUseCase;
import com.fanxan.systemprincipal.application.port.out.ProductRepositoryPort;
import com.fanxan.systemprincipal.application.service.ProductService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {
    @Bean
    public ProductUseCase productUseCase(ProductRepositoryPort productRepositoryPort) {
        return new ProductService(productRepositoryPort);
    }
}
