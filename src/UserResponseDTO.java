// dto/user/UserResponseDTO.java
package com.example.demo.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

public record UserResponseDTO(
        @Schema(description = "ID пользователя", example = "1")
        Long id,

        @Schema(description = "Имя пользователя", example = "Иван Петров")
        String name,

        @Schema(description = "Email", example = "ivan@example.com")
        String email,

        @Schema(description = "Телефон", example = "+7 (999) 123-45-67")
        String phone,

        @Schema(description = "Дата регистрации")
        LocalDateTime createdAt
) {}