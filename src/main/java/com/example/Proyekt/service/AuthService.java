package com.example.Proyekt.service;

import com.example.Proyekt.dto.AuthRequestDto;
import com.example.Proyekt.dto.AuthResponseDto;
import com.example.Proyekt.dto.RefreshTokenRequestDto;
import com.example.Proyekt.entity.User;
import com.example.Proyekt.exception.BadRequestException;
import com.example.Proyekt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    @Transactional
    public AuthResponseDto register(AuthRequestDto dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new BadRequestException("Bu istifadəçi adı artıq mövcuddur");
        }

        User user = User.builder()
                .username(dto.getUsername())
                .password(dto.getPassword())
                .build();

        userRepository.save(user);
        return issueTokens(user);
    }

    public AuthResponseDto authenticate(AuthRequestDto dto) {
        User user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new BadRequestException("İstifadəçi adı və ya şifrə yanlışdır"));

        if (!user.getPassword().equals(dto.getPassword())) {
            throw new BadRequestException("İstifadəçi adı və ya şifrə yanlışdır");
        }

        return issueTokens(user);
    }

    public AuthResponseDto refreshToken(RefreshTokenRequestDto dto) {
        return AuthResponseDto.builder()
                .accessToken("new-access-token")
                .refreshToken(dto.getRefreshToken())
                .tokenType("Bearer")
                .build();
    }

    private AuthResponseDto issueTokens(User user) {
        return AuthResponseDto.builder()
                .accessToken("access-token-" + user.getUsername())
                .refreshToken("refresh-token-" + user.getUsername())
                .tokenType("Bearer")
                .build();
    }
}