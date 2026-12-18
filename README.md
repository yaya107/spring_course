# Spring Boot Course

Travaux pratiques du cours Java / Spring Boot (EPITA). Le dépôt contient neuf projets Maven indépendants : un projet ProxiBanque complet, des API REST de gestion de cafés, des démonstrations de Spring (injection de dépendances, AOP, Open Session In View) et un exemple de JPA / Hibernate sans Spring.

## Projets

| Dossier | Description |
|---|---|
| `ProxiBanque/` | Système d'information de la banque ProxiBanque : modèle UML, entités JPA, services métier (virement, gestion de patrimoine, audit, crédit), API REST, 20 tests JUnit, rapport d'architecture. |
| `coffeMachine/` | API REST de gestion de cafés : controller, service, repository JPA (H2), DTO, mapper et validation des entrées. |
| `coffeeMachine7/` | Version enrichie de l'API cafés : pagination, Actuator, threads virtuels, niveau de log réglé, tests (`@WebMvcTest`, `@DataJpaTest`). |
| `coffee-hexa-sb4-ok/` | API cafés en **architecture hexagonale** (ports et adaptateurs) : domaine sans Spring, mappers MapStruct, avis (`Review`) et démonstration du problème N+1. |
| `demoExplicite/` | Injection de dépendances avec une configuration **explicite** (`@Configuration` et `@Bean`). |
| `demoimplicite/` | Même démonstration avec une configuration **implicite** (`@ComponentScan`, `@Service`, `@Autowired`). |
| `demoaop/` | Programmation orientée aspect : l'aspect `Audience` s'exécute avant `Performance.perform()`. |
| `demoOSIV/` | Open Session In View : un film est renvoyé avec ses acteurs chargés paresseusement (`Movie` et `Actor`). |
| `simpleentityJPAH20/` | JPA / Hibernate de base, sans Spring : persister et retrouver une entité `Person` (H2). |

## Prérequis

| Projet | Java | Framework |
|---|---|---|
| `ProxiBanque` | 21 | Spring Boot 4.1.1 |
| `coffeMachine`, `coffeeMachine7` | 25 | Spring Boot 4.1.1 |
| `coffee-hexa-sb4-ok` | 21 | Spring Boot 4.0.6 |
| `demoExplicite`, `demoimplicite` | 25 | Spring Boot 4.1.1 |
| `demoaop` | 25 | Spring Boot 4.2.0 |
| `demoOSIV` | 21 | Spring Boot 3.4.5 |
| `simpleentityJPAH20` | 17 | Hibernate 5.4.2 (sans Spring) |

Maven est requis. Tous les projets Spring Boot fournissent le wrapper `./mvnw`, sauf `ProxiBanque`, qui se lance avec `mvn`. `simpleentityJPAH20` n'est pas une application Spring Boot.

## Lancer un projet

```bash
cd coffeMachine        # ou coffeeMachine7 / coffee-hexa-sb4-ok / demoOSIV / demoaop
./mvnw spring-boot:run
```

Pour `ProxiBanque` :

```bash
cd ProxiBanque
mvn spring-boot:run
```

Lancer les tests (remplacer `./mvnw` par `mvn` pour `ProxiBanque`) :

```bash
./mvnw test
```

Avec un JDK plus ancien que celui du projet, la version peut être forcée : `./mvnw -Djava.version=21 test`. Les démos `demoExplicite`, `demoimplicite`, `demoaop` et `coffeMachine`, ainsi que `ProxiBanque`, compilent et passent leurs tests dans ce cas.

Les applications écoutent sur `http://localhost:8080` et utilisent une base H2 en mémoire, recréée à chaque démarrage.

## ProxiBanque

Modélisation et implémentation du système d'information d'une banque en réseau d'agences : un gérant par agence, des conseillers (10 clients au plus chacun), des clients avec compte courant (découvert de 1000 € par défaut) et compte épargne (taux de 3 % par défaut), des cartes Visa Electron et Visa Premier. La suppression d'un client supprime ses comptes et désactive ses cartes.

