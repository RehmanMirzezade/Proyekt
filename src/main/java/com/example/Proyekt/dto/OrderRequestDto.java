package com.example.Proyekt.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequestDto {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotNull
    private Long stateId;

    @NotBlank
    private String city;

    @NotBlank
    private String address;

    @NotBlank
    private String zip;

    @NotBlank
    private String phone;

    @Email
    @NotBlank
    private String email;

    @AssertTrue
    private boolean isAgree;

    @NotNull
    private Long cardNumber;

    @Min(1)
    @Max(12)
    private Integer expirationMonth;

    @NotNull
    private Integer expirationYear;

    @NotNull
    private Integer cardSecurityCode;

    @NotEmpty
    @Valid
    private List<OrderItemRequestDto> products;
}