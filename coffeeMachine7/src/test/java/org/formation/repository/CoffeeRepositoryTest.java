package org.formation.repository;

import org.formation.entity.Coffee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

/// sliced tests
@DataJpaTest
public class CoffeeRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;
    @Autowired
    private CoffeeRepository repository;

    @Test
    void persistedCoffeeShouldBeFoundByName(){
        entityManager.persist(new Coffee("Test", 67));
        entityManager.persist(new Coffee("Test", 88));
        entityManager.persist(new Coffee("Test", 4));
        entityManager.flush();
        entityManager.clear();


        List<Coffee> foundCoffees = repository.findByName("Test");

        assertThat(foundCoffees)
                .hasSize(3)
                .extracting(Coffee::getName,  Coffee::getPrice)
                .containsExactlyInAnyOrder(
                        tuple("Test", 67),
                        tuple("Test", 88),
                        tuple("Test", 4)
                );



        ///junit 5
        /// assertJ
        /// Mockito
        /// hamcrest matchers
    }


}
