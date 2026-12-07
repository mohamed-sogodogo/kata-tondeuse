# Kata Tondeuse – Java (TDD · Clean Architecture)

[![CI](https://github.com/mohamed-sogodogo/kata-tondeuse/actions/workflows/ci.yml/badge.svg)](https://github.com/mohamed-sogodogo/kata-tondeuse/actions/workflows/ci.yml)

## Aperçu
Ce projet propose une implémentation du kata **« Tondeuse Automatique »** en **Java**, développée selon une approche **TDD** et une architecture claire et structurée.
L’objectif du programme est de simuler les déplacements de tondeuses sur une pelouse rectangulaire, à partir d’instructions fournies dans un fichier texte.

L’implémentation respecte :

- les règles du kata,
- les principes **Clean Code** et **SOLID**,
- une séparation nette entre domaine, infrastructure et application,
- un code lisible, testable et sans état global.

---
## Compilation

**Pré-requis :**

- Java **JDK 17**
- Maven

Compiler le projet :
```
mvn clean package
```

Exécuter les tests :
```
mvn test
```
---
## Exécution de l’application

L’application attend un fichier texte en entrée, décrivant :

* La taille de la pelouse
* Les positions initiales + orientations de chaque tondeuse
* La liste des commandes associées

Exemple, fourni dans [`input.txt`](input.txt) :
```
5 5
1 2 N
GAGAGAGAA
3 3 E
AADAADADDA
```

### Lancer l’application
```
java -jar target/kata-tondeuse-1.0-SNAPSHOT.jar input.txt
```
Résultat attendu :
```
1 3 N 5 1 E
```
Le format de sortie suit strictement les consignes du kata.

Un fichier invalide (format incorrect, commande inconnue, tondeuse placée hors de la pelouse) est refusé avec un message d’erreur.

---

## Structure du projet
```
src/
 ├── main/java/com/tondeuse/
 │    ├── Main.java
 │    ├── domain/
 │    │    ├── model/
 │    │    └── service/
 │    ├── application/
 │    │    ├── RunScenario.java
 │    │    └── port/
 │    └── infrastructure/
 │         └── io/
 └── test/java/com/tondeuse/
```

### Détails de l’architecture

Les dépendances pointent toujours vers le domaine : `infrastructure → application → domain`.

* domain/ : Contient la logique métier (positions, orientations, tondeuse, pelouse, simulateur).
Cette couche ne dépend d’aucune technologie externe.
* application/ : Le cas d’usage `RunScenario` et ses deux ports, `ScenarioSource` (d’où vient le scénario) et `ResultOutput` (où va le résultat).
* infrastructure/io/ : Les adaptateurs qui implémentent ces ports : lecture du fichier d’entrée et affichage du résultat.
* Main : Assemble les objets et gère les codes de sortie.

Cette règle est vérifiée à chaque build par un test [ArchUnit](https://www.archunit.org/) (`ArchitectureTest`).

**Cette organisation garantit une application facile à maintenir, à tester et à faire évoluer.**

---

### Auteur

[Mohamed Sogodogo](https://github.com/mohamed-sogodogo) — Développeur Java Full Stack
