package com.example.Proyekt.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewResponseDto {

    private Long id;
    private String title;
    private String comment;
    private Long productId;
    private Long userId;
}