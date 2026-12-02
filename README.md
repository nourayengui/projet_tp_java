# Gestion et optimisation de la maintenance d'équipements

Application web Spring Boot (Java 21) + MySQL + HTML/CSS/JavaScript.

## Architecture

```
com.maintenance
├── DemoApplication.java     point d'entrée Spring Boot
├── config/                  sécurité (login, rôles) + comptes de démonstration
├── controller/              API REST (@RestController) appelée par le JavaScript
├── service/                 règles de gestion (@Service)
├── dao/                     accès à la base (Spring Data JPA, JpaRepository)
├── model/                   entités JPA (tables MySQL) et énumérations
└── exception/               BusinessRuleException (règle violée)
src/main/resources/static/   pages HTML, CSS et JavaScript
sql/schema.sql               création de la base MySQL
```

Chemin d'une requête : `page HTML/JS → fetch("/api/...") → Controller → Service → DAO → MySQL`.

## Lancer l'application

### 1. Créer la base MySQL (une seule fois)

```bash
mysql -u root -p < sql/schema.sql
```

### 2. Mettre votre mot de passe MySQL

Créez le fichier `src/main/resources/application-local.properties` (il est ignoré par Git, votre mot de passe n'est jamais poussé sur GitHub) :

```properties
spring.datasource.username=root
spring.datasource.password=VOTRE_MOT_DE_PASSE
```

### 3. Démarrer

```bash
./mvnw spring-boot:run          # Linux / Mac / Codespaces
mvnw.cmd spring-boot:run        # Windows
```

Puis ouvrez http://localhost:8080 (dans Codespaces : onglet **Ports**, port 8080).

### 4. Se connecter

Au premier démarrage, les comptes du scénario 1 sont créés automatiquement (mot de passe **1234**, haché en BCrypt dans la base) :

| Rôle | Emails |
|---|---|
| Responsable | `mehdi@maintenance.tn` |
| Techniciens | `samir@maintenance.tn` (réseau, matériel), `hela@maintenance.tn` (matériel, logiciel), `walid@maintenance.tn` (logiciel) |
| Demandeurs | `rania@maintenance.tn`, `anis@maintenance.tn`, `sarra@maintenance.tn` |

## Répartition

| Partie | Classes |
|---|---|
| Demandes (Noura) | `Demande`, `DemandeDAO`, `DemandeService`, `DemandeController`, `DemandeRequest`, `demandes.html/js/css` |
| Utilisateurs + login (Sirine Jaraya) | `Utilisateur`, `UtilisateurDAO`, `UtilisateurService`, `UtilisateurController`, `AuthService`, `LoginController`, `SecurityConfig` |
| Équipements (Koussay) | `Equipement`, `EquipementDAO`, `EquipementService`, `EquipementController`, `equipements.html/js/css` |
| Interventions + planification (Nourhene) | `Intervention`, `InterventionDAO`, `PlanificationService`, `InterventionController`, `planification.html`, `liste.html`, `affectation.html`, `intervention.js/css` |
| Compte rendu (Abderrahmen) | `CompteRendu`, `CompteRenduDAO`, `CompteRenduController` — à compléter |
| Compétences, indisponibilités, statistiques | `CompetenceController`, `IndisponibiliteController`, `StatistiqueController/Service` — à compléter (voir les `TODO`) |

Pour ajouter une fonctionnalité, suivre le modèle de `DemandeController` → `DemandeService` → `DemandeDAO`.
