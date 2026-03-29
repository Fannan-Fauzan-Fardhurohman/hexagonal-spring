package com.fanxan.systemprincipal.application.service;

import com.fanxan.systemprincipal.application.port.in.ProductUseCase;
import com.fanxan.systemprincipal.application.port.out.ProductRepositoryPort;
import com.fanxan.systemprincipal.domain.model.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 *  S  = Single Responsibility
 *  O = Open/Closed
 *  D = Dependency Inversion = abstraction ada di ProductRepositoryPort
 */

@Service
@Slf4j
public class ProductService implements ProductUseCase {

    private final ProductRepositoryPort productRepositoryPort;

    public ProductService(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public Product createProduct(Product product) {
        return productRepositoryPort.save(product);
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepositoryPort.findProductById(id);
    }

    @Override
    public List<Product> getAllProduct() {
        return productRepositoryPort.findAllProducts();
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        if(!productRepositoryPort.existsProductById(id)){
            throw new IllegalArgumentException("Product with id " + id + " does not exist");
        }
        product.setId(id);
        return productRepositoryPort.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        if(!productRepositoryPort.existsProductById(id)){
            throw new IllegalArgumentException("Product with id " + id + " does not exist");
        }
        productRepositoryPort.deleteProductById(id);
    }
}
