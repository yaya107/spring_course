package org.formation.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.formation.dto.CoffeeCreateDto;
import org.formation.dto.CoffeeDto;
import org.formation.dto.CoffeeUpdateDto;
import org.formation.entity.Coffee;
import org.formation.service.CoffeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("coffees")
@RequiredArgsConstructor
@Slf4j
public class CoffeeController {

    private final CoffeeService service;


    @GetMapping
    List<CoffeeDto> coffees() {
        log.trace("======== TRACE");
        log.debug("======== DEBUG");
        log.info("======== INFO");
        log.warn("======== WARN");
        log.error("======== ERROR");
        return service.allCoffees();
    }

    @GetMapping("paged")
    Page<CoffeeDto> coffeesPaged(@PageableDefault(size = 5) Pageable pageable) {


        return service.allCoffees(pageable);
    }

    @GetMapping("{id}")
    ResponseEntity<CoffeeDto> coffee(@PathVariable Long id) {
        return service.getCoffee(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    CoffeeDto createCoffee(@RequestBody @Valid CoffeeCreateDto dto) {
        return service.createCoffee(dto);
    }

    @PatchMapping("{id}")
    ResponseEntity<CoffeeDto> coffee(@PathVariable Long id, @RequestBody @Valid CoffeeUpdateDto dto) {
        return service.updateCoffee(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


}
