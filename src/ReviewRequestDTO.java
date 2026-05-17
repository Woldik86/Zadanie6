// dto/review/ReviewRequestDTO.java
package com.example.demo.dto.review;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ReviewRequestDTO(
        @Schema(description = "ID пользователя", example = "1")
        @NotNull(message = "ID пользователя обязателен")
        Long userId,

        @Schema(description = "ID ресторана", example = "1")
        @NotNull(message = "ID ресторана обязателен")
        Long restaurantId,

        @Schema(description = "Рейтинг (1-5)", example = "5")
        @NotNull(message = "Рейтинг обязателен")
        @Min(1)
        @Max(5)
        Integer rating,

        @Schema(description = "Текст отзыва", example = "Очень вкусно! Обязательно приду еще")
        @NotBlank(message = "Текст отзыва обязателен")
        @Size(min = 3, max = 2000)
        String comment
) {}