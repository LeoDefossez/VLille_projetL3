# L3 COO Projet

# Equipe
- Léo DEFOSSEZ
- Théo JULIAN

# Sujet 

[Le sujet 2024](https://www.fil.univ-lille.fr/%7Equinton/coo/projet/vlille.pdf)


# Journal de bord

## Semaine du 16 au 22 septembre 
#### Debut du projet:
- Lecture et compréhension du projet
- Debut d'un diagramme UML
- Mise en place du Git

## Semaine du 23 au 29 septembre
- Avancement sur l'UML
- Mise en place d'un pattern decorateur pour les vélos
- Mise en place d'un pattern visitor entre les travaileurs et les vélos

#### Decision sur une première découpe du projet:
- première étape : Vélos/Vehicules, états des Véhicules et réparateurs


## Semaine du 30 septembre au 6 octobre
##### Problème sur la mise en place de certains points critique
1. Les états des véhicules: les vehicules peuvent avoir plusieurs "casse" simultanéments, empêchant le pattern state
2. Les emplacement de stoquage de vehicules: comme certains vélos peuvent être élécrtiques, on doit pouvoir les recharger.
Princice qui s'appliquerai d'une manière similaire aux travailleurs


## Semaine du 7 au 13 octobre
#### Résolution de problème de la semaine précédente
- Appliquer un pattern composite sur les états des véhicules
- Les travailleurs et les emplacement de véhicules implémentes la même interface

#### Commencement d'écriture des classes
- début de documentation pour les classes de véhicules et de vélos

## Semaine du 14 au 20 octobre
#### Nouveau problème d'uml
- Le passage entre travailleurs et emplacement de véhicules devrait se faire avec un pattern adaptater
- Le pattern composite sur les états de véhicules n'est pas assez clair

#### Avancé sur l'écriture des classes
- Ecriture d'une version simplifier des états du vélo, avec un simple pattern state
- Conservation temporaire de l'interface entre les travailleurs et les emplacements de véhicules

#### Objectif de la semaine et de la suivante
1. Faire une documentation et un squelette simplifié des véhicules, travailleurs et états de véhicules
2. Commencer des classes de tests
3. Si possible faire une implémentation de ces classes simplifiés
4. Appliquer le pattern adapter entre les travailleurs et les emplacements
5. Réfléchir plus profondément au états du véhicules ou réfléchir à la modélisation des stations et du centre de controle

#### Uml Actuel
- [UML du code actuel](https://gitlab-etu.fil.univ-lille.fr/leo.defossez.etu/coo-projet/-/raw/leo/diapo/Projet_S5_COO_1e.png?ref_type=heads)
- [pattern composite pour les états](https://gitlab-etu.fil.univ-lille.fr/leo.defossez.etu/coo-projet/-/raw/leo/diapo/Idee_State_Composite_1e.png?ref_type=heads)