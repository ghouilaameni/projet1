# Student Gotham Bat Database (SGBD)

Bienvenue dans l'équipe technique de la Batcave. Gotham City sombre dans le chaos informationnel, et le Chevalier Noir a besoin d'un outil fiable pour recenser ses alliés, ses ennemis et ses gadgets. Les solutions du commerce étant trop facilement piratables par le Joker, ce projet consiste à bâtir notre propre moteur de base de données relationnelle "from scratch" en Java.

## Équipe et Auteurs

Ce projet a été réalisé par le **Groupe 7** :

* **GHOUILA** Amani
* **BARRY** Mamadou Alpha
* **GRONDIN** Yann
* **WAKED** Kevin
* **DOUBET** Edouard

## Fonctionnement et Contraintes Techniques

* **Équipe** : Projet réalisé en groupe de 5 personnes.
* **Gestion de version** : Utilisation d'un dépôt Git pour le travail collaboratif.
* **Langage** : Développement exclusif en Java.
* **Indépendance** : Zéro dépendance externe (aucune bibliothèque comme SQLite ou MySQL n'est autorisée).
* **Interface** : Console interactive en ligne de commande.
* **Sécurité des données** : Implémentation d'une sauvegarde automatique à la fermeture et d'une reprise de session au lancement.

## Objectifs Fonctionnels

Le SGBD supporte les opérations fondamentales suivantes :

* **Définition des données (DDL)** : Création, suppression et listage des tables.
* **Manipulation des données (DML)** : Insertion de tuples, gestion des ID auto-incrémentés via le type `SERIAL`, et suppression sélective avec la clause `WHERE`.
* **Interrogation (DQL)** : Sélection de colonnes spécifiques (projection), filtrage avancé via des conditions logiques (>, <, =, AND, OR), et réalisation de jointures simples ou d'auto-jointures entre plusieurs tables.

## Grammaire SQL Supportée

Notre analyseur syntaxique supporte une sous-partie spécifique du SQL standard, insensible à la casse et ignorant les lignes débutant par `--`. L'arbre syntaxique abstrait (AST) n'est pas explicitement construit ; l'analyseur appelle directement les méthodes du modèle.

### Commandes supportées :

* **CREATE TABLE** : `CREATE TABLE ID "(" colonne ( "," colonne )* ")"` avec les types `INT`, `SERIAL` ou `VARCHAR`.
* **DROP TABLE** : `DROP TABLE ID`.
* **INSERT INTO** : `INSERT INTO ID "(" ID ( "," ID )* ")" VALUES "(" valeur ( "," valeur )* ")"`.
* **DELETE FROM** : `DELETE FROM ID [ WHERE expressionLogique ]`.
* **SELECT** : `SELECT ( "*" | ID ( "," ID )* ) FROM source ( "," source )* [ WHERE expressionLogique ]`.
* **TABLES** : `TABLES` pour lister les tables.
* **EXIT / QUIT** : `EXIT` ou `QUIT` pour fermer la base.

## Exemples de scripts valides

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

De nombreux fichiers SQL avec le rendu attendu sont disponibles dans `fichiersSQL`.

## Architecture et Méthodologie

Le développement a suivi une progression logique en 4 étapes :

1. **Modélisation & Conception** : Représentation théorique des bases, tables, lignes et types de données.
2. **Coeur du Moteur** : Implémentation des classes de stockage et des opérations d'algèbre relationnelle (Sélection, Projection, Produit cartésien).
3. **Parseur** : Interpréteur basé sur la grammaire stricte déclenchant les méthodes du moteur de base de données.
4. **Persistance** : Système de sérialisation simple pour sauvegarder et charger les tables.

## Organisation des dossiers du projet

`src` contient les codes sources, ils sont regroupés en packages (condition, requete, modele, interpreter). Le dossier `sgbd` sépare uniquement la conception du SGBD et l'interpréteur.

`uml` contient les fichiers UML de notre projet ainsi que le .jar de plantUML afin de réaliser création des .svg en local.

`fichiersSQL` contient les fichiers SQL d'exemples.

`srctest` contient les fichiers des tests unitaires avec la même architecture que `src`.

## Utilisation du Makefile

Par défaut, la plupart des commandes lance les commandes importantes pour quelle fonctionne. Par exemple `make interpreteur` fait un `clean` et `compile`.

```bash
# Crée la documentation, les fichiers compilés pour l'interpréteur, et les images .svg de l'UML
make

# Documentation dans `doc`
make doc

# Compilation pure des fichiers
make compile

# Création de l'interpréteur
make interpreteur

# Tests unitaires
make test

# Affiche les .class créés
make print

# Supprime les fichires compilés et les .svg
make clean
```

## Utilisation en cas réel

```bash
make test # optionnel

make interpreteur # ou juste `make` directement

java -cp classes pi_doo.interpreteur.Interpreter NomBase [< NomFichierEnEntree]
```

Si vous ne donnez pas de NomFIcherEnEntree alors vous pouvez directement écrire vos commandes SQL. La fermeture correcte de la base et fin du programme Interpreteur ne se fait que lorsque on fait un `exit;`.

## Attention

L'interpréteur crée des fichiers .ser avec le nom de la base en paramètre. Il faut les supprimés si vous voulez gardé le même nom de base et utiliser des tables avec les mêmes noms. Sinon il risque d'y avoir des lignes doublés ou qui ne devraient pas être présentes.