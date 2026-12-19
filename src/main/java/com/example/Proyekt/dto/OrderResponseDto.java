package com.example.Proyekt.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponseDto {

    private Long id;
    private String firstName;
    private String lastName;
    private Long stateId;
    private String city;
    private String address;
    private String zip;
    private String phone;
    private String email;
    private boolean agree;
    private LocalDateTime createdAt;
    private BigDecimal totalAmount;
    private List<OrderItemResponseDto> items;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class OrderItemResponseDto {
        private Long productId;
        private Integer quantity;
        private Long ownerId;
        private BigDecimal unitPrice;
    }
}