package org.formation.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import org.formation.dto.CoffeeCreateDto;
import org.formation.dto.CoffeeDto;
import org.formation.dto.CoffeeUpdateDto;
import org.formation.entity.Coffee;
import org.formation.mapper.CoffeeMapper;
import org.formation.repository.CoffeeRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CoffeeServiceImpl implements CoffeeService {

    private final CoffeeRepository repository;
    private final CoffeeMapper mapper;



    @PostConstruct
    void initDb(){
        repository.saveAll( List.of(
                new Coffee("Cappuccino", 23),
                new Coffee("Latte", 34),
                new Coffee("Granador from Service", 67)

        ));
    }

    @PreDestroy
    void tearDown(){
        System.out.println("===========>>> CoffeeServiceImpl tearDown");
    }


    @Override
    @Transactional(readOnly = true)
    public List<CoffeeDto> allCoffees() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CoffeeDto> allCoffees(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CoffeeDto> getCoffee(Long id) {
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    public CoffeeDto createCoffee(CoffeeCreateDto dto) {
        Coffee entity = mapper.toEntity(dto);
        Coffee saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    public Optional<CoffeeDto> updateCoffee(Long id, CoffeeUpdateDto dto) {
        return repository.findById(id).map( existing ->{
            mapper.updateEntity(existing, dto);
            return mapper.toDto(existing);
        });
    }
}
