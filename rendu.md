# Rendu Projet Coo

## Equipe
- Léo DEFOSSEZ
- Théo JULIAN 

## UML du projet
[UML](https://gitlab-etu.fil.univ-lille.fr/leo.defossez.etu/coo-projet/-/blob/main/diapo/Projet_S5_COO_final.pdf?ref_type=heads)  
[UML simplifié](https://gitlab-etu.fil.univ-lille.fr/leo.defossez.etu/coo-projet/-/blob/main/diapo/Projet_S5_COO_simplifié.pdf?ref_type=heads) 

## Commandes
En se plaçant dans le dossier coo-projet:  
- Pour lancer toutes les commandes:  
make all  
- Pour créer la documentation:  
make doc  
- Pour créer le Jar:  
make Vlille.jar  
- Pour créer les classes:  
make cls  
- Pour créer et excecuter les testes:  
make tests  
- Pour lancer le Jar:  
make run  
- Pour nettoyer les fichier que produit le make file:  
make clean  



## Design patterns

### Decorator
Ce pattern à été utilisé sur sur les vélos, il est représenté par la classe BikeEquipment.  
Celui-ci permettant d'équiper de manière dynamique des équipements à un vélo.  
Il donne la possibilité d'ajouter simplement de nouveau equipements sans modification de code existant.

### visitor
Ce pattern à été appliqué entre les acteurs et les vehicules.  
Les acteurs représentent les objects qui peuvent agir sur un vehicule, c'est à dire modifier leurs caractéristiques, comme la durabilitée (ou la batterie).  
Or par exemeple, si l'on veut recharger un vehicule électrique , on as besoin de savoir si le véhicules est éléctrique ou non.  
Pour pouvoir agir en fonction du type de vehicule, le pattern visiteur permet alors de ne pas réalisé de cast et d'éviter de long enchainement de if.  
De plus celui-ci permet l'ajout simple de nouveau type de véhicules, en ajoutant simplement une methode aux vistieur, sans modifications des methodes déjà existantes.  

### state
Ce pattern à été appliqué sur les vehicules.  
Il permet au vehicules de connaitre son état actuel, et de définir sa capacité à être utilisé.  

Comme on se rend compte que les vehicules peuvent être cassés, ou décharger dans le cas d'un vehicule électrique. Et que cet état à un impact sur les actions que l'on peut faire sur un vehicule, on as appliqué le pattern state pour définir simplement ces comportements.  

### composite
Ce pattern à été appliqué sur les états des vehicules.  

Car on se rend compte que simplement un pattern state n'est pas suffisant:  
- Il est possible qu'un véhicule soit à la fois cassé et décharger, il faut donc prendre en compte le fait qu'un vehicule peut avoir plusieurs état simultanés   
- Il faut faire des cast (instanceof), dans le cas où on applique un état spécifique aux vehicules éléctriques  

On as donc la solution d'appliquer un pattern composite sur les états des vehicules.  
Cela permet de regler ces problèmes:  

Dans le cas des états simultanés:  
Les états des vehicules sont des conteneurs d'états.  
Cela permet alors d'avoir un conteneur d'états qui stock l'ensemble des états actuels d'un vehicule.  

Dans le cas de vehicules avec des spécifications plus fortes (ici éléctriques):  
Les états définissent comment "s'abîmes" les vehicules, c'est à dire qu'un vehicule "basique", réduit simplement sa durabilitée, et un vehicule éléctrique réduit en plus sa batterie.  
Pour cela, on défini plusieurs conteneurs différents,  
dans notre cas on as des conteneur "basic" communs à tout les vehicules, et pour les vehicules éléctriques, on ajoute alors un conteneur "electrical".  
Un vehicule éléctrique possède alors ces deux conteneurs, l'un gérant les problèmes communs à tout véhicules et l'autre communs aux vehicules éléctriques.  

Comme expliqué ci dessus, ce pattern permet alors aux véhicules d'avoir plusieurs états simultanés, et permet à la fois d'appliquer ces même états à des véhicules ayant des spécifications plus fortes.  

De plus il permet alors d'ajouter simplement de nouveau états, comme énnoncé dans le sujet, on pourrai rajouter un état définissant un problème de peinture sur les véhicules en l'ajoutant aux états "basiques" des véhicules.  

Il permet aussi d'ajouter facilement des véhicules avec de nouvelles spécifications, en ajoutant alors un nouveau conteneur, et sans modifier les états déjà existants.

### strategy
Ce pattern as été appliquer sur les methodes de redistribution.  

Les methodes de redistribution pouvant changées indépendemment du centre de controle, et celle-ci représentant uniquement différentes manières de réalisé un algorithme.  
On se rend compte que cette définition colle parfaitement au pattern de strategy.  
 
L'application de celui ci permet au centre de controle de choisir sa methode de redistribution, et nous pouvons choisir de modifier sa methode de redistribution sans créer un nouveau centre de controle.  

De plus dans le sujet il nous est proposé de faire une methode de redistribution round robin, ici on as opter pour une methode random, ce pattern permet alors d'ajouter simplement cette methode de redistribution sans modification de code.  
(par manque de temps on as implémenter que la methode de random)  


### observer
Ce pattern à été appliquer sur deux classes différentes.  

#### observer sur les stations
Cet observer permet aux station de notifier les classes nécessitant l'information, sur le fait qu'un véhicule ait été louer, ou déposer dans une station.  

Dans notre cas le centre de controle est observeur de ses stations, cela lui permet de savoir quels véhicules sont actuellement louer, et il peut alors en déduire si des vols on était fait. Il utilise aussi ces informations dans le but de compter la durée des emprunts de ces véhicules.  
On l'utilisera aussi pour la classe simulateur pour display des informations pertienente (simulateur développer dans la partie "notes particulières").  



#### observer sur les states
Cet observer permet aux états des véhicules de notifier tout les objets nécessitant l'information sur les changement d'états d'un véhicule.  

Dans notre cas le centre de controle est observeur des états des véhicules, cela lui permet de réagir en conséquence à un changement d'état du véhicule.  
Par exemple:  
- Si le véhicule obtient l'état "broken", le centre de controle lui associra un réparateur
- Si le véhicule obtient l'état "stolen", le centre de controle arrête la prise en charge de celui-ci
- Si le véhicule obtient l'état "discharged", le centre de controle prendra les mesure nécessaire pour remédier à cet état (ici aucune mesure comme on n'as coder que des emplacement capable de recharger les véhicules, voir "notes particulières")
- etc...  

On utilise une fois de plus cet observer pour la classe simulateur, permettant un affichage d'informations pertinentes.  

## principes SOLID
pricipe -> respect?
D

## notes particulièress
- la classe simulator : utilité + observer pour les display

- emplacement de véhicule

- actor : problème pour le dependency inversion principle -> mis en place pour eviter la duplication du code
- beaucoup d'exceptions pour verifier les cas imprévu
s
- une sous classe de rental station pour simplifié la création
- une sous classe de control center, pour géré différement la distribution des workers
y
- les displayer 
- couverture basse -> random