package com.example.Proyekt.controller;

import com.example.Proyekt.dto.RatingRequestDto;
import com.example.Proyekt.dto.RatingResponseDto;
import com.example.Proyekt.service.RatingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    @PostMapping
    public ResponseEntity<RatingResponseDto> addRating(@Valid @RequestBody RatingRequestDto dto) {
        return ResponseEntity.ok(ratingService.addRating(dto));
    }

    @GetMapping("/{productId}")
    public ResponseEntity<List<RatingResponseDto>> getRatingsByProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(ratingService.getRatingsByProduct(productId));
    }
}