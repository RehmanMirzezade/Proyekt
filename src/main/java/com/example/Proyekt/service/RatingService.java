package com.example.Proyekt.service;

import com.example.Proyekt.dto.RatingRequestDto;
import com.example.Proyekt.dto.RatingResponseDto;
import com.example.Proyekt.entity.Rating;
import com.example.Proyekt.exception.ResourceNotFoundException;
import com.example.Proyekt.repository.ProductRepository;
import com.example.Proyekt.repository.RatingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepository;
    private final ProductRepository productRepository;

    @Transactional
    public RatingResponseDto addRating(RatingRequestDto dto) {
        if (!productRepository.existsById(dto.getProductId())) {
            throw new ResourceNotFoundException("Məhsul tapılmadı. ID: " + dto.getProductId());
        }

        Rating saved = ratingRepository.save(
                Rating.builder()
                        .rating(dto.getRating())
                        .productId(dto.getProductId())
                        .build()
        );
        return toDto(saved);
    }

    public List<RatingResponseDto> getRatingsByProduct(Long productId) {
        return ratingRepository.findByProductId(productId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    private RatingResponseDto toDto(Rating rating) {
        return RatingResponseDto.builder()
                .id(rating.getId())
                .rating(rating.getRating())
                .productId(rating.getProductId())
                .build();
    }
}