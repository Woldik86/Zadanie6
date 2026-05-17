// controller/ReviewController.java
package com.example.demo.controller;

import com.example.demo.dto.review.ReviewRequestDTO;
import com.example.demo.dto.review.ReviewResponseDTO;
import com.example.demo.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@Tag(name = "Отзывы", description = "API для работы с отзывами")
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping
    @Operation(summary = "Получить все отзывы")
    public List<ReviewResponseDTO> getAllReviews() {
        return reviewService.getAllReviews();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить отзыв по ID")
    public ReviewResponseDTO getReviewById(@PathVariable Long id) {
        return reviewService.getReviewById(id);
    }

    @GetMapping("/restaurant/{restaurantId}")
    @Operation(summary = "Получить все отзывы о ресторане")
    public List<ReviewResponseDTO> getReviewsByRestaurant(@PathVariable Long restaurantId) {
        return reviewService.getReviewsByRestaurant(restaurantId);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Получить все отзывы пользователя")
    public List<ReviewResponseDTO> getReviewsByUser(@PathVariable Long userId) {
        return reviewService.getReviewsByUser(userId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Создать новый отзыв")
    public ReviewResponseDTO createReview(@Valid @RequestBody ReviewRequestDTO reviewDTO) {
        return reviewService.createReview(reviewDTO);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить отзыв")
    public ReviewResponseDTO updateReview(@PathVariable Long id, @Valid @RequestBody ReviewRequestDTO reviewDTO) {
        return reviewService.updateReview(id, reviewDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить отзыв")
    public void deleteReview(@PathVariable Long id) {
        reviewService.deleteReview(id);
    }
}