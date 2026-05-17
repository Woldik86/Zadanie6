// dto/restaurant/RestaurantRequestDTO.java
package com.example.demo.dto.restaurant;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RestaurantRequestDTO(
        @Schema(description = "Название ресторана", example = "Итальянская пиццерия")
        @NotBlank(message = "Название обязательно")
        @Size(min = 2, max = 200)
        String name,

        @Schema(description = "Адрес", example = "ул. Ленина, 15")
        @NotBlank(message = "Адрес обязателен")
        String address,

        @Schema(description = "Кухня", example = "Итальянская")
        String cuisineType,

        @Schema(description = "Часы работы", example = "10:00 - 23:00")
        String workingHours
) {}