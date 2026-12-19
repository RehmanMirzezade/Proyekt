package com.example.Proyekt.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponseDto {

    private Long id;
    private String brand;
    private String model;
    private String description;
    private String imageUrl;
    private BigDecimal price;
    private Long categoryId;
}