package com.fanxan.systemprincipal.application.port.out;

import com.fanxan.systemprincipal.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepositoryPort {
    Product save(Product product);
    Optional<Product> findProductById(Long id);
    List<Product> findAllProducts();
    void deleteProductById(Long id);
    boolean existsProductById(Long id);
}
