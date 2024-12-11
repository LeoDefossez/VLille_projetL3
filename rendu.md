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
- Pour créer la documentation (qui se seront retrouvés dans .../coo-projet/docs):  
make doc  
- Pour créer le Jar (qui se sera retouvé dans .../coo-projet):  
make Vlille.jar  
- Pour créer les classes (qui se seront retrouvés dans .../coo-projet/classes):  
make cls  
- Pour créer et excecuter les testes (qui se seront retrouvés dans .../coo-projet/testclasses):  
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
Ce pattern à été appliqué entre les acteurs et les véhicules.  
Les acteurs représentent les objets qui peuvent agir sur un vehicule, c'est à dire modifier leurs caractéristiques, comme la durabilitée (ou la batterie).  
Par exemeple, si l'on veut recharger un véhicule électrique, on as besoin de savoir si le véhicules est éléctrique ou non.  
Grâce au pattern Visitor, on peut agir en fonction du type de véhicule sans recourir à des casts ou à de longues séries de conditions if. 
De plus celui-ci permet l'ajout simple de nouveau type de véhicules, en ajoutant simplement une methode aux vistieur, sans modifications des methodes déjà existantes.  

### state
Ce pattern à été appliqué sur les vehicules.   
Il permet au vehicules de connaitre son état actuel, et de définir sa capacité à être utilisé.  

Comme on se rend compte que les vehicules peuvent être cassés ou déchargés (pour des vehicule électrique), et que cet état à un impact sur les actions que l'on peut faire sur un vehicule, on as appliqué le pattern state pour définir simplement ces comportements.  

### composite
Ce pattern à été appliqué sur les états des vehicules.  

Car on se rend compte que simplement un pattern state n'est pas suffisant:  
- Il est possible qu'un véhicule soit à la fois cassé et décharger, il faut donc prendre en compte le fait qu'un vehicule peut avoir plusieurs état simultanés   
- Il faut faire des cast (instanceof), dans le cas où on applique un état spécifique aux vehicules éléctriques  

On as donc la solution d'appliquer un pattern composite sur les états des vehicules.  
Cela permet de regler ces problèmes:  

Dans le cas des états simultanés:  
Les états des vehicules sont représenter par des conteneurs d'états.  
Cela permet alors d'avoir un conteneur d'états qui stock l'ensemble des états actuels d'un vehicule.  

Dans le cas de vehicules avec des spécifications plus fortes (ici éléctriques):  
Les états définissent comment "s'abîmes" les vehicules, c'est à dire qu'un vehicule "basique", réduit simplement sa durabilitée, et un vehicule éléctrique réduit en plus sa batterie.  
Pour cela, on défini plusieurs conteneurs différents,  
dans notre cas on as des conteneur "basic" communs à tout les vehicules, et pour les vehicules éléctriques, on ajoute alors un conteneur "electrical".  
Un vehicule éléctrique possède alors ces deux conteneurs, l'un gérant les problèmes communs à tout véhicules et l'autre communs aux vehicules éléctriques.  

Comme expliqué ci dessus, ce pattern permet alors aux véhicules d'avoir plusieurs états simultanés, et permet à la fois d'appliquer ces même états à des véhicules ayant des spécifications plus fortes.  

De plus il permet alors d'ajouter simplement de nouveau états, comme énnoncé dans le sujet, on pourrai rajouter un état définissant un problème de peinture sur les véhicules en l'ajoutant aux états "basiques" des véhicules.  

Il permet aussi d'ajouter facilement des véhicules avec de nouvelles spécifications, en ajoutant alors un nouveau conteneur sans modifier les états déjà existants.

### strategy
Ce pattern as été appliqué sur les methodes de redistribution.  

Les methodes de redistribution pouvant changées indépendemment du centre de controle, et celle-ci représentant uniquement différentes manières de réalisé un algorithme.  
On se rend compte que cette définition correspond parfaitement au pattern de strategy.  
 
L'application de celui ci permet au centre de controle de choisir sa methode de redistribution, et nous pouvons choisir de modifier sa methode de redistribution sans créer un nouveau centre de controle.  

De plus dans le sujet il nous est proposé de faire une methode de redistribution round robin, ici on as opter pour une methode random, ce pattern permet alors d'ajouter simplement cette methode de redistribution sans modification de code.  
(par manque de temps on as implémenter que la methode de random)  


### observer
Ce pattern à été appliqué sur deux classes différentes.  

#### observer sur les stations
Cet observer permet aux station de notifier les classes nécessitant l'information, sur le fait qu'un véhicule ait été louer, ou déposer dans une station.  

Dans notre cas le centre de controle est observeur de ses stations, cela lui permet de savoir quels véhicules sont actuellement louer, et il peut alors en déduire si des vols on était fait. Il utilise aussi ces informations dans le but de compter la durée des emprunts de ces véhicules.  
On l'utilisera aussi pour la classe simulateur pour display des informations pertienente (simulateur expliquer dans la partie "notes particulières").  



#### observer sur les states
Cet observer permet aux états des véhicules de notifier tout les objets nécessitant l'information sur les changement d'états d'un véhicule.  

