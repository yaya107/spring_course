package com.proxibanque.service;

import com.proxibanque.model.*;
import com.proxibanque.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** CRUD client. La suppression emporte comptes et désactivation des cartes. */
@Service
@Transactional
public class ClientService {
    private final ClientRepository clients;
    private final ConseillerRepository conseillers;
    private final PlacementRepository placements;

    public ClientService(ClientRepository clients, ConseillerRepository conseillers, PlacementRepository placements) {
        this.clients = clients; this.conseillers = conseillers; this.placements = placements;
    }

    public Client creer(Long conseillerId, Client c) {
        Conseiller conseiller = conseillers.findById(conseillerId)
            .orElseThrow(() -> new BanqueException("Conseiller introuvable : " + conseillerId));
        conseiller.ajouterClient(c); // vérifie la limite de 10 clients
        return clients.save(c);
    }

    @Transactional(readOnly = true)
    public Client lire(long id) {
        return clients.findById(id).orElseThrow(() -> new BanqueException("Client introuvable : " + id));
    }

    public Client modifier(long id, String adresse, String codePostal, String ville, String telephone) {
        Client c = lire(id);
        c.setAdresse(adresse); c.setCodePostal(codePostal); c.setVille(ville); c.setTelephone(telephone);
        return c;
    }

    public void supprimer(long id) {
        Client c = lire(id);
        c.desactiverCartes();
        c.getConseiller().retirerClient(c);
        placements.deleteByClient(c);
        clients.delete(c); // comptes supprimés en cascade
    }
}
