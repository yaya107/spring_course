package org.formation.adapter.in.web;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.formation.adapter.in.web.dto.CoffeeCreateDto;
import org.formation.adapter.in.web.dto.CoffeeDto;
import org.formation.adapter.in.web.dto.CoffeeUpdateDto;
import org.formation.domain.model.Coffee;
import org.formation.domain.port.in.CoffeeUpdate;
import org.formation.domain.port.in.ManageCoffeeUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("coffees")
@Tag(name = "Coffees", description = "Gestion du catalogue de cafes")
public class CoffeeController {

    private final ManageCoffeeUseCase useCase;
    private final CoffeeWebMapper mapper;

    public CoffeeController(ManageCoffeeUseCase useCase, CoffeeWebMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @GetMapping
    @Operation(summary = "Lister tous les cafes")
    public List<CoffeeDto> all() {
        return useCase.listCoffees().stream().map(mapper::toDto).toList();
    }

    @GetMapping("{id}")
    @Operation(summary = "Obtenir un cafe par identifiant")
    public ResponseEntity<CoffeeDto> byId(@PathVariable Long id) {
        return useCase.getCoffeeById(id)
                .map(mapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Creer un cafe")
    public ResponseEntity<CoffeeDto> create(@RequestBody @Valid CoffeeCreateDto body,
                                            UriComponentsBuilder uriBuilder) {
        Coffee created = useCase.createCoffee(body.name(), body.price());
        CoffeeDto dto = mapper.toDto(created);
        URI location = uriBuilder.path("coffees/{id}").buildAndExpand(dto.id()).toUri();
        return ResponseEntity.created(location).body(dto);
    }

    @PatchMapping("{id}")
    @Operation(summary = "Mettre a jour partiellement un cafe")
    public ResponseEntity<CoffeeDto> patch(@PathVariable Long id,
                                           @RequestBody @Valid CoffeeUpdateDto body) {
        CoffeeUpdate patch = new CoffeeUpdate(body.name(), body.price());
        return useCase.updateCoffee(id, patch)
                .map(mapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @GetMapping("with-reviews-naive")
    public List<CoffeeDto> withReviewsNaive() {
        // listCoffees() utilise findAll() : les avis sont charges en LAZY, un par cafe
        return useCase.listCoffees().stream().map(mapper::toDto).toList();
    }

    @GetMapping("with-reviews")
    public List<CoffeeDto> withReviews() {
        return useCase.listCoffeesWithReviews().stream().map(mapper::toDto).toList();
    }
}