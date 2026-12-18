package org.formation.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CoffeeCreateDto(
        @NotBlank(message = "Coffee name cannot be null")
        String name,
        @Min(value = 1, message = "price should be over 0")
        @Max(value = 200, message = "Price should be below 201")
        int price) { }
