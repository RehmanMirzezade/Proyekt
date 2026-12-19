package com.example.Proyekt.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemRequestDto {

    @NotNull(message = "İstifadəçi ID-si boş ola bilməz")
    private Long userId;

    @NotNull(message = "Məhsul ID-si boş ola bilməz")
    private Long productId;

    @NotNull(message = "Miqdar boş ola bilməz")
    @Min(value = 1, message = "Miqdar ən azı 1 olmalıdır")
    private Integer quantity;
}