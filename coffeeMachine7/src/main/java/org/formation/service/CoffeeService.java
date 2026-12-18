package org.formation.service;

import org.formation.dto.CoffeeCreateDto;
import org.formation.dto.CoffeeDto;
import org.formation.dto.CoffeeUpdateDto;
import org.formation.entity.Coffee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.jaxb.SpringDataJaxb;

import java.util.List;
import java.util.Optional;

public interface CoffeeService {

    List<CoffeeDto> allCoffees();
    Page<CoffeeDto> allCoffees(Pageable pageable);
    Optional<CoffeeDto> getCoffee(Long id);
    CoffeeDto createCoffee(CoffeeCreateDto dto);
    Optional<CoffeeDto>  updateCoffee(Long id, CoffeeUpdateDto dto);

}
