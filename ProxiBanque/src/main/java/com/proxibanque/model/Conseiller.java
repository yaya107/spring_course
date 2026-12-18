package com.proxibanque.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Conseiller extends Employe {
    public static final int MAX_CLIENTS = 10;

    @OneToMany(mappedBy = "conseiller")
    private List<Client> clients = new ArrayList<>();

    protected Conseiller() {}
    public Conseiller(String nom, String prenom) { super(nom, prenom); }

    public void ajouterClient(Client c) {
        if (clients.size() >= MAX_CLIENTS)
            throw new BanqueException("Un conseiller ne peut gérer plus de " + MAX_CLIENTS + " clients");
        clients.add(c);
        c.setConseiller(this);
    }

    public void retirerClient(Client c) { clients.remove(c); c.setConseiller(null); }

    public List<Client> getClients() { return List.copyOf(clients); }
}
