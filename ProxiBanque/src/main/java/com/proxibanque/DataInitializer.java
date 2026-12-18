package com.proxibanque;

import com.proxibanque.model.*;
import com.proxibanque.repository.AgenceRepository;
import com.proxibanque.service.ClientService;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/** Jeu de données de démonstration (base H2 en mémoire, vide à chaque démarrage). */
@Component
@Profile("!test")
class DataInitializer implements CommandLineRunner {
    private final AgenceRepository agences;
    private final ClientService clients;

    DataInitializer(AgenceRepository agences, ClientService clients) { this.agences = agences; this.clients = clients; }

    @Override
    public void run(String... args) {
        LocalDate d = LocalDate.now();
        Gerant gerant = new Gerant("Martin", "Paul");
        Conseiller conseiller = new Conseiller("Durand", "Julie");
        gerant.ajouterConseiller(conseiller);
        conseiller = agences.save(new Agence("AG001", d, gerant)).getConseillers().get(0); // save = merge

        Client alice = new Client("Dupont", "Alice", "1 rue A", "75001", "Paris", "0102030405", TypeClient.PARTICULIER);
        alice.setCompteCourant(new CompteCourant("CC-ALICE", 2_000, d));
        alice.setCompteEpargne(new CompteEpargne("CE-ALICE", 800_000, d));
        alice.ajouterCarte(new Carte(TypeCarte.VISA_PREMIER));
        clients.creer(conseiller.getId(), alice);

        Client bob = new Client("Leroy", "Bob", "2 rue B", "69001", "Lyon", "0607080910", TypeClient.PARTICULIER);
        bob.setCompteCourant(new CompteCourant("CC-BOB", -6_000, d, 10_000));
        clients.creer(conseiller.getId(), bob);
    }
}