Le détail de l'architecture est dans `ProxiBanque/rapport-architecture.pdf`, et le diagramme de classes dans `ProxiBanque/uml/`.

Organisation du code (`com.proxibanque`) :

```
├── model        # entités JPA et règles d'intégrité (Agence, Client, Compte, Carte, Placement…)
├── repository   # interfaces Spring Data
├── service      # règles métier, une classe par fonctionnalité
└── web          # contrôleurs REST et conversion des erreurs métier en codes HTTP
```

Au démarrage, `DataInitializer` crée l'agence `AG001`, un conseiller (identifiant 2) et deux clients : Alice (id 1, 800 000 € d'épargne) et Bob (id 2, compte courant débiteur).

| Méthode | URL | Description |
|---|---|---|
| POST | `/clients` | Crée un client rattaché à un conseiller (`conseillerId`) ; comptes initiaux facultatifs |
| GET | `/clients/{id}` | Lit un client |
| PUT | `/clients/{id}` | Modifie adresse, code postal, ville, téléphone |
| DELETE | `/clients/{id}` | Supprime le client, ses comptes et ses placements ; désactive ses cartes |
| POST | `/virements` | Virement de compte à compte |
| POST | `/patrimoine/placements` | Placement en bourse (Paris, New-York, Tokyo) pour un client de plus de 500 000 € |
| GET | `/patrimoine/{clientId}/placements` | Liste les placements d'un client |
| GET | `/agences/{id}/audit` | Audit : particulier débiteur de plus de 5 000 €, entreprise de plus de 50 000 € |
| GET | `/credits/simulation?type=&capital=&mois=` | Mensualité et coût total (`CONSOMMATION` ou `IMMOBILIER`) |

Exemples :

```bash
curl -X POST localhost:8080/virements \
  -H 'Content-Type: application/json' \
  -d '{"source":"CE-ALICE","destination":"CC-BOB","montant":5000}'
```

```bash
curl -X POST localhost:8080/patrimoine/placements \
  -H 'Content-Type: application/json' \
  -d '{"clientId":1,"compte":"CE-ALICE","produit":"ETF CAC40","bourse":"PARIS","toxique":false,"montant":100000}'
```

```bash
curl 'localhost:8080/credits/simulation?type=IMMOBILIER&capital=200000&mois=240'
```

Une règle métier violée renvoie `400` avec `{"message": "..."}` (par exemple un découvert dépassé, un produit toxique ou un client non fortuné) ; un objet introuvable renvoie `404`.

## API des cafés

### `coffeMachine`

Au démarrage, trois cafés sont insérés par le service (`@PostConstruct`).

| Méthode | URL | Description |
|---|---|---|
| GET | `/coffees` | Liste tous les cafés |
| GET | `/coffees/{id}` | Retourne un café, ou 404 s'il n'existe pas |
| POST | `/coffees` | Crée un café |
| PATCH | `/coffees/{id}` | Met à jour le nom et/ou le prix, ou 404 s'il n'existe pas |

```bash
curl -X POST localhost:8080/coffees \
  -H 'Content-Type: application/json' \
  -d '{"name":"Cappuccino","price":50}'
```

```bash
curl -X PATCH localhost:8080/coffees/1 \
  -H 'Content-Type: application/json' \
  -d '{"price":60}'
```

À la création, le nom ne doit pas être vide et le prix doit être strictement positif. À la mise à jour, le prix fourni doit être strictement positif. Une erreur de validation renvoie `422` avec un `ProblemDetail` (JSON) qui liste les erreurs par champ dans la propriété `errors`.

### `coffeeMachine7`

Mêmes routes que `coffeMachine`, plus :

| Méthode | URL | Description |
|---|---|---|
| GET | `/coffees/paged` | Liste paginée (5 éléments par page par défaut), par exemple `?page=0&size=10&sort=price` |

Différences :
- le prix doit être compris entre 1 et 200 ;
- une erreur de validation renvoie `422` avec un objet JSON `{ "champ": "message" }` ;
- Spring Boot Actuator expose tous ses endpoints (`/actuator/health` avec le détail) ;
- les threads virtuels sont activés (`spring.threads.virtual.enabled=true`) ;
- le niveau de log de `CoffeeController` est réglé sur `error` ;
- les tests utilisent `@WebMvcTest` (contrôleur) et `@DataJpaTest` (repository).

### `coffee-hexa-sb4-ok` : architecture hexagonale

Même domaine, organisé en couches qui ne dépendent que vers l'intérieur :

```
org.formation
├── domain                 # cœur métier, sans dépendance à Spring
│   ├── model              # Coffee, Review
│   └── port
│       ├── in             # ManageCoffeeUseCase, CoffeeUpdate (ce que l'application offre)
│       └── out            # CoffeeRepositoryPort, TransactionRunner (ce dont elle a besoin)
├── application            # CoffeeService : implémente le cas d'usage via les ports de sortie
├── adapter
│   ├── in/web             # CoffeeController, DTO, CoffeeWebMapper (MapStruct)
│   └── out/persistence    # entités JPA, Spring Data, CoffeePersistenceAdapter, SpringTransactionRunner
└── config                 # BeanConfig : déclare CoffeeService comme bean
```

Points clés :
- le domaine et l'application ne portent aucune annotation Spring ; `CoffeeService` est déclaré dans `BeanConfig` ;
- les transactions passent par le port `TransactionRunner`, implémenté avec `TransactionTemplate` (lecture seule ou lecture/écriture) à la place de `@Transactional` ;
- les entités JPA (`CoffeeJpaEntity`, `ReviewJpaEntity`) restent dans l'adaptateur de persistance et sont converties en objets du domaine par `CoffeePersistenceMapper` ;
- les packages du domaine sont `@NullMarked` (JSpecify).

| Méthode | URL | Description |
|---|---|---|
| GET | `/coffees` | Liste tous les cafés |
| GET | `/coffees/{id}` | Retourne un café, ou 404 s'il n'existe pas |
| POST | `/coffees` | Crée un café (201 avec un en-tête `Location`) |
| PATCH | `/coffees/{id}` | Met à jour le nom et/ou le prix, ou 404 s'il n'existe pas |
| GET | `/coffees/with-reviews-naive` | Charge les avis en LAZY, une requête par café (problème N+1) |
| GET | `/coffees/with-reviews` | Charge cafés et avis en une seule requête (`@EntityGraph`) |

Les deux routes `with-reviews*` renvoient le même JSON : la différence se lit dans les requêtes SQL affichées en console (`spring.jpa.show-sql=true`).

Le prix doit être compris entre 0 et 200. Les erreurs sont renvoyées au format `ProblemDetail`. Au démarrage, `import.sql` insère trois cafés et trois avis.

Outils disponibles une fois l'application lancée :
- Swagger UI (springdoc) : http://localhost:8080/swagger-ui.html
- console H2 : http://localhost:8080/h2-console

## Démonstrations

- **`demoExplicite`** : `ReportConfig` déclare à la main deux `ReportGenerator` (`HtmlReport`, `PdfReport`) et le `ReportService`, qui reçoit le générateur HTML (`@Qualifier`). `Main` charge le contexte avec `AnnotationConfigApplicationContext`.
- **`demoimplicite`** : `ReportConfig` se limite à `@ComponentScan`. `ReportService` est un `@Service` singleton avec un générateur injecté par `@Autowired`. `Main` récupère le bean deux fois : les deux références désignent la même instance.
- **`demoaop`** : l'aspect `Audience` s'exécute avant toute méthode `Performance.perform()`. `Concert` affiche un texte ; `BadConcert` lève une exception, et l'application appelle ce dernier.
- **`demoOSIV`** : `GET /movies/{id}` renvoie un `Movie` avec ses `Actor` (relation `@ManyToMany`). La sérialisation JSON a lieu hors du service, ce qui illustre l'Open Session In View, activé par défaut dans Spring Boot.
- **`simpleentityJPAH20`** : `persistence.xml` configure une unité `pu` sur une base H2 en fichier (`./db/first`, schéma en `update`). `TestClientPersist` enregistre une `Person`, `TestClientFind` la relit par identifiant. Ce sont des classes `main`, à lancer depuis l'IDE.
