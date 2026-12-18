package com.proxibanque.model;

import jakarta.persistence.*;

@Entity
public class Placement {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Client client;
    private String produit;
    private String bourse;
    private double montant;

    protected Placement() {}
    public Placement(Client client, String produit, String bourse, double montant) {
        this.client = client; this.produit = produit; this.bourse = bourse; this.montant = montant;
    }

    public Long getId() { return id; }
    public Client getClient() { return client; }
    public String getProduit() { return produit; }
    public String getBourse() { return bourse; }
    public double getMontant() { return montant; }
}
