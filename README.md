# ICSlime

ICSlime est un jeu où le joueur est un slime d'un élément pris au hasard. En ramassant des fragments de différentes couleurs, le joueur peut augmenter en hauteur, largeur, et vitalité. Il peut aussi les lancer, ce qui réduit ces propriétés. Celles-ci changent comment le joueur intéragit avec le niveau!

## Lancer

Pour lancer le jeu, lancez la classe Play dans `icslime\src\main\java\ch\epfl\cs107\Play.java`.

## Touches

- W, A, S, D: déplacement du joeur
- J: attaque
- E: reset du jeu
- R: tirer fragment rouge
- G: tirer fragment vert
- B: tirer fragment bleu

(Contrôles par défault, entendues pour un clavier QWERTY)

## Documentation

La documentation interne liée à la conception du jeu se trouve dans [CONCEPTION](CONCEPTION.md).

Toutes les classes et methodes publiques qui ont étées implémentés ont de la documentation par commentaires en format Javadoc.

## Réponses aux questions

### Question 1

Comment pourriez-vous en tirer parti pour mettre en oeuvre un jeu de Pacman par exemple ? Que suffirait-il de définir ?

- Un petit changement de la gestion du mouvement du joueur (pour qu'il ne puisse s'arrêter)
  - Quand un mouvement finit, on en redémarre un dans la direction d'avant, ou si possible, dans la nouvelle direction désirée
- Ajouter les fantômes en utilisant la classe ICSlimeActor
  - Abstraire les classes utiles dans ICSlimePlayer pour que la classe du fantôme puisse les utiliser, comme les animations etc.
  - Ajouter des comportements uniques dans update
- Ajouter une condition de victoire

Pour un jeu si différent, ce n'est pas beaucoup de modifications, et surtout il n'y a presque pas de refactoring.

### Question 2

Pourquoi un type énuméré pour représenter les catégories de fragments plutôt que des
sous-classes ?

Les fragments ont tous le même comportement et la même structure, à part pour deux différences qui sont l'attribut qu'ils font croître chez le joueur et leurs animations. Il est donc beaucoup plus efficace et moins redondant d'en faire un même classe avec un type énuméré qui représente leur comportement. Une sous classe est plus adéquate pour représenter des structures avec plus de variation.

### Question 3

`SoftBody` représente un objet dont le comportement nécessite une exception dans `ICSlimeAreaBehaviour::canEnter`. D'où, il faut:
- Que cette propriété puisse facilement être attribuée à n'importe quelle classe
- Que `canEnter` vérifie facilement si un objet a cette propriété

D'où l'avantage d'exprimer `SoftBody` en tant que interface, car il peut être donné à n'importe quelle classe et la seule vérification nécessaire est `x instanceof SoftBody`

Vérifier individuellement si une classe se comporte selon cette propriété nécessite une vérification explicite pour chaque classe, ce qui:
- est moins lisible
- nécessite une mise à jour de `canEnter` à chaque fois qu'on ajout une nouvelle classe avec le comportement.

### Question 4