# TP14 : CRUD avec DAO Générique en Java

## Introduction

Ce TP a pour objectif de mettre en pratique les concepts de la programmation orientée objet en Java à travers la conception d'une application organisée en plusieurs couches.

Le projet consiste à développer une application de gestion des salles et des machines en utilisant une architecture composée de trois couches principales :

- **La couche Entities** : représente les objets métier de l'application, notamment les salles et les machines.
- **La couche DAO (Data Access Object)** : permet de réaliser les opérations de gestion des données (CRUD).
- **La couche Service** : contient les services qui utilisent les DAO et proposent les opérations métier à l'application principale.

L'objectif principal est de factoriser les opérations communes grâce aux interfaces génériques, afin d'éviter la répétition du code et de rendre l'application plus organisée et réutilisable.

## Programme principal : Main.java

Il permet de tester le fonctionnement de l'ensemble de l'architecture.

Le programme utilise deux services :

- `SalleService` pour gérer les salles.
- `MachineService` pour gérer les machines.



### Données du test utilisées

**Salles créées :**

| Identifiant | Code | Libellé |
|---|---|---|
| 1 | S204 | Laboratoire Atlas |
| 2 | S305 | Salle Réseaux Noria |

**Machines créées :**

| Identifiant | Référence | Salle |
|---|---|---|
| 101 | PC-ATLAS-07 | S204 |
| 102 | PC-NORIA-12 | S204 |
| 103 | SERV-SIROCCO-03 | S305 |

### Déroulement des tests

**1. Création des salles**

Deux objets `Salle` sont créés puis ajoutés à travers `SalleService`.

**2. Création des machines**

Trois objets `Machine` sont créés et associés aux salles correspondantes. Ils sont ensuite ajoutés à travers `MachineService`.

Les machines sont également ajoutées aux listes de machines de leurs salles respectives.

**3. Recherche des machines d'une salle**

Le programme utilise :

`machineService.getMachinesBySalle(1)`

Cette instruction recherche toutes les machines appartenant à la salle dont l'identifiant est 1, correspondant au code S204.

Les deux machines PC-ATLAS-07 et PC-NORIA-12 sont affichées.

**4. Modification d'une machine**

La référence de la machine ayant l'identifiant 101 est modifiée :

`m1.setRef("PC-ATLAS-07-PRO");`

Ensuite, la méthode `machineService.modifier(m1)` transmet la modification au DAO.

La machine est récupérée à nouveau avec `getById(101)` pour vérifier que la nouvelle référence est bien enregistrée.

**5. Suppression d'une machine**

La machine ayant l'identifiant 103 est supprimée avec :

`machineService.supprimer(m3);`

Enfin, le programme récupère et affiche toutes les machines restantes.

La liste finale contient deux machines : PC-ATLAS-07-PRO et PC-NORIA-12.


## Résultat de l'exécution :

Cette capture montre le résultat de la compilation et de l'exécution du programme principal dans le terminal PowerShell. Elle permet de vérifier les opérations de recherche, de modification et de suppression.

<img width="667" height="269" alt="image" src="https://github.com/user-attachments/assets/d336b4b4-d97e-47a2-89c6-c754ea6aef0a" />

Les résultats obtenus confirment le bon fonctionnement des différentes fonctionnalités :

- Affichage des deux machines appartenant à la salle S204.
- Modification de la référence de la machine 101.
- Suppression de la machine 103.
- Affichage des deux machines restantes après suppression.



