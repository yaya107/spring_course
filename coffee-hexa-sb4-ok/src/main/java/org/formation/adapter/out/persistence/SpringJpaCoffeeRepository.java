package org.formation.adapter.out.persistence;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SpringJpaCoffeeRepository extends JpaRepository<CoffeeJpaEntity, Long> {

    @EntityGraph(attributePaths = "reviews")
    @Query("select distinct c from CoffeeJpaEntity c")
    List<CoffeeJpaEntity> findAllWithReviews();
}
