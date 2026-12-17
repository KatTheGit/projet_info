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

## Guide de Jeu

### Parcours des aires

- `DarkAnteroom` contient deux plaques qui doivent être activées simultanément pour ouvrir le passage vers `Island`. Le signal est rendu persistant afin que le passage reste ouvert.
- `Island` combine une grille générée par `BehaviorFactory.island(...)` avec les acteurs décrits dans `example3.json`. Sa plaque 2 × 2 commande le téléporteur vers `Battlefield`.
- `Battlefield` utilise une grille carrée générée avec `WATER` à l'extérieur et `SNOW` dans la zone solide, ainsi que les acteurs de `example4.json`. Deux plaques et deux vagues organisent la progression jusqu'au portail final.
- `Paradise` est une aire générée avec `WATER` et `PARADISE`. Elle contient notamment un cristal, un arbre et une pièce d'or qui sert de récompense dans cette version.

## Réponses aux questions

### Question 1

- Un petit changement de la gestion du mouvement du joueur (pour qu'il ne puisse s'arrêter)
  - Quand un mouvement finit, on en redémarre un dans la direction d'avant, ou si possible, dans la nouvelle direction désirée
- Ajouter les fantômes en utilisant la classe ICSlimeActor
  - Abstraire les classes utiles dans ICSlimePlayer pour que la classe du fantôme puisse les utiliser, comme les animations etc.
  - Ajouter des comportements uniques dans update
- Ajouter une condition de victoire

Pour un jeu si différent, ce n'est pas beaucoup de modifications, et surtout il n'y a presque pas de refactoring.

### Question 2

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

Nous utilisons une méthode de délégation avec passage de référence en paramètre. Cela permet de séparer les responsabilités des deux classes sans créer de dépendance permanente entre la grille et l'aire.