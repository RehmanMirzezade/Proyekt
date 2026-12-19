package com.example.Proyekt.controller;

import com.example.Proyekt.dto.ProductRequestDto;
import com.example.Proyekt.dto.ProductResponseDto;
import com.example.Proyekt.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(
            @Valid @RequestBody ProductRequestDto dto,
            @RequestParam(required = false) Long ownerId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.createProduct(dto, ownerId));
    }

    @PutMapping
    public ResponseEntity<ProductResponseDto> updateProduct(
            @RequestParam Long productId,
            @Valid @RequestBody ProductRequestDto dto) {
        return ResponseEntity.ok(productService.updateProduct(productId, dto));
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Long productId) {
        return ResponseEntity.ok(productService.getProductById(productId));
    }

    @GetMapping("/myProducts")
    public ResponseEntity<List<ProductResponseDto>> getMyProducts(@RequestParam(required = false) Long ownerId) {
        return ResponseEntity.ok(productService.getMyProducts(ownerId));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<ProductResponseDto>> filterProducts(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice) {
        return ResponseEntity.ok(productService.filterProducts(categoryId, brand, minPrice, maxPrice));
    }

    @DeleteMapping("/delete/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
        productService.deleteProduct(productId);
        return ResponseEntity.noContent().build();
    }
}