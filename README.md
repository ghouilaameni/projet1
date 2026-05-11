# 🦇 Student Gotham Bat Database (SGBD)

Bienvenue dans l'équipe technique de la Batcave. Gotham City sombre dans le chaos informationnel, et le Chevalier Noir a besoin d'un outil fiable pour recenser ses alliés, ses ennemis et ses gadgets. Les solutions du commerce étant trop facilement piratables par le Joker, ce projet consiste à bâtir notre propre moteur de base de données relationnelle "from scratch" en Java.

## 👥 Équipe et Auteurs

Ce projet a été réalisé par le **Groupe 7** :

* **GHOUILA** Amani
* **BARRY** Mamadou Alpha
* **GRONDIN** Yann
* **WAKED** Kevin
* **DOUBET** Edouard

## ⚙️ Fonctionnement et Contraintes Techniques

* **Équipe** : Projet réalisé en groupe de 5 personnes.
* **Gestion de version** : Utilisation d'un dépôt Git pour le travail collaboratif.
* **Langage** : Développement exclusif en Java.
* **Indépendance** : Zéro dépendance externe (aucune bibliothèque comme SQLite ou MySQL n'est autorisée).
* **Interface** : Console interactive en ligne de commande.
* **Sécurité des données** : Implémentation d'une sauvegarde automatique à la fermeture et d'une reprise de session au lancement.

## 🎯 Objectifs Fonctionnels

Le SGBD supporte les opérations fondamentales suivantes :

* **Définition des données (DDL)** : Création, suppression et listage des tables.
* **Manipulation des données (DML)** : Insertion de tuples, gestion des ID auto-incrémentés via le type `SERIAL`, et suppression sélective avec la clause `WHERE`.
* **Interrogation (DQL)** : Sélection de colonnes spécifiques (projection), filtrage avancé via des conditions logiques (>, <, =, AND, OR), et réalisation de jointures simples ou d'auto-jointures entre plusieurs tables.

## 📜 Grammaire SQL Supportée

Notre analyseur syntaxique supporte une sous-partie spécifique du SQL standard, insensible à la casse et ignorant les commentaires débutant par `--`. L'arbre syntaxique abstrait (AST) n'est pas explicitement construit ; l'analyseur appelle directement les méthodes du modèle.

Toute commande doit se terminer par un point-virgule (`;`).

```sql
commande ::= ( commandeCreate | commandeInsert | commandeSelect | commandeDrop | commandeDelete | commandeTables | commandeExit ) ";"

```

### Commandes supportées :

* **CREATE TABLE** : `CREATE TABLE ID "(" colonne ( "," colonne )* ")"` avec les types `INT`, `SERIAL` ou `VARCHAR`.
* **DROP TABLE** : `DROP TABLE ID`.
* **INSERT INTO** : `INSERT INTO ID "(" ID ( "," ID )* ")" VALUES "(" valeur ( "," valeur )* ")"`.
* **DELETE FROM** : `DELETE FROM ID [ WHERE expressionLogique ]`.
* **SELECT** : `SELECT ( "*" | ID ( "," ID )* ) FROM source ( "," source )* [ WHERE expressionLogique ]`.
* **TABLES** : `TABLES` pour lister les tables.
* **EXIT / QUIT** : `EXIT` ou `QUIT` pour fermer la base.

## 🧪 Exemples d'Utilisation

Les scripts de tests démontrent les capacités du moteur.

**Création et Insertion (avec auto-incrémentation SERIAL) :**

```sql
CREATE TABLE heroes (id SERIAL, nom VARCHAR, alias VARCHAR, base_id INT);
INSERT INTO heroes (nom, alias, base_id) VALUES ("Nicola Malandain", "Batman", 1);

```



**Jointures (Croisement de données) :**

```sql
SELECT heroes.nom, heroes.alias, bases.ville, bases.nom, gadgets.nom FROM heroes, bases, gadgets WHERE heroes.base_id = bases.id AND gadgets.hero_id = heroes.id;

```



## 🏗️ Architecture et Méthodologie

Le développement a suivi une progression logique en 4 étapes :

1. **Modélisation & Conception** : Représentation théorique des bases, tables, lignes et types de données.
2. **Cœur du Moteur** : Implémentation des classes de stockage et des opérations d'algèbre relationnelle (Sélection, Projection, Produit cartésien).
3. **Parseur** : Interpréteur basé sur la grammaire stricte déclenchant les méthodes du moteur de base de données.
4. **Persistance** : Système de sérialisation simple pour sauvegarder et charger les tables.