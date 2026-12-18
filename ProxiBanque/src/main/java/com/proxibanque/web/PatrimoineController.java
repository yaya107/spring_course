package com.proxibanque.web;

import com.proxibanque.model.*;
import com.proxibanque.repository.ClientRepository;
import com.proxibanque.service.PatrimoineService;
import com.proxibanque.service.PatrimoineService.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patrimoine")
class PatrimoineController {
    record PlacementRequest(Long clientId, String compte, String produit, Bourse bourse, boolean toxique, double montant) {}
    record PlacementResponse(Long id, String produit, String bourse, double montant) {
        static PlacementResponse of(Placement p) { return new PlacementResponse(p.getId(), p.getProduit(), p.getBourse(), p.getMontant()); }
    }

    private final PatrimoineService service;
    private final ClientRepository clients;

    PatrimoineController(PatrimoineService service, ClientRepository clients) { this.service = service; this.clients = clients; }

    @PostMapping("/placements")
    PlacementResponse placer(@RequestBody PlacementRequest r) {
        Client c = client(r.clientId());
        Compte source = java.util.stream.Stream.of(c.getCompteCourant(), c.getCompteEpargne())
            .filter(x -> x != null && x.getNumero().equals(r.compte())).findFirst()
            .orElseThrow(() -> new BanqueException("Le compte source n'appartient pas au client"));
        return PlacementResponse.of(service.placer(c, source, new Produit(r.produit(), r.bourse(), r.toxique()), r.montant()));
    }

    @GetMapping("/{clientId}/placements")
    List<PlacementResponse> placements(@PathVariable long clientId) {
        return service.placementsDe(client(clientId)).stream().map(PlacementResponse::of).toList();
    }

    private Client client(Long id) {
        return clients.findById(id).orElseThrow(() -> new BanqueException("Client introuvable : " + id));
    }
}
