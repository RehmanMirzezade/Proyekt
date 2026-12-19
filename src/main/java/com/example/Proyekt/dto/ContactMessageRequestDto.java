package com.example.Proyekt.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactMessageRequestDto {

    @NotBlank(message = "Ad və soyad boş ola bilməz")
    private String fullName;

    @NotBlank(message = "Email boş ola bilməz")
    @Email(message = "Düzgün email ünvanı daxil edin")
    private String email;

    @NotBlank(message = "Mövzu boş ola bilməz")
    private String subject;

    @NotBlank(message = "Mesaj mətni boş ola bilməz")
    private String message;
}