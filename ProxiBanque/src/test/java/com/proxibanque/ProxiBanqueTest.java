package com.proxibanque;

import static org.junit.jupiter.api.Assertions.*;

import com.proxibanque.model.*;
import com.proxibanque.repository.AgenceRepository;
import com.proxibanque.service.*;
import com.proxibanque.service.PatrimoineService.*;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@ActiveProfiles("test")
@Transactional // chaque test est annulé en fin d'exécution
class ProxiBanqueTest {
    static final LocalDate D = LocalDate.of(2026, 1, 1);

    Gerant gerant;
    Conseiller conseiller;
    Agence agence;
    @Autowired ClientService clients;
    @Autowired AgenceRepository agences;
    @Autowired VirementService virements;
    @Autowired PatrimoineService patrimoine;
    @Autowired AuditService audit;
    @Autowired CreditService credit;
    Client alice, bob;

    @BeforeEach
    void setUp() {
        gerant = new Gerant("Martin", "Paul");
        conseiller = new Conseiller("Durand", "Julie");
        gerant.ajouterConseiller(conseiller);
        agence = agences.save(new Agence("AG001", D, gerant)); // merge : on reprend les instances persistées
        gerant = agence.getGerant();
        conseiller = gerant.getConseillers().get(0);
        alice = clients.creer(conseiller.getId(), client(TypeClient.PARTICULIER));
        alice.setCompteCourant(new CompteCourant("CC1", 2000, D));
        alice.setCompteEpargne(new CompteEpargne("CE1", 800_000, D));
        alice.ajouterCarte(new Carte(TypeCarte.VISA_PREMIER));
        bob = clients.creer(conseiller.getId(), client(TypeClient.PARTICULIER));
        bob.setCompteCourant(new CompteCourant("CC2", 100, D));
    }

    static Client client(TypeClient t) {
        return new Client("Nom", "Prenom", "1 rue X", "75001", "Paris", "0102030405", t);
    }

    // --- Modèle
    @Test void valeursParDefaut() {
        assertEquals(1000, new CompteCourant("X", 0, D).getDecouvertAutorise());
        assertEquals(0.03, new CompteEpargne("Y", 0, D).getTaux());
    }

    @Test void identifiantAgenceDoitFaire5CaracteresAlphanumeriques() {
        assertThrows(BanqueException.class, () -> new Agence("AB", D, gerant));
        assertThrows(BanqueException.class, () -> new Agence("AB-12", D, gerant));
        assertThrows(BanqueException.class, () -> new Agence(null, D, gerant));
        assertDoesNotThrow(() -> new Agence("a1B2c", D, gerant));
    }

    @Test void clientFortuneAuDessusDe500000() {
        assertTrue(alice.isFortune());
        assertFalse(bob.isFortune());
    }

    @Test void conseillerLimiteA10Clients() {
        for (int i = 3; i <= 10; i++) clients.creer(conseiller.getId(), client(TypeClient.PARTICULIER));
        assertThrows(BanqueException.class, () -> clients.creer(conseiller.getId(), client(TypeClient.PARTICULIER)));
    }

    // --- Clients
    @Test void crudClient() {
        clients.modifier(bob.getId(), "2 rue Y", "69001", "Lyon", "0600000000");
        assertEquals("Lyon", clients.lire(bob.getId()).getVille());
        assertThrows(BanqueException.class, () -> clients.lire(99_999));
        assertThrows(BanqueException.class, () -> clients.creer(99_999L, client(TypeClient.PARTICULIER)));
    }

    @Test void suppressionClientSupprimeComptesEtDesactiveCartes() {
        Carte carte = alice.getCartes().get(0);
        long id = alice.getId();
        clients.supprimer(id);
        assertFalse(carte.isActive());
        assertThrows(BanqueException.class, () -> clients.lire(id));
        assertFalse(conseiller.getClients().contains(alice));
    }

    @Test void suppressionClientAvecPlacements() {
        patrimoine.placer(alice, alice.getCompteEpargne(), new PatrimoineService.Produit("ETF", PatrimoineService.Bourse.TOKYO, false), 1000);
        long id = alice.getId();
        assertDoesNotThrow(() -> clients.supprimer(id));
        assertThrows(BanqueException.class, () -> clients.lire(id));
    }

    // --- Virement
    @Test void virementNominal() {
        virements.virer(alice.getCompteEpargne(), bob.getCompteCourant(), 1000);
        assertEquals(799_000, alice.getCompteEpargne().getSolde());
        assertEquals(1100, bob.getCompteCourant().getSolde());
    }

