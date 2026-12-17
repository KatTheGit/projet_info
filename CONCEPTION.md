# Classes Importantes

Descriptions de classes importantes, leur utilité, leurs avantages, et les avantages qu'elle tirent d'autres classes.

## 1. ICSlime de base

### ICSlimePlayer

La classe contenant le joueur. Elle hérite de:
- `FragmentedActor`, qui représente un acteur qui intéragit avec les fragments.
- de `ICSlimeActor` (FragmentedActor en hérite), qui représente de manière abstraite un acteur de taille variable pour ce jeu.

### ICSlimeActor

Cette classe abstraite aide à définir un acteur et expose plusieures méthodes en dispensant aux sous-classes de les implémenter, comme remove(), getFieldOfViewCells(), getCurrentCells(), getCurrentWidth(), getCurrentHeight(). Le plus possible de comportement commun a été mis ici au fil de la conception du jeu pour rendre le code plus simple.

### ICSlimeBehaviour

Hérite AreaBehavior et le remplace dans le code. Cette classe redéfinit des comportements pour les rendre uniques à notre jeu, comme canEnter() qui change certaines collisions comme avec les fragments, ou ICSlimeCell qui sert à exprimer les cellules de nos niveaux.

### Obstacle

Une classe abstraite qui définit de manière générale un obstacle de taille variable et exposant une implémentation de getCurrentCells() pour éviter ce calcul à chaque sous-classe.
Les sous-classes de Obstacle sont:
- Block: le bloc déplacable
- Stone: la pierre cassable
- StructuralObstacle: un obstacle structurel

### ISClimeCollectableAreaEntity

Classe abstraite qui définit un objet ramassable. Contient un comportement par défaut utilisé par toutes ses sous-classes (Coin, Fragment), qui fait que une fois que le ramassable est dans la même cellule qu'une de celles du joueur, il est ramassé (supprimé). Les sous-classes, si elles le veulent, peuvent spécifier un effet spécial à la collection.

## 2. Blocs et Fragments

### Fragment

Peut être ramassé par un joueur et contient un enum pour représenter son type (sa couleur).

### FragmentedActor

Une classe abstraite, sous-classe de ICSlimeActor et superclasse de ISClimePlayer, qui définit le comportement des acteurs qui intéragissent avec les fragments. Elle introduit un inventaire de fragments, une fonction qui permet de les lancer, et met déjà par défault à jour sa taille.

### Block

Un `Block` est une classe héritant d'obstacle, qui peut être poussée comme demandé dans l'énoncé. Grâce à sa superclasse (`Obstacle`), il ne doit que implémenter sont comportement lié au fait qu'il est déplaçable, et dessiner sa sprite. Le code du déplacement est partiellement différent à ce qui est demandé dans l'énoncé.

## 3. Génération Procédurale

Fait par Mariana.

## 4. Champs de Bataille

### Obstacles structuraux

L'implémentation de ces obstacles de taille variable était facilité par le niveau d'abstraction de la classe `Obstacle`. Uniquement les constructeurs et la fonction `draw()` ont dûs être définis.

### Monster

Une classe héritant de `ICSlimeActor`. Elle implémente les comportements nécessaires pour conformer à l'énoncé, notamment:
- une redéfinission de getFielfOfViewCells() qui retourne sa portée (`detectionRange`).
- une redéfinition de `draw` pour son animation.
- une redéfinition de `update` pour son comportement unique.
- Des enums facilitant la représentation des attributs du monstre et la "state machine" de son comportement.

# Déviations par rapport à l'énoncé

## Block

Le déplacement n'est pas fait conformément à l'énoncé. L'énoncé demande de téleporter le bloc poussé de l'autre côté de la chaine de blocs. Pour avoir une animation plus agréable, notre implémentation les fait se déplacer un à un avec la méthode `move()`.