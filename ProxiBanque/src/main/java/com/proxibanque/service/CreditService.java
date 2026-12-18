package com.proxibanque.service;

import com.proxibanque.model.BanqueException;
import org.springframework.stereotype.Service;

/** Simulation de crédit (mensualités constantes). */
@Service
public class CreditService {
    public enum TypeCredit {
        CONSOMMATION(0.06), IMMOBILIER(0.025);
        final double tauxAnnuel;
        TypeCredit(double t) { tauxAnnuel = t; }
    }

    public double mensualite(TypeCredit type, double capital, int mois) {
        if (capital <= 0 || mois <= 0) throw new BanqueException("Capital et durée doivent être positifs");
        double t = type.tauxAnnuel / 12;
        return capital * t / (1 - Math.pow(1 + t, -mois));
    }

    public double coutTotal(TypeCredit type, double capital, int mois) {
        return mensualite(type, capital, mois) * mois - capital;
    }
}
