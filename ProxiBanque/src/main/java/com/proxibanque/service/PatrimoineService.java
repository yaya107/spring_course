package com.proxibanque.service;

import com.proxibanque.model.*;
import com.proxibanque.repository.PlacementRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Gestion de patrimoine : réservée aux clients fortunés (> 500 000 €), placements non toxiques. */
@Service
@Transactional
public class PatrimoineService {
    public enum Bourse { PARIS, NEW_YORK, TOKYO }

    public record Produit(String nom, Bourse bourse, boolean toxique) {}

    private final PlacementRepository placements;

    public PatrimoineService(PlacementRepository placements) { this.placements = placements; }

    public Placement placer(Client client, Compte source, Produit produit, double montant) {
        if (!client.isFortune())
            throw new BanqueException("Gestion de patrimoine réservée aux clients > 500 000 €");
        if (produit.toxique())
            throw new BanqueException("Placement toxique refusé : " + produit.nom());
        if (source != client.getCompteCourant() && source != client.getCompteEpargne())
            throw new BanqueException("Le compte source n'appartient pas au client");
        source.debiter(montant);
        return placements.save(new Placement(client, produit.nom(), produit.bourse().name(), montant));
    }

    @Transactional(readOnly = true)
    public List<Placement> placementsDe(Client c) { return placements.findByClient(c); }
}
