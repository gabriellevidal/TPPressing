# TPPressing : gestion d'un pressing

Projet Java réalisé en binôme par Gabrielle Vidal et Apolline Gerber (groupe EA, EPF).

## Contexte

Ce programme a été développé dans le cadre du cours de conception par objets. Il simule
la gestion quotidienne d'un pressing, depuis le dépôt des vêtements d'un client jusqu'à
leur récupération, en conservant les données d'une exécution à l'autre dans des fichiers
texte.

## Objectifs

L'objectif pédagogique est de mettre en pratique les notions d'héritage, de polymorphisme
et de surcharge sur un cas concret. La hiérarchie des prestations sert de support à la
redéfinition des méthodes de tarification, tandis que la classe `Etablissement` illustre
la gestion de tableaux triés et la persistance des données dans des fichiers.

## Fonctionnalités réalisées

- Enregistrement des clients à partir de leur nom, de leur téléphone et, si le client le
  souhaite, de son adresse électronique, le tableau des clients restant trié par nom puis
  par numéro de téléphone.
- Dépôt d'un ou plusieurs vêtements pour un client, avec le choix entre une prestation
  express, standard ou intensive et le choix de la catégorie du vêtement (A pour le linge
  léger, B pour le poids moyen et C pour les vêtements lourds ou structurés).
- Calcul automatique du prix à partir d'une grille de tarifs à quatre phases (lavage,
  séchage, détachage et repassage), chaque type de prestation redéfinissant les étapes qui
  le concernent, donc le repassage facturé en express et la majoration appliquée en
  intensive selon le type de tache.
- Récupération des vêtements d'un client, qui marque les dépôts correspondants comme
  retirés en mémorisant la date de retrait.
- Consultation des dépôts d'une journée donnée, ou des dépôts d'un client entre deux dates.
- Affichage complet de l'établissement, c'est-à-dire la liste des clients, la liste des
  dépôts et la grille des tarifs.
- Sauvegarde des clients et des dépôts dans `FichierClients.txt` et `FichierDepots.txt` à
  la fermeture du programme, puis relecture automatique de ces fichiers au démarrage.
- Saisie contrôlée au clavier, car chaque entrée (entier, catégorie, réponse oui/non, date)
  est redemandée tant qu'elle n'est pas valide.

## Technologies utilisées

- Java SE, sans bibliothèque externe.
- API standard `java.time` pour les dates de dépôt et de retrait, `java.io` pour les
  fichiers et `java.util.Scanner` pour la saisie au clavier.
- NetBeans avec Apache Ant pour la compilation, la configuration du projet étant décrite
  dans `build.xml` et dans le dossier `nbproject`.
- Git et GitHub pour le suivi des versions.

## Organisation du projet

```
TPPressing/
├── build.xml
├── manifest.mf
├── nbproject/
└── src/tppressing/
    ├── TPPressing.java          programme principal, menu et méthodes de saisie
    ├── Etablissement.java       clients, dépôts, tarifs et fichiers
    ├── Client.java
    ├── Depot.java
    ├── Prestation.java          classe mère des prestations
    ├── PrestationStandard.java
    ├── PrestationExpress.java
    └── PrestationIntensive.java
```

## Exécution

Le projet s'ouvre directement dans NetBeans et se lance avec la classe `TPPressing`.
En ligne de commande, depuis la racine du projet :

```
ant clean jar
java -jar dist/TPPressing.jar
```
