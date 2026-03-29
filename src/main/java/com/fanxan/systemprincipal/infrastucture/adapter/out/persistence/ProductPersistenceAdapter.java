package com.fanxan.systemprincipal.infrastucture.adapter.out.persistence;

import com.fanxan.systemprincipal.application.port.out.ProductRepositoryPort;
import com.fanxan.systemprincipal.domain.model.Product;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ProductPersistenceAdapter implements ProductRepositoryPort {

    private final ProductJpaRepository productJpaRepository;

    public ProductPersistenceAdapter(ProductJpaRepository productJpaRepository) {
        this.productJpaRepository = productJpaRepository;
    }


    @Override
    public Product save(Product product) {
        ProductJpaEntity entity = toJpaEntity(product);
        ProductJpaEntity savedEntity = productJpaRepository.save(entity);
        return toDomain(savedEntity);
    }



    @Override
    public Optional<Product> findProductById(Long id) {
        return productJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Product> findAllProducts() {
        return productJpaRepository.findAll()
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteProductById(Long id) {
        productJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsProductById(Long id) {
        return productJpaRepository.existsById(id);
    }

    private ProductJpaEntity toJpaEntity(Product product) {
        ProductJpaEntity entity = new ProductJpaEntity();
        entity.setId(product.getId());
        entity.setName(product.getName());
        entity.setPrice(product.getPrice());
        entity.setDescription(product.getDescription());
        entity.setStock(product.getStock());
        return entity;
    }

    private Product toDomain(ProductJpaEntity savedEntity) {
        return new Product(
                savedEntity.getId(),
                savedEntity.getName(),
                savedEntity.getDescription(),
                savedEntity.getPrice(),
                savedEntity.getStock()
        );
    }


}
