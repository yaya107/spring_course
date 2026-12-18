package org.formation.application;

import org.formation.domain.model.Coffee;
import org.formation.domain.port.in.CoffeeUpdate;
import org.formation.domain.port.in.ManageCoffeeUseCase;
import org.formation.domain.port.out.CoffeeRepositoryPort;
import org.formation.domain.port.out.TransactionRunner;

import java.util.List;
import java.util.Optional;

public class CoffeeService  implements ManageCoffeeUseCase {

    private final TransactionRunner tx;
    private final CoffeeRepositoryPort repository;

    public CoffeeService(TransactionRunner tx, CoffeeRepositoryPort repository) {
        this.tx = tx;
        this.repository = repository;
    }

    @Override
    public List<Coffee> listCoffees() {
        return tx.executeReadOnly(repository::findAll);
    }

    @Override
    public Optional<Coffee> getCoffeeById(Long id) {
        return tx.executeReadOnly(() -> repository.findById(id));
    }

    @Override
    public Coffee createCoffee(String name, int price) {
        return tx.execute(()->repository.save(Coffee.newCoffee(name, price)));
    }

    @Override
    public Optional<Coffee> updateCoffee(Long id, CoffeeUpdate patch) {
        return tx.execute(()-> repository.findById(id).map(coffee ->{
            if (patch.name() != null) {
                coffee.rename(patch.name());
            }
            if (patch.price() != null) {
                coffee.changePrice(patch.price());
            }
            return repository.save(coffee);
        }));
    }

    @Override
    public List<Coffee> listCoffeesWithReviews() {
        return tx.executeReadOnly(repository::findAllWithReviews);
    }
}
