package com.practice.controller;

import com.practice.entity.ProductEntity;
import com.practice.service.ProductService;
import org.springframework.beans.factory.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public List<ProductEntity> getAll() {
        return productService.getAll();
    }

    @GetMapping("/{id}")
    public Optional<ProductEntity> getById(@PathVariable Integer id) {
        return productService.getById(id);
    }

    @PostMapping
    public ProductEntity create(@RequestBody ProductEntity product) {
        return productService.create(product);
    }

    @PutMapping("/{id}")
    public ProductEntity update(@PathVariable Integer id, @RequestBody ProductEntity product) {
        return productService.update(id, product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        productService.delete(id);
    }

    @GetMapping("/all")
    public String getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/user")
    public String getUserProduct() {
        return productService.getUserProducts();
    }

    @GetMapping("/admin")
    public String getAdminProduct() {
        return productService.getAdminProducts();
    }

    @GetMapping("/shared")
    public String getSharedProduct() {
        return productService.getSharedProducts();
    }

    @PreAuthorize("hasAuthority('product:read')")
    @GetMapping("/view")
    public String viewProducts() {
        return "Bạn có quyền đọc sản phẩm.";
    }

    @PreAuthorize("hasAuthority('product:write')")
    @PostMapping("/add")
    public String addProduct() {
        return "Bạn có quyền thêm sản phẩm.";
    }
}
