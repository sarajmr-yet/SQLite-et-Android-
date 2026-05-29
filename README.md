# LAB 15 : SQLite et Android - Gestion simple des étudiants

## Objectif

L'objectif de ce laboratoire est de développer une application Android permettant la gestion des étudiants à l'aide d'une base de données SQLite locale. L'application permet d'ajouter, rechercher et supprimer des étudiants à travers une interface graphique simple.

## Structure du projet

```text
projet.fst.ma.app
│
├── classes
│   └── Etudiant.java
│
├── util
│   └── MySQLiteHelper.java
│
├── service
│   └── EtudiantService.java
│
└── MainActivity.java
```

## Fonctionnalités réalisées

- Création du modèle métier Etudiant
- Création de la base SQLite locale "ecole"
- Création de la table "etudiant"
- Implémentation des opérations CRUD :
  - Ajouter un étudiant
  - Rechercher un étudiant par ID
  - Afficher tous les étudiants
  - Supprimer un étudiant
- Tests via Logcat
- Développement d'une interface graphique Android

## Technologies utilisées

- Java
- Android Studio
- SQLite
- Android SDK
- Logcat

## Exécution du projet

1. Ouvrir le projet dans Android Studio.
2. Attendre la synchronisation Gradle.
3. Démarrer un émulateur Android ou connecter un appareil physique.
4. Cliquer sur le bouton Run ▶.
5. Tester les fonctionnalités Ajouter, Chercher et Supprimer.

## Démonstration

### Interface graphique

L'interface permet :

- La saisie du nom
- La saisie du prénom
- L'ajout d'un étudiant
- La recherche par identifiant
- La suppression d'un étudiant

![Interface](interface.png)

### Résultat Logcat - ETUDIANT

Cette capture montre les étudiants enregistrés dans la base de données après les opérations d'insertion.

![Logcat ETUDIANT](logcat_etudiant.png)

### Résultat Logcat - DELETE

Cette capture montre le résultat obtenu après la suppression de l'étudiant dont l'identifiant est 3.

![Logcat DELETE](logcat_delete.png)

## Résultats obtenus

### Avant suppression

```text
1 - ALAMI ALI
2 - RAMI AMAL
3 - SAFI MHMED
4 - SELAOUI REDA
5 - ALAMI WAFA
```

### Après suppression

```text
1 - ALAMI ALI
2 - RAMI AMAL
4 - SELAOUI REDA
5 - ALAMI WAFA
```

L'étudiant d'identifiant 3 a été supprimé avec succès.

## Conclusion

Ce laboratoire a permis de mettre en pratique l'utilisation de SQLite dans une application Android. Une architecture simple basée sur les couches métier, service et accès aux données a été mise en œuvre. Les opérations CRUD ont été testées avec succès via Logcat puis intégrées dans une interface graphique permettant la gestion des étudiants.
