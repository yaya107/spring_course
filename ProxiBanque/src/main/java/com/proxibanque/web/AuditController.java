package com.proxibanque.web;

import com.proxibanque.model.BanqueException;
import com.proxibanque.repository.AgenceRepository;
import com.proxibanque.service.AuditService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/agences")
class AuditController {
    record AnomalieResponse(Long clientId, String compte, String message) {}

    private final AuditService service;
    private final AgenceRepository agences;

    AuditController(AuditService service, AgenceRepository agences) { this.service = service; this.agences = agences; }

    @GetMapping("/{id}/audit")
    List<AnomalieResponse> auditer(@PathVariable String id) {
        var agence = agences.findById(id).orElseThrow(() -> new BanqueException("Agence introuvable : " + id));
        return service.auditer(agence).stream()
            .map(a -> new AnomalieResponse(a.client().getId(), a.compte().getNumero(), a.message())).toList();
    }
}
