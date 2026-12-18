package com.proxibanque.service;

import com.proxibanque.model.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VirementService {
    /** Virement compte à compte : atomique grâce à la transaction (rollback si une exception est levée). */
    @Transactional
    public void virer(Compte source, Compte destination, double montant) {
        if (source == null || destination == null) throw new BanqueException("Compte inexistant");
        if (source == destination) throw new BanqueException("Comptes source et destination identiques");
        source.debiter(montant);
        destination.crediter(montant);
    }
}