Dans notre cas le centre de controle est observeur des états des véhicules, cela lui permet de réagir en conséquence à un changement d'état du véhicule.  
Par exemple:  
- Si le véhicule obtient l'état "broken", le centre de controle lui associra un réparateur
- Si le véhicule obtient l'état "stolen", le centre de controle arrête la prise en charge de celui-ci
- Si le véhicule obtient l'état "discharged", le centre de controle prendra les mesure nécessaire pour remédier à cet état (ici aucune mesure comme on n'as coder que des emplacement de véhicules capable de recharger les véhicules, voir "notes particulières")
- etc...  

On utilise une fois de plus cet observer pour la classe simulateur, permettant un affichage d'informations pertinentes.  

## principes SOLID

### Single Responsibility principle
Ce principe a été respecté dans l’ensemble du projet, chaque classe ayant une responsabilité unique et bien définie dans le programme.  

La seule exception (sauf erreur de ma part) est le centre de contrôle, qui centralise les informations, gère l’ensemble des stations et réagit aux changements d’état des véhicules.  


### Open/Closed principle
Comme représenter dans la partie "Design pattern", le projet est fortement basé sur l'utilisation de design pattern, permettant facilement d'étendre le programme sans modification du code actuel .


### Liskov subsistution principle
Comme on peut le remarque dans cette modélisation, on peut très facilement utiliser les super classes des objets pour pouvoir les appliqués.  

Exceptions particulières:  
- les véhicules éléctriques applique des contraintes plus forte que les véhicules basiques  
- les acteurs, les workers peuvent agir sur tout véhicules, mais les emplacements de véhicules nécessite que le véhicule sur lequel ils agissent soit stockés dans l'emplacement. (voir "notes particulières" pour la justification de ce choix)  


### interface segregation principle
Ce principe as été facilement respecter, on remarque que aucune classe n'est contrainte à l'implémentation de methodes inutile pour celle-ci.  

On peut facilement prendre l'exemple des véhicules éléctriques, les véhicules n'étant pas éléctriques ne sont pas contraints à implémenter les methodes concernant la batterie.  


### Dependency inversion principle  
Ce principe à été lui aussi respecter dans pratiquement l'entiéreté du programme à l'exception des acteurs.  
En effet, aucune classe ne dépend directement des acteurs, mais les stations dépendent des emplacements de véhicules, et le centre de controle dépend des worker. (voir "notes particulières" pour la justification de ce choix) 


## notes particulières

### La classe Simulator
Cette classe permet de définir les actions exterieures au centre de controle.  
Comme par exemple le vol, l'emprunt etc... de véhicules.  

Elle permet aussi de display des informations pertinentes sur les événements qui on lieux dans le programme.  
Les display sont fait à l'aide des classes displayer (expliquées dans la suite des notes particulières), et les informations sont obtenues à l'aide des pattern observer (comme annoncée dans la partie "Design pattern").  

L'objectif de cette classe est de faire une pacerelle entre le programme et la classe main. Il permet de ne pas implémenter d'algorithme complexe dans le main.  
Grâce à celui-ci il suffit simplement de créer des instance des objets que l'on veut ajouter dans notre programme et de lancer la simulation.

### L'interface displayer
L'interface displayer permet de définir différentes stategies pour l'affichage des informations du programme. 

### L'interface Actor
Comme énoncé dans la partie "Design pattern", cette interface permet de définir des objets qui pourrons agir sur les véhicules, en fonction de leurs types.  

Mais de plus comme énoncé dans la partie "principes SOLID", cette interface pose un problème pour le dependency inversion principle.  
Ce choix de modélisation as cependant était gardé du aux pattern visitor. Car cette interface permet d'utilisé un unique visiteur entre les acteurs et les véhicules, sans dupliquer le code.  

Le choix était donc de priorisé, le fait de ne pas dupliquer de code, plûtot que le fait de dépendre de la classe la plus haute d'un objet.q
### L'interface VehicleEmplacement
Cette interface hérite de celle l'interface actor abordée ci dessus.  

Elle permet de définir les emplacement dans lesquels seront stockés les véhicules, dans les stations.  

Elle doit pouvoir agir sur les véhicules, car, dans le cas d’un véhicule électrique, celui-ci sera rechargé directement à son emplacement.  

Comme énoncé précédement, cette classe pose un problème pour le principe de Liskov subsistution principle, car sa méthode actOnVehicle, peut lancée une exception si le véhicule sur lequel on veut agir, n'est pas contenu dans cet emplacement, ce qui diffère de la définition des workers.  

Cependant comme expliquer pour l'interface actor, la classe VehicleEmplacement n'est jamais utilisée en tant qu'actor, car l'interface actor est simplement présente pour ne pas dupliquer le code.  
iCe qui justifie ce choix de modélisation, qui va à l'encontre de ce principe est bien le fait que l'interface actor n'est pas présente dans le but d'être utilisée elle même.

De plus comme le sujet n'implique pas la création de plusieurs type d'emplacements, nous avons implémentée qu'un seul type d'emplacement, ALLInOne, permettant alors de recharger les véhicules. Ceci n'affecte donc en rien le sujet lui même. 
### Une sous classe de ControlCenter
Le control center as ici été défini comme une classe abstraite, dans le but de définir plusieurs façon de gérer les workers.  

Une seule façon de les gérer as était implémentée, en considérant que les workers était disponible en nombre illimités.  
Ce choix as été pris car il permettait de simplifier l'implémentation de control center, sans aller à l'encontre du sujet donner.  

Or le choix de définir ControlCenter comme classe abstraite laisse tout de même la possibilité d'une implémentation avec une nombre de worker limités. Ce qui permet de respecter une fois de plus le principe Open/Closed.  

### Une sous classe de RentalStation
Contrairement au centre de control, RentalStation n'est pas abstraite.

Mais comme dans notre implémentation les seuls emplacements existants sont les emplacements ALLInOne, une sous classe RentalStationALLInOne as été implémentée, dans le but de simplifier l'instantiation des stations dans notre programme.

### Beaucoup de lancement d'exception dans le code
L'implémentation as utilisée beaucoup d'exception permettant de limité au maximum les cas imprévu, et nous assurer que le programme agis bien de la façon attendu.  

[Une illustration concrète](https://gitlab-etu.fil.univ-lille.fr/leo.defossez.etu/coo-projet/-/blob/main/util/RentalStationScreen.pdf?ref_type=heads)  
Comme on peut le voir plusieurs exception sont lancées, avec une explication clair de la cause:  
1. la capacité ne correspond pas à celle attendue, le sujet nous contraint as une capacitée entre 10 et 20
2. la capacité ne correspond pas au nombre d'emplacement fourni, pouvant entrainer des erreurs dans le reste du programme
3. l'un des emplacement fourni est null, pouvant entrainer une exception NullPointer dans la suite, mais avoir un emplacement null n'as pas de sens, donc on lance cette exception directement
4. un véhicule est déjà présent dans l'un des emplacement, cela pourrait crée un conflit entre les véhicules connu par le centre de controles et les véhicules réllement dans les stations

### Un très grand nombre de Mocks
Beaucoup de Mocks sont présent dans le projet ils servent à:  
- verifier des appels à des methodes ([exemple dans VehicleTest](https://gitlab-etu.fil.univ-lille.fr/leo.defossez.etu/coo-projet/-/blob/main/util/exemple_mock.pdf?ref_type=heads))
- eviter l'utilisation de classes des fichier sources pour des tests qui ne les concernent pas

### Beaucoup de classes de testes abstraites
Pour maximiser la possibilité de créer de nouveau objets pouvants simplement être utilisés dans le programme, un maximum des tests présents dans le programme on étés écrit avec des classes abstraites.  

[Pour illustrer cette exemple](https://gitlab-etu.fil.univ-lille.fr/leo.defossez.etu/coo-projet/-/blob/main/util/VehicleTest.pdf?ref_type=heads), cette classe de test est appliquée sur une l'interface vehicle, on la met en place pour s'assurer que l'ensemble des prochain véhicules crée dans le programme soit immédiatement utilisable dans le programme du moment qu'ils vérifient ces testes.

### Couverture basse malgrés tout
[Une capture d'écran de la couverture actuelle](https://gitlab-etu.fil.univ-lille.fr/leo.defossez.etu/coo-projet/-/blob/main/util/Coverage.pdf?ref_type=heads)
La couverture totale du projet est de 82.1%.  
Et la couverture des fichiers sources ne sont que de 73.8%.  

Plusieurs raison peuvent expliquer ceci:  
- Beaucoup de getter/setter ou methode equals n'ont pas été testés.  
- Le grand nombre de mock pour les tests implique un grand nombre de getter/setter non testés (coverage des test à 89.3%)
- Une grande partie de la compléxitée du code réside dans des methodes impliquant des appel aux fonction Random. Or tester des fonction impliquant du random s'avère très souvent trop complexe, ou peu représentatif.  

Par manque de temps étant seul pour ce projet, j'ai préférer garder un coverage bas, plûtot qu'augmenter ce coverage au prix de ne plus être représentatif.

### TDD (Test-Driven-Developpment)
La methode du TDD à été appliquée sur tout le projet, à l'exeption des classes control center et simulator, reposant sur des methodes impliquant trop de random.  
Normalement le TDD revient aux étapes:  
1. faire **un** test qui échoue
2. ecrire de façon minimale, la methode permettant de validé le test
3. refactor le code
4. continuer en ajoutant un nouveau test  

Par question de temps, à chaque itérations, au lieu d'écrire un seul test, tout une classe de test était écrite.




### Mutation testing
Aucun mutation testing n'as été réalisé par manque de temps.

### modification par rapport au sujet
Les réparateurs sont supposé dans le sujet réparer en une seule periode de temps un véhicule, dans notre implémentation le réparateur augmente de manière linéaire la durabilité des véhicules, par une constante définie dans sa classe.  
Cela permet d'avoir une trace plus représentative et riche en informations dans pour notre programme.  
