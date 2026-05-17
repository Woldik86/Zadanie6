// dto/user/UserRequestDTO.java
package com.example.demo.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequestDTO(
        @Schema(description = "Имя пользователя", example = "Иван Петров")
        @NotBlank(message = "Имя обязательно")
        @Size(min = 2, max = 100)
        String name,

        @Schema(description = "Email", example = "ivan@example.com")
        @NotBlank(message = "Email обязателен")
        @Email
        String email,

        @Schema(description = "Телефон", example = "+7 (999) 123-45-67")
        String phone
) {}