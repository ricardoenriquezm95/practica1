package com.dss.practica1.api;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.dss.practica1.model.Product;
import com.dss.practica1.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductApiController {

    private final ProductService productService;

    public ProductApiController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Solo ADMIN
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        if (product.getName() == null || product.getName().isBlank()
                || product.getPrice() <= 0|| product.getStock() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Nombre obligatorio, precio mayor que 0 o colocar stock");
        }
        product.setId(null);
        product.setName(product.getName().trim());
        productService.saveProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    // Solo ADMIN: modificar un producto existente
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable("id") Long id,
                                                 @RequestBody Product data) {
        if (data.getName() == null || data.getName().isBlank()
                || data.getPrice() <= 0 || data.getStock() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Nombre obligatorio, precio mayor que 0 y stock valido.");
        }
        Product product;
        try {
            product = productService.getProductById(id);
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
        product.setName(data.getName().trim());
        product.setPrice(data.getPrice());
        product.setStock(data.getStock());
        product.setDescription(data.getDescription());
        product.setImageUrl(data.getImageUrl());
        productService.saveProduct(product);
        return ResponseEntity.ok(product);
    }

    // Solo ADMIN 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable("id") Long id) {
        try {
            productService.getProductById(id);
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}