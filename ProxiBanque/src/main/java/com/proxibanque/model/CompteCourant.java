package com.proxibanque.model;

import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
public class CompteCourant extends Compte {
    public static final double DECOUVERT_DEFAUT = 1000;
    private double decouvert;

    protected CompteCourant() {}

    public CompteCourant(String numero, double solde, LocalDate date) { this(numero, solde, date, DECOUVERT_DEFAUT); }

    public CompteCourant(String numero, double solde, LocalDate date, double decouvert) {
        super(numero, solde, date);
        this.decouvert = decouvert;
    }

    @Override public double getDecouvertAutorise() { return decouvert; }
}
