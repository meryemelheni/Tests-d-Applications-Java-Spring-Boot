# TP : Tests d'Applications Java Spring Boot

Ce dépôt contient les solutions pour une série d'exercices pratiques sur les tests avec Spring Boot, couvrant du test unitaire au test de performance et de sécurité.

## 📋 Sommaire des Exercices

1.  **Tests Unitaires + TDD** : Mise en œuvre de `ReservationService` via JUnit 5 et AssertJ.
2.  **Isolation avec Mockito** : Test de `FacturationService` en isolant les dépendances (`Repository`, `Notification`).
3.  **Tests de Repository** : Validation de la couche de persistance avec `@DataJpaTest` et H2.
4.  **Tests de Contrôleur REST** : Utilisation de `@WebMvcTest` et `MockMvc` pour tester les API sans serveur réel.
5.  **Tests E2E + Testcontainers** : Tests de bout en bout utilisant un vrai conteneur PostgreSQL via Docker.
6.  **Tests de Performance** : Simulation de charge avec Gatling et définition de SLOs.
7.  **Sécurité (SAST/DAST)** : Analyse de vulnérabilités avec OWASP Dependency-Check, SpotBugs et ZAP.

## 🚀 Installation et Exécution

### Prérequis
- Java 17+
- Maven 3.8+
- Docker (pour Testcontainers et ZAP)

### Lancer les tests standards
```bash
mvn test
```

### Lancer les tests de performance (Gatling)
Démarrez l'application :
```bash
mvn spring-boot:run
```
Puis lancez la simulation :
```bash
mvn gatling:test
```

### Lancer les scans de sécurité
- **Analyse des dépendances** : `mvn dependency-check:check`
- **Analyse statique du code** : `mvn spotbugs:check`

## 🛠️ Technologies utilisées
- **Framework** : Spring Boot 3.2.5
- **Tests** : JUnit 5, AssertJ, Mockito, MockMvc
- **Base de données** : H2 (Tests locaux), PostgreSQL (E2E)
- **Outils** : Testcontainers, Gatling, OWASP Dependency-Check, SpotBugs

---
*Formateur : Wahid Hamdi*
