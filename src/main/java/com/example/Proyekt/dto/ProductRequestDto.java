package com.example.Proyekt.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequestDto {

    @NotBlank(message = "Brand boş ola bilməz")
    private String brand;

    @NotBlank(message = "Model boş ola bilməz")
    private String model;

    private String description;

    private String imageUrl;

    @NotNull(message = "Qiymət boş ola bilməz")
    @DecimalMin(value = "0.01", message = "Qiymət 0-dan böyük olmalıdır")
    private BigDecimal price;

    @NotNull(message = "categoryId boş ola bilməz")
    private Long categoryId;
}