package com.example.Proyekt.service;

import com.example.Proyekt.dto.ProductRequestDto;
import com.example.Proyekt.dto.ProductResponseDto;
import com.example.Proyekt.entity.Product;
import com.example.Proyekt.exception.ResourceNotFoundException;
import com.example.Proyekt.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<ProductResponseDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    public ProductResponseDto getProductById(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Məhsul tapılmadı. ID: " + productId));
        return toResponseDto(product);
    }

    @Transactional
    public ProductResponseDto createProduct(ProductRequestDto dto, Long ownerId) {
        Product product = Product.builder()
                .brand(dto.getBrand())
                .model(dto.getModel())
                .description(dto.getDescription())
                .imageUrl(dto.getImageUrl())
                .price(dto.getPrice())
                .categoryId(dto.getCategoryId())
                .ownerId(ownerId)
                .build();

        return toResponseDto(productRepository.save(product));
    }

    @Transactional
    public ProductResponseDto updateProduct(Long productId, ProductRequestDto dto) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Məhsul tapılmadı. ID: " + productId));

        product.setBrand(dto.getBrand());
        product.setModel(dto.getModel());
        product.setDescription(dto.getDescription());
        product.setImageUrl(dto.getImageUrl());
        product.setPrice(dto.getPrice());
        product.setCategoryId(dto.getCategoryId());

        return toResponseDto(productRepository.save(product));
    }

    public List<ProductResponseDto> getMyProducts(Long ownerId) {
        List<Product> products = (ownerId != null)
                ? productRepository.findByOwnerId(ownerId)
                : productRepository.findAll();

        return products.stream()
                .map(this::toResponseDto)
                .toList();
    }

    public List<ProductResponseDto> filterProducts(Long categoryId, String brand, BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findAll()
                .stream()
                .filter(p -> categoryId == null || categoryId.equals(p.getCategoryId()))
                .filter(p -> brand == null || brand.isBlank() || (p.getBrand() != null && p.getBrand().equalsIgnoreCase(brand)))
                .filter(p -> minPrice == null || p.getPrice().compareTo(minPrice) >= 0)
                .filter(p -> maxPrice == null || p.getPrice().compareTo(maxPrice) <= 0)
                .map(this::toResponseDto)
                .toList();
    }

    @Transactional
    public void deleteProduct(Long productId) {
        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Məhsul tapılmadı. ID: " + productId);
        }
        productRepository.deleteById(productId);
    }

    private ProductResponseDto toResponseDto(Product product) {
        return ProductResponseDto.builder()
                .id(product.getId())
                .brand(product.getBrand())
                .model(product.getModel())
                .description(product.getDescription())
                .imageUrl(product.getImageUrl())
                .price(product.getPrice())
                .categoryId(product.getCategoryId())
                .build();
    }
}