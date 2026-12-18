package com.proxibanque.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class Compte {
    @Id
    private String numero;
    private double solde;
    private LocalDate dateOuverture;

    protected Compte() {}

    protected Compte(String numero, double solde, LocalDate dateOuverture) {
        this.numero = numero;
        this.solde = solde;
        this.dateOuverture = dateOuverture;
    }

    /** Découvert autorisé (0 par défaut). */
    public double getDecouvertAutorise() { return 0; }

    public void debiter(double montant) {
        if (montant <= 0) throw new BanqueException("Montant invalide : " + montant);
        if (solde - montant < -getDecouvertAutorise())
            throw new BanqueException("Solde insuffisant sur le compte " + numero);
        solde -= montant;
    }

    public void crediter(double montant) {
        if (montant <= 0) throw new BanqueException("Montant invalide : " + montant);
        solde += montant;
    }

    public String getNumero() { return numero; }
    public double getSolde() { return solde; }
    public LocalDate getDateOuverture() { return dateOuverture; }
}
