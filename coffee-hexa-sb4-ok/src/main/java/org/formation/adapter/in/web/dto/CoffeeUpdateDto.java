package org.formation.adapter.in.web.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record CoffeeUpdateDto(
        String name,
        @Min(value = 0, message = "Price should be positive")
        @Max(value = 200, message = "price should be under 201")
        Integer price
) {
}
