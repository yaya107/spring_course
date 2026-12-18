package com.proxibanque.repository;

import com.proxibanque.model.*;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlacementRepository extends JpaRepository<Placement, Long> {
    List<Placement> findByClient(Client client);

    void deleteByClient(Client client);
}
