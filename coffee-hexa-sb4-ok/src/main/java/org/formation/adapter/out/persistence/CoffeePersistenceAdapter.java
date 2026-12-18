package org.formation.adapter.out.persistence;


import java.util.List;
import java.util.Optional;
import org.formation.domain.model.Coffee;
import org.formation.domain.port.out.CoffeeRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class CoffeePersistenceAdapter implements CoffeeRepositoryPort {

    private final SpringJpaCoffeeRepository repository;
    private final CoffeePersistenceMapper mapper;

    public CoffeePersistenceAdapter(SpringJpaCoffeeRepository repository,
                                    CoffeePersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<Coffee> findAll() {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Optional<Coffee> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Coffee save(Coffee coffee) {
        if (coffee.getId() == null) {
            CoffeeJpaEntity created = repository.save(mapper.toEntity(coffee));
            return mapper.toDomain(created);
        }
        CoffeeJpaEntity managed = repository.findById(coffee.getId())
                .orElseThrow(() -> new IllegalStateException("Coffee not found: " + coffee.getId()));
        mapper.updateEntity(managed, coffee);
        return mapper.toDomain(managed);
    }

    @Override
    public List<Coffee> findAllWithReviews() {
        return repository.findAllWithReviews().stream().map(mapper::toDomain).toList();
    }
}