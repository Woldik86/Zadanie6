// dto/restaurant/RestaurantResponseDTO.java
package com.example.demo.dto.restaurant;

import io.swagger.v3.oas.annotations.media.Schema;

public record RestaurantResponseDTO(
        @Schema(description = "ID ресторана", example = "1")
        Long id,

        @Schema(description = "Название ресторана", example = "Итальянская пиццерия")
        String name,

        @Schema(description = "Адрес", example = "ул. Ленина, 15")
        String address,

        @Schema(description = "Кухня", example = "Итальянская")
        String cuisineType,

        @Schema(description = "Часы работы", example = "10:00 - 23:00")
        String workingHours,

        @Schema(description = "Средний рейтинг", example = "4.5")
        Double avgRating
) {}