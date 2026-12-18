package org.formation.domain.port.in;

import org.formation.domain.model.Coffee;

import java.util.List;
import java.util.Optional;

public interface ManageCoffeeUseCase {
    List<Coffee> listCoffees();
    Optional<Coffee> getCoffeeById(Long id);
    Coffee createCoffee(String name, int price);
    Optional<Coffee> updateCoffee(Long id, CoffeeUpdate patch);
    List<Coffee> listCoffeesWithReviews();
}

