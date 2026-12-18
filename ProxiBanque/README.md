# ProxiBanqueSI

Système d'information de la banque ProxiBanque : Java 21, Spring Boot 4.1.1, Spring Data JPA, base H2 en mémoire.

## Lancer

```bash
mvn test              # 20 tests JUnit
mvn spring-boot:run   # API sur http://localhost:8080
```

## Contenu

- `src/main/java/com/proxibanque` : `model` (entités JPA), `repository`, `service` (règles métier), `web` (API REST)
- `uml/` : diagramme de classes (PNG, SVG, DOT, PlantUML)
- `rapport-architecture.pdf` : rapport d'architecture

## API

| Méthode et chemin | Action |
|---|---|
| `POST /clients`, `GET/PUT/DELETE /clients/{id}` | CRUD client |
| `POST /virements` | Virement de compte à compte |
| `POST /patrimoine/placements` | Placement (clients > 500 000 €) |
| `GET /agences/{id}/audit` | Audit d'agence |
| `GET /credits/simulation?type=&capital=&mois=` | Simulation de crédit |
