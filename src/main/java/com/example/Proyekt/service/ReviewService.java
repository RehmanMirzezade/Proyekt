package com.example.Proyekt.service;

import com.example.Proyekt.dto.ReviewRequestDto;
import com.example.Proyekt.dto.ReviewResponseDto;
import com.example.Proyekt.entity.Review;
import com.example.Proyekt.entity.User;
import com.example.Proyekt.exception.ResourceNotFoundException;
import com.example.Proyekt.repository.ProductRepository;
import com.example.Proyekt.repository.ReviewRepository;
import com.example.Proyekt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Transactional
    public ReviewResponseDto createReview(ReviewRequestDto dto) {
        if (!productRepository.existsById(dto.getProductId())) {
            throw new ResourceNotFoundException("Məhsul tapılmadı. ID: " + dto.getProductId());
        }

        Long currentUserId = resolveCurrentUserId();

        Review saved = reviewRepository.save(
                Review.builder()
                        .title(dto.getTitle())
                        .comment(dto.getComment())
                        .productId(dto.getProductId())
                        .userId(currentUserId)
                        .build()
        );
        return toDto(saved);
    }

    @Transactional
    public ReviewResponseDto updateReview(Long reviewId, ReviewRequestDto dto) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Rəy tapılmadı. ID: " + reviewId));

        if (!productRepository.existsById(dto.getProductId())) {
            throw new ResourceNotFoundException("Məhsul tapılmadı. ID: " + dto.getProductId());
        }

        review.setTitle(dto.getTitle());
        review.setComment(dto.getComment());
        review.setProductId(dto.getProductId());

        return toDto(reviewRepository.save(review));
    }

    public ReviewResponseDto getReview(Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Rəy tapılmadı. ID: " + reviewId));
        return toDto(review);
    }

    public List<ReviewResponseDto> getReviewsByProduct(Long productId) {
        return reviewRepository.findByProductId(productId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional
    public void deleteReview(Long reviewId) {
        if (!reviewRepository.existsById(reviewId)) {
            throw new ResourceNotFoundException("Rəy tapılmadı. ID: " + reviewId);
        }
        reviewRepository.deleteById(reviewId);
    }

    private Long resolveCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            throw new IllegalStateException("Aktiv istifadəçi tapılmadı");
        }
        String principal = auth.getName();
        return userRepository.findByEmail(principal)
                .map(User::getId)
                .orElseThrow(() -> new ResourceNotFoundException("İstifadəçi tapılmadı: " + principal));
    }

    private ReviewResponseDto toDto(Review review) {
        return ReviewResponseDto.builder()
                .id(review.getId())
                .title(review.getTitle())
                .comment(review.getComment())
                .productId(review.getProductId())
                .userId(review.getUserId())
                .build();
    }
}