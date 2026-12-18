package org.formation.adapter.out.persistence;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.formation.domain.model.Coffee;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "coffee")
@Getter
@Setter
@NoArgsConstructor
public class CoffeeJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int price;

    @OneToMany(mappedBy = "coffee", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ReviewJpaEntity> reviews = new ArrayList<>();

}
