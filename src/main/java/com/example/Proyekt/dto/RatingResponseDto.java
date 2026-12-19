package com.example.Proyekt.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RatingResponseDto {

    private Long id;
    private Double rating;
    private Long productId;
}