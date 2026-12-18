package org.formation.adapter.out.persistence;

import org.formation.domain.model.Coffee;
import org.formation.domain.model.Review;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CoffeePersistenceMapper {

    default Coffee toDomain(CoffeeJpaEntity entity) {
        return Coffee.restore(entity.getId(), entity.getName(), entity.getPrice(),
                toDomain(entity.getReviews()));
    }

    List<Review> toDomain(List<ReviewJpaEntity> entities);
    Review toDomain(ReviewJpaEntity entity);

    @Mapping(target = "reviews",  ignore = true)
    CoffeeJpaEntity toEntity(Coffee coffee);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "reviews",  ignore = true)
    @Mapping(target = "id",  ignore = true)
    void updateEntity(@MappingTarget CoffeeJpaEntity entity, Coffee coffee);
}
