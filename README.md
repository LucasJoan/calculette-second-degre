
# Calculette du second degré

## 1. Présentation

Application Java permettant de résoudre des équations
du second degré de la forme :

ax² + bx + c = 0

Les coefficients a, b et c sont des entiers.

## 2. Technologies utilisées

- Java 21
- Java Swing
- Maven
- JUnit 5
- Git et GitHub
- GitHub Actions
- Visual Studio Code

## 3. Répartition des rôles

- Élève 1 : interface graphique avec Swing.
- Élève 2 : logique métier et tests unitaires.

## 4. Organisation Git

- main : branche principale.
- feature/interface-eleve1 : interface graphique.
- feature/calcul-eleve2 : logique métier.

## 5. Fonctionnalités

- Calcul du discriminant.
- Calcul de deux solutions réelles.
- Calcul d'une solution réelle double.
- Gestion de l'absence de solutions réelles.
- Gestion des erreurs de saisie.

## 6. Revue de code

Chaque Pull Request doit être examinée par le binôme.

Les critères de revue sont :

- Lisibilité et nommage.
- Absence de duplication inutile.
- Séparation des responsabilités.
- Gestion des exceptions.
- Exactitude des calculs.
- Présence et réussite des tests.

Une Pull Request doit être approuvée avant sa fusion
dans main.
