# Système de Gestion Hôtelière — Spring MVC / Hibernate / MySQL

**Projet Java EE · ENSAM · Novembre – Décembre 2025**

---

## Contexte

Ce projet est une application web de gestion hôtelière complète, développée en Java EE avec une architecture Spring MVC strictement en couches. Elle couvre l'ensemble du cycle opérationnel d'un hôtel : gestion des chambres, des clients, des réservations, de la facturation et des services supplémentaires — le tout piloté depuis un tableau de bord analytique en temps réel.

---

## Fonctionnalités

**Gestion des chambres** — CRUD complet, types (Simple, Double, Suite, Familiale), prix par nuit, disponibilité en temps réel.

**Gestion des clients** — Création et suivi des profils clients, historique des réservations par client.

**Réservations** — Création avec vérification automatique des conflits de dates, gestion des statuts (CONFIRMÉE, ANNULÉE, TERMINÉE), libération automatique de la chambre à la clôture.

**Facturation automatique** — Génération d'une facture à chaque nouvelle réservation, calcul du montant chambre (nuits × prix), ajout des services supplémentaires, suivi du statut de paiement (PAYÉE, IMPAYÉE, PARTIELLE).

**Services supplémentaires** — Rattachement de prestations additionnelles à une facture avec recalcul automatique du total.

**Dashboard analytique** — Vue synthétique en temps réel : taux d'occupation, revenus totaux, montant impayé, réservations actives, taux de paiement, revenu moyen par chambre.

---

## Architecture

L'application suit une architecture MVC en 4 couches strictement séparées :

```
Web (Controllers)
    └── Service (Logique métier & transactions)
            └── DAO (Accès données — interfaces + implémentations)
                    └── Entities (JPA / Hibernate)
```

| Couche | Rôle |
|---|---|
| `web/` | Controllers Spring MVC — routing, binding, modèles de vue |
| `service/` | Logique métier, règles de gestion, `@Transactional` |
| `dao/` | Interfaces génériques + implémentations Hibernate (`EntityManager`) |
| `entities/` | Entités JPA mappées (`@Entity`, relations `@OneToMany`, `@ManyToOne`, `@OneToOne`) |
| `model/` | DTOs et objets de formulaire (`DashboardStats`, `ReservationForm`, `SearchCriteria`) |

---

## Modèle de données

```
Client ──< Reservation >── Chambre
               │
               └──── Facture ──< ServiceSupplementaire
```

Les relations clés :
- Un client peut avoir plusieurs réservations (`@OneToMany`)
- Une réservation est liée à une chambre (`@ManyToOne`)
- Une facture est générée automatiquement par réservation (`@OneToOne`)
- Une facture agrège les services supplémentaires (`@OneToMany`)

---

## Stack technique

`Java 17` `Spring MVC 5.3` `Spring ORM` `Hibernate 5.6` `JPA 2.2` `MySQL 8` `Maven` `JSP / JSTL` `Tomcat`

---

## Lancer le projet

**Prérequis** : Java 17, Maven, MySQL 8, Tomcat 9+

```bash
# 1. Créer la base de données
mysql -u root -p -e "CREATE DATABASE ensam;"

# 2. Configurer la connexion
# Éditer : src/main/resources/META-INF/persistence.xml
# Renseigner : url, user, password

# 3. Build
mvn clean package

# 4. Déployer
# Copier target/SpringMVCApp.war dans le dossier webapps/ de Tomcat
# Démarrer Tomcat et accéder à http://localhost:8080/SpringMVCApp
```

Hibernate crée les tables automatiquement (`hbm2ddl.auto=update`).

---

## Structure du projet

```
src/main/java/diallo/souleymane/ensam/
├── entities/          Chambre, Client, Reservation, Facture, ServiceSupplementaire
├── dao/               Interfaces DAO + implémentations Hibernate
├── service/           ChambreService, ClientService, ReservationService, FactureService...
├── web/               Controllers MVC (Dashboard, Chambre, Client, Reservation, Facture...)
└── model/             DTOs : DashboardStats, ReservationForm, SearchCriteria, FactureDTO

src/main/webapp/
├── WEB-INF/
│   ├── views/         JSP par module (chambre/, client/, reservation/, facture/...)
│   ├── applicationContext.xml
│   └── dispatcher-servlet.xml
└── index.jsp
```
