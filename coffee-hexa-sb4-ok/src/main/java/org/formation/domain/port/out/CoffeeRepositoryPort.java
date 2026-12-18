package org.formation.domain.port.out;

import org.formation.domain.model.Coffee;

import java.util.List;
import java.util.Optional;

public interface CoffeeRepositoryPort {
    List<Coffee> findAll();
    Optional<Coffee> findById(Long id);
    Coffee save(Coffee coffee);
    List<Coffee> findAllWithReviews();
}
