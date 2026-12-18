package org.formation.adapter.in.web.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CoffeeCreateDto(
        @NotBlank(message = "Coffee name cannot be null")
        String name,
        @Min(value = 0, message = "Price should be positive")
        @Max(value = 200, message = "price should be under 201")
        int price) {
}
