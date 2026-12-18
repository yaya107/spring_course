package org.formation.domain.model;

import org.jspecify.annotations.Nullable;

public record Review(@Nullable Long id, String author, String comment, int rating) {
}
