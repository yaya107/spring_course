package com.proxibanque.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Client {
    private static final double SEUIL_FORTUNE = 500_000;

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom, prenom, adresse, codePostal, ville, telephone;
    @Enumerated(EnumType.STRING)
    private TypeClient type;
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private CompteCourant compteCourant;
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private CompteEpargne compteEpargne;
    // Pas de REMOVE : à la suppression du client, les cartes sont conservées mais désactivées.
    @OneToMany(mappedBy = "client", cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    private List<Carte> cartes = new ArrayList<>();
    @ManyToOne
    private Conseiller conseiller;

    protected Client() {}

    public Client(String nom, String prenom, String adresse, String codePostal,
                  String ville, String telephone, TypeClient type) {
        this.nom = nom; this.prenom = prenom; this.adresse = adresse;
        this.codePostal = codePostal; this.ville = ville; this.telephone = telephone; this.type = type;
    }

    /** Somme des soldes de ses comptes. */
    public double patrimoine() {
        return (compteCourant == null ? 0 : compteCourant.getSolde())
             + (compteEpargne == null ? 0 : compteEpargne.getSolde());
    }

    public boolean isFortune() { return patrimoine() > SEUIL_FORTUNE; }

    public void ajouterCarte(Carte c) { cartes.add(c); c.setClient(this); }

    /** Suppression logique des cartes : désactivées et détachées du client. */
    public void desactiverCartes() { cartes.forEach(c -> { c.desactiver(); c.setClient(null); }); }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getAdresse() { return adresse; }
    public String getCodePostal() { return codePostal; }
    public String getVille() { return ville; }
    public String getTelephone() { return telephone; }
    public TypeClient getType() { return type; }
    public CompteCourant getCompteCourant() { return compteCourant; }
    public CompteEpargne getCompteEpargne() { return compteEpargne; }
    public List<Carte> getCartes() { return List.copyOf(cartes); }
    public Conseiller getConseiller() { return conseiller; }

    public void setNom(String v) { nom = v; }
    public void setPrenom(String v) { prenom = v; }
    public void setAdresse(String v) { adresse = v; }
    public void setCodePostal(String v) { codePostal = v; }
    public void setVille(String v) { ville = v; }
    public void setTelephone(String v) { telephone = v; }
    public void setCompteCourant(CompteCourant c) { compteCourant = c; }
    public void setCompteEpargne(CompteEpargne c) { compteEpargne = c; }
    void setConseiller(Conseiller c) { conseiller = c; }

    @Override public String toString() { return prenom + " " + nom + " (#" + id + ")"; }
}
