package com.proxibanque.model;

import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
public class CompteEpargne extends Compte {
    public static final double TAUX_DEFAUT = 0.03;
    private double taux;

    protected CompteEpargne() {}

    public CompteEpargne(String numero, double solde, LocalDate date) { this(numero, solde, date, TAUX_DEFAUT); }

    public CompteEpargne(String numero, double solde, LocalDate date, double taux) {
        super(numero, solde, date);
        this.taux = taux;
    }

    public double getTaux() { return taux; }
}