    @Test void virementPossibleDansLeDecouvert() {
        virements.virer(bob.getCompteCourant(), alice.getCompteCourant(), 1100);
        assertEquals(-1000, bob.getCompteCourant().getSolde());
    }

    @Test void virementRefuseAuDelaDuDecouvert() {
        assertThrows(BanqueException.class,
            () -> virements.virer(bob.getCompteCourant(), alice.getCompteCourant(), 1101));
        assertEquals(100, bob.getCompteCourant().getSolde());
        assertEquals(2000, alice.getCompteCourant().getSolde());
    }

    @Test void virementRefuseDepuisEpargneSansDecouvert() {
        assertThrows(BanqueException.class,
            () -> virements.virer(new CompteEpargne("E", 10, D), bob.getCompteCourant(), 11));
    }

    @Test void virementMontantEtComptesInvalides() {
        var vs = virements;
        assertThrows(BanqueException.class, () -> vs.virer(alice.getCompteCourant(), bob.getCompteCourant(), 0));
        assertThrows(BanqueException.class, () -> vs.virer(alice.getCompteCourant(), bob.getCompteCourant(), -5));
        assertThrows(BanqueException.class, () -> vs.virer(alice.getCompteCourant(), alice.getCompteCourant(), 10));
        assertThrows(BanqueException.class, () -> vs.virer(null, bob.getCompteCourant(), 10));
    }

    // --- Gestion de patrimoine
    final Produit etf = new Produit("ETF CAC40", Bourse.PARIS, false);
    final Produit cdo = new Produit("Subprime CDO", Bourse.NEW_YORK, true);

    @Test void placementClientFortune() {
        var ps = patrimoine;
        ps.placer(alice, alice.getCompteEpargne(), etf, 100_000);
        assertEquals(1, ps.placementsDe(alice).size());
        assertEquals(700_000, alice.getCompteEpargne().getSolde());
    }

    @Test void placementToxiqueRefuse() {
        assertThrows(BanqueException.class,
            () -> patrimoine.placer(alice, alice.getCompteEpargne(), cdo, 1000));
        assertEquals(800_000, alice.getCompteEpargne().getSolde());
    }

    @Test void placementClientNonFortuneRefuse() {
        assertThrows(BanqueException.class,
            () -> patrimoine.placer(bob, bob.getCompteCourant(), etf, 10));
    }

    @Test void placementDepuisCompteDunAutreRefuse() {
        assertThrows(BanqueException.class,
            () -> patrimoine.placer(alice, bob.getCompteCourant(), etf, 10));
    }

    // --- Audit
    @Test void auditSignaleParticulierDebiteurDePlusDe5000() {
        bob.setCompteCourant(new CompteCourant("CC2a", -5001, D, 10_000));
        var res = audit.auditer(agence);
        assertEquals(1, res.size());
        assertSame(bob, res.get(0).client());
    }

    @Test void auditSeuilParticulierExactementEgalEstOk() {
        bob.setCompteCourant(new CompteCourant("CC2b", -5000, D, 10_000));
        assertTrue(audit.auditer(agence).isEmpty());
    }

    @Test void auditEntrepriseSeuil50000() {
        Client e = clients.creer(conseiller.getId(), client(TypeClient.ENTREPRISE));
        e.setCompteCourant(new CompteCourant("CC3a", -40_000, D, 100_000));
        assertTrue(audit.auditer(agence).isEmpty()); // -40k tolérable pour une entreprise
        e.setCompteCourant(new CompteCourant("CC3b", -50_001, D, 100_000));
        assertEquals(1, audit.auditer(agence).size());
    }

    // --- Crédit
    @Test void simulationCredit() {
        var cs = credit;
        double m = cs.mensualite(CreditService.TypeCredit.IMMOBILIER, 200_000, 240);
        assertEquals(1059.8, m, 0.5);
        assertEquals(m * 240 - 200_000, cs.coutTotal(CreditService.TypeCredit.IMMOBILIER, 200_000, 240), 1e-6);
        assertTrue(cs.mensualite(CreditService.TypeCredit.CONSOMMATION, 10_000, 36)
                 > cs.mensualite(CreditService.TypeCredit.IMMOBILIER, 10_000, 36));
        assertThrows(BanqueException.class, () -> cs.mensualite(CreditService.TypeCredit.CONSOMMATION, 0, 12));
    }
}
