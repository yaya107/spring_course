package org.formation.domain.port.in;

import org.jspecify.annotations.Nullable;

public record CoffeeUpdate(@Nullable String name, @Nullable Integer price) {
}
