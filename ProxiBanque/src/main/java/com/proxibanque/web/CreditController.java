package com.proxibanque.web;

import com.proxibanque.service.CreditService;
import com.proxibanque.service.CreditService.TypeCredit;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/credits")
class CreditController {
    record Simulation(double mensualite, double coutTotal) {}

    private final CreditService service;

    CreditController(CreditService service) { this.service = service; }

    @GetMapping("/simulation")
    Simulation simuler(@RequestParam TypeCredit type, @RequestParam double capital, @RequestParam int mois) {
        return new Simulation(service.mensualite(type, capital, mois), service.coutTotal(type, capital, mois));
    }
}
