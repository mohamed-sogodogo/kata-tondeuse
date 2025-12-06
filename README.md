# Kata Tondeuse – Java (TDD · Clean Architecture)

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
````
---
## Exécution de l’application

L’application attend un fichier texte en entrée, décrivant :

* La taille de la pelouse
* Les positions initiales + orientations de chaque tondeuse
* La liste des commandes associées

```
Exemple de fichier input.txt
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
```
Résultat attendu
1 3 N 5 1 E
```
Le format de sortie suit strictement les consignes du kata.

---

## Structure du projet
```
src/
 ├── main/
 │    ├── java/
 │    │     └── com/tondeuse/
 │    │           ├── application/
 │    │           ├── domain/
 │    │           │      ├── model/
 │    │           │      └── service/
 │    │           └── infrastructure/
 │    │                 └── io/
 │    └── resources/
 └── test/
      └── java/
           └── com/tondeuse/
```

### Détails de l’architecture

* domain/ : Contient la logique métier (positions, orientations, tondeuse, pelouse, simulateur).
Cette couche ne dépend d’aucune technologie externe.
* infrastructure/io/ : Lecture du fichier d’entrée et formatage du résultat.
* application/ : Orchestration de l’exécution en ligne de commande (runner + classe Main).

**Cette organisation garantit une application facile à maintenir, à tester et à faire évoluer.**

---

### Auteurs

SOGODOO MOHAMED — Développeur