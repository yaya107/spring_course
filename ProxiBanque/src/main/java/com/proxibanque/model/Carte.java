package com.proxibanque.model;

import jakarta.persistence.*;

@Entity
public class Carte {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private TypeCarte type;
    private boolean active = true;
    @ManyToOne
    private Client client;

    protected Carte() {}
    public Carte(TypeCarte type) { this.type = type; }

    public Long getId() { return id; }
    public TypeCarte getType() { return type; }
    public boolean isActive() { return active; }
    public void desactiver() { active = false; }
    void setClient(Client c) { client = c; }
}
