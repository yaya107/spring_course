package com.proxibanque.web;

import com.proxibanque.model.BanqueException;
import com.proxibanque.model.Compte;
import com.proxibanque.repository.CompteRepository;
import com.proxibanque.service.VirementService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/virements")
class VirementController {
    record VirementRequest(String source, String destination, double montant) {}
    record VirementResponse(String source, double soldeSource, String destination, double soldeDestination) {}

    private final VirementService service;
    private final CompteRepository comptes;

    VirementController(VirementService service, CompteRepository comptes) { this.service = service; this.comptes = comptes; }

    @PostMapping
    VirementResponse virer(@RequestBody VirementRequest r) {
        Compte src = compte(r.source()), dst = compte(r.destination());
        service.virer(src, dst, r.montant());
        return new VirementResponse(src.getNumero(), src.getSolde(), dst.getNumero(), dst.getSolde());
    }

    private Compte compte(String numero) {
        return comptes.findById(numero).orElseThrow(() -> new BanqueException("Compte introuvable : " + numero));
    }
}
