package com.example.Proyekt.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactMessageResponseDto {

    private Long id;
    private String fullName;
    private String email;
    private String subject;
    private String message;
    private LocalDateTime createdAt;
}