package org.formation.adapter.in.web;

import org.formation.adapter.in.web.dto.CoffeeDto;
import org.formation.domain.model.Coffee;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CoffeeWebMapper {
    CoffeeDto toDto(Coffee coffee);
}
