package com.practice.service;

import com.practice.entity.ProductEntity;
import com.practice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<ProductEntity> getAll() {
        return productRepository.findAll();
    }

    public Optional<ProductEntity> getById(Integer id) {
        return productRepository.findById(id);
    }

    public ProductEntity create(ProductEntity product) {
        return productRepository.save(product);
    }

    public ProductEntity update(Integer id, ProductEntity updatedProduct) {
        updatedProduct.setId(id);
        return productRepository.save(updatedProduct);
    }

    public void delete(Integer id) {
        productRepository.deleteById(id);
    }


    // Ai cũng gọi được
    public String getAllProducts() {
        return "Danh sách sản phẩm";
    }

    // Chỉ USER mới gọi được
    @PreAuthorize("hasRole('USER')")
    public String getUserProducts() {
        return "Sản phẩm dành cho USER";
    }

    // Chỉ ADMIN mới gọi được
    @PreAuthorize("hasRole('ADMIN')")
    public String getAdminProducts() {
        return "Sản phẩm dành cho ADMIN";
    }

    // USER hoặc ADMIN đều gọi được
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public String getSharedProducts() {
        return "Sản phẩm dùng chung";
    }

}
