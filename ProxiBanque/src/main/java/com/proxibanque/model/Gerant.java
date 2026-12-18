package com.proxibanque.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Gerant extends Employe {
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "gerant_id")
    private List<Conseiller> conseillers = new ArrayList<>();

    protected Gerant() {}
    public Gerant(String nom, String prenom) { super(nom, prenom); }

    public void ajouterConseiller(Conseiller c) { conseillers.add(c); }
    public List<Conseiller> getConseillers() { return List.copyOf(conseillers); }
}
