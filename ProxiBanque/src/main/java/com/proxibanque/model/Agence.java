package com.proxibanque.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
public class Agence {
    @Id
    private String id;
    private LocalDate dateCreation;
    @OneToOne(cascade = CascadeType.ALL)
    private Gerant gerant;

    protected Agence() {}

    public Agence(String id, LocalDate dateCreation, Gerant gerant) {
        if (id == null || !id.matches("[A-Za-z0-9]{5}"))
            throw new BanqueException("L'identifiant d'agence doit faire 5 caractères alphanumériques");
        this.id = id; this.dateCreation = dateCreation; this.gerant = gerant;
    }

    public String getId() { return id; }
    public LocalDate getDateCreation() { return dateCreation; }
    public Gerant getGerant() { return gerant; }
    public List<Conseiller> getConseillers() { return gerant.getConseillers(); }
}
