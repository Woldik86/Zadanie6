// dto/review/ReviewResponseDTO.java
package com.example.demo.dto.review;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

public record ReviewResponseDTO(
        @Schema(description = "ID отзыва", example = "1")
        Long id,

        @Schema(description = "ID пользователя", example = "1")
        Long userId,

        @Schema(description = "Имя пользователя", example = "Иван Петров")
        String userName,

        @Schema(description = "ID ресторана", example = "1")
        Long restaurantId,

        @Schema(description = "Название ресторана", example = "Итальянская пиццерия")
        String restaurantName,

        @Schema(description = "Рейтинг (1-5)", example = "5")
        Integer rating,

        @Schema(description = "Текст отзыва", example = "Очень вкусно!")
        String comment,

        @Schema(description = "Дата создания")
        LocalDateTime createdAt
) {}