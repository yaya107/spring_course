# Spring Boot Course

Travaux pratiques du cours Java / Spring Boot (EPITA). Le dépôt contient neuf projets Maven indépendants.

## Projets

| Dossier | Description |
|---|---|
| `ProxiBanque/` | Projet ProxiBanqueSI : modèle UML, entités JPA, services métier (virement, gestion de patrimoine, audit, crédit), API REST, 20 tests JUnit, rapport d'architecture. |
| `coffeMachine/` | API REST de gestion de cafés : controller, service, repository JPA (H2), DTO, mapper et gestion des exceptions. |
| `coffeeMachine7/` | API REST de gestion de cafés en architecture en couches : controller, service, repository JPA (H2), DTO, mapper MapStruct, tests. |
| `coffee-hexa-sb4-ok/` | API cafés réécrite en **architecture hexagonale** (ports & adapters) : domaine, ports, adaptateurs web et persistance. |
| `demoExplicite/` | Injection de dépendances avec une configuration **explicite** (`ReportConfig`). |
| `demoimplicite/` | Même démonstration avec une configuration **implicite** (détection automatique des composants). |
| `demoaop/` | Programmation orientée aspect : l'aspect `Audience` s'exécute autour de `Performance.perform()`. |
| `demoOSIV/` | Démonstration d'Open Session In View (chargement paresseux avec `Movie` et `Actor`). |
| `simpleentityJPAH20/` | JPA / Hibernate de base : persister et retrouver une entité `Person` (H2). |

## Prérequis

| Projet | Java | Framework |
|---|---|---|
| `ProxiBanque` | 21 | Spring Boot 4.1.1 |
| `coffeMachine` | 25 | Spring Boot 4.1.1 |
| `coffeeMachine7` | 25 | Spring Boot 4.1.1 |
| `coffee-hexa-sb4-ok` | 21 | Spring Boot 4.0.6 |
| `demoExplicite`, `demoimplicite` | 25 | Spring Boot 4.1.1 |
| `demoaop` | 25 | Spring Boot 4.2.0 |
| `demoOSIV` | 21 | Spring Boot 3.4.5 |
| `simpleentityJPAH20` | 17 | Hibernate (sans Spring) |

Maven est requis. Les projets Spring Boot (sauf ProxiBanque) fournissent aussi le wrapper `./mvnw`.

## Lancer un projet

```bash
cd ProxiBanque   # ou coffeeMachine7 / coffee-hexa-sb4-ok / demoOSIV
mvn spring-boot:run
```

Lancer les tests :

```bash
mvn test
```

`simpleentityJPAH20` n'est pas une application Spring Boot : ses classes `TestClientPersist` et `TestClientFind` se lancent depuis l'IDE.
