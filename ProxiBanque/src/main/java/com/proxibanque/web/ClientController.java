package com.proxibanque.web;

import com.proxibanque.model.*;
import com.proxibanque.service.ClientService;
import java.time.LocalDate;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clients")
class ClientController {
    record ClientRequest(Long conseillerId, String nom, String prenom, String adresse, String codePostal,
                         String ville, String telephone, TypeClient type,
                         Double soldeCourant, Double soldeEpargne) {}
    record ClientUpdate(String adresse, String codePostal, String ville, String telephone) {}
    record ClientResponse(Long id, String nom, String prenom, String adresse, String codePostal, String ville,
                          String telephone, TypeClient type, double patrimoine, boolean fortune,
                          String compteCourant, String compteEpargne) {
        static ClientResponse of(Client c) {
            return new ClientResponse(c.getId(), c.getNom(), c.getPrenom(), c.getAdresse(), c.getCodePostal(),
                c.getVille(), c.getTelephone(), c.getType(), c.patrimoine(), c.isFortune(),
                c.getCompteCourant() == null ? null : c.getCompteCourant().getNumero(),
                c.getCompteEpargne() == null ? null : c.getCompteEpargne().getNumero());
        }
    }

    private final ClientService service;

    ClientController(ClientService service) { this.service = service; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    ClientResponse creer(@RequestBody ClientRequest r) {
        Client c = new Client(r.nom(), r.prenom(), r.adresse(), r.codePostal(), r.ville(), r.telephone(), r.type());
        if (r.soldeCourant() != null)
            c.setCompteCourant(new CompteCourant("CC-" + UUID.randomUUID().toString().substring(0, 8), r.soldeCourant(), LocalDate.now()));
        if (r.soldeEpargne() != null)
            c.setCompteEpargne(new CompteEpargne("CE-" + UUID.randomUUID().toString().substring(0, 8), r.soldeEpargne(), LocalDate.now()));
        return ClientResponse.of(service.creer(r.conseillerId(), c));
    }

    @GetMapping("/{id}")
    ClientResponse lire(@PathVariable long id) { return ClientResponse.of(service.lire(id)); }

    @PutMapping("/{id}")
    ClientResponse modifier(@PathVariable long id, @RequestBody ClientUpdate u) {
        return ClientResponse.of(service.modifier(id, u.adresse(), u.codePostal(), u.ville(), u.telephone()));
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    void supprimer(@PathVariable long id) { service.supprimer(id); }
}
