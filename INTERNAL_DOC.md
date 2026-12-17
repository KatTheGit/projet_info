# Documentation Interne

Ce fichier contient une documentation interne du jeu beaucoup plus détaillée.

# Classes Importantes

## 1. ICSlime de base

### ICSlimePlayer

La classe contenant le joueur. Elle hérite de :
- `FragmentedActor`, qui représente un acteur qui interagit avec les fragments.
- `ICSlimeActor` (dont `FragmentedActor` hérite), qui représente de manière abstraite un acteur de taille variable pour ce jeu.

### ICSlimeActor

Cette classe abstraite aide à définir un acteur et expose plusieurs méthodes en dispensant les sous-classes de les implémenter, comme `remove()`, `getFieldOfViewCells()`, `getCurrentCells()`, `getCurrentWidth()` et `getCurrentHeight()`. Le plus possible de comportement commun a été mis ici au fil de la conception du jeu pour rendre le code plus simple.

### ICSlimeBehaviour

Hérite de `AreaBehavior` et le remplace dans le code. Cette classe redéfinit des comportements pour les rendre uniques à notre jeu, comme `canEnter()`, qui change certaines collisions, notamment avec les fragments. Sa classe interne `ICSlimeCell` sert à représenter les cellules de nos niveaux.

### Obstacle

Une classe abstraite qui définit de manière générale un obstacle de taille variable et expose une implémentation de `getCurrentCells()` pour éviter ce calcul à chaque sous-classe.
Les sous-classes de `Obstacle` sont :
- `Block` : le bloc déplaçable.
- `Stone` : la pierre cassable.
- `StructuralObstacle` : un obstacle structurel.

### ICSlimeCollectableAreaEntity

Classe abstraite qui définit un objet ramassable. Elle contient un comportement par défaut utilisé par ses sous-classes (`Coin`, `Fragment`) : une fois que le ramassable se trouve dans la même cellule qu'une de celles du joueur, il est ramassé (supprimé). Les sous-classes peuvent spécifier un effet spécial lors de la collecte.

## 2. Blocs et Fragments

### Fragment

Peut être ramassé par un joueur et contient un enum pour représenter son type (sa couleur).

### FragmentedActor

Une classe abstraite, sous-classe de `ICSlimeActor` et superclasse de `ICSlimePlayer`, qui définit le comportement des acteurs qui interagissent avec les fragments. Elle introduit un inventaire de fragments, une fonction qui permet de les lancer, et met déjà à jour sa taille par défaut.

### Block

Un `Block` est une classe héritant d'`Obstacle`, qui peut être poussé comme demandé dans l'énoncé. Grâce à sa superclasse (`Obstacle`), il ne doit implémenter que son comportement lié au fait qu'il est déplaçable, ainsi que le dessin de son sprite. Le code du déplacement est partiellement différent de ce qui est demandé dans l'énoncé.

## 3. Génération procédurale d'aires

### ICSlimeBehaviour et ICSlimeCell

Une aire est représentée par une grille de cellules. Chaque cellule est une instance interne de `ICSlimeBehaviour.ICSlimeCell`. Elle conserve son type (par exemple `WATER`, `MEADOW`, `SNOW` ou `PARADISE`), ses coordonnées et un masque utilisé pour choisir la variante graphique de la tuile.

Les règles de déplacement sont centralisées dans `ICSlimeCell.canEnter()`. Une cellule non praticable refuse l'entrée. Pour les cellules praticables, la méthode examine les acteurs déjà présents et empêche les superpositions bloquantes, tout en autorisant certains cas particuliers entre `FragmentedActor` et `SoftBody`.

### Tile

`Tile` est une `AreaEntity` associée à une cellule. Son constructeur choisit le répertoire de sprites selon le type de cellule, puis sélectionne le sprite à partir du masque graphique. La tuile est non bloquante et n'accepte pas d'interaction : elle sert uniquement à représenter le terrain.

L'utilitaire `ICSlimeBehaviorGraphicUtility` contient `setMasks()`, qui calcule les masques de bordure en examinant les cellules voisines. Dans le flux d'initialisation analysé, cette méthode n'est toutefois pas appelée : les masques des cellules conservent donc leur valeur initiale (`0`) lors de la création des `Tile`. C'est un point à vérifier si les bordures graphiques attendues ne sont pas visibles.

### GenerationMode et BehaviorFactory

`GenerationMode` est une interface qui expose `buildBehavior(window, areaTitle)`. Elle permet à `ICSlimeArea` de demander la construction d'un comportement sans dépendre directement de la forme de la grille.

`BehaviorFactory` implémente cette interface et stocke un tableau `ICSlimeCellType[][]`. Ses méthodes statiques construisent ce tableau avant que `buildBehavior()` le transmette à `ICSlimeBehaviour`.

Les principales fabriques sont :
- `square(fluid, solid, ...)` : une cellule est solide si sa distance de Chebyshev au centre est inférieure ou égale au seuil. Cette forme est utilisée par `Battlefield` et `Paradise`.
- `island(fluid, solid)` : construit l'union d'un disque central de rayon 14 et de quatre disques de coin de rayon 7 sur une grille de 32 × 32. Cette forme est utilisée par `Island`.
- `Diamond(fluid, solid, ...)` : une cellule est solide si sa distance de Manhattan au centre ne dépasse pas le rayon calculé. Cette fabrique est utilisée par `DiamondLand`.

La fabrique `square` accepte aussi un centre et une longueur de côté explicites, notamment pour adapter la forme de `Battlefield`. `DiamondLand` utilise bien `BehaviorFactory.Diamond()`, mais cette aire n'est pas enregistrée dans `ICSlime.createAreas()` dans la version analysée ; elle ne fait donc pas partie de la progression lancée par le jeu.

### ICSlimeArea

`ICSlimeArea` centralise l'initialisation des aires ICSlime. Ses constructeurs permettent de fournir une `GenerationMode`, un nom de configuration JSON, ou les deux. Lors de `begin()`, l'aire installe d'abord son comportement (généré ou lu depuis une image), charge ensuite le JSON s'il a été spécifié, appelle `createArea()`, ajoute les acteurs déclarés dans le fichier, puis enregistre les `Tile` si une génération procédurale est utilisée.

Cette organisation sépare la géométrie du terrain, la création des acteurs propres à une aire et les données variables conservées dans un fichier JSON. `getPlayerSpawnPosition()` utilise la position du JSON lorsqu'une configuration est chargée ; sinon, la position par défaut est `(6,3)`, que certaines aires peuvent redéfinir.

### Door et Teleporter

`Door` est une `AreaEntity` traversable qui conserve le nom de l'aire de destination, les coordonnées d'arrivée et un signal `Logic`. `isOpen()` retourne l'état de ce signal.

`Teleporter` spécialise `Door` pour gérer une zone de taille configurable et une animation de portail. Le portail n'est dessiné que lorsqu'il est ouvert. Les téléporteurs sont enregistrés dans `ICSlimeArea` par `addTeleporter()`. Le jeu `ICSlime` vérifie ensuite les téléporteurs ouverts de l'aire courante et compare leurs cellules à celles du joueur. Lorsqu'un portail correspond, le jeu initialise l'aire de destination et place le joueur aux coordonnées d'arrivée prévues. La logique de changement d'aire reste ainsi dans la classe du jeu plutôt que dans l'acteur `Door`.

### PressurePlate et PersistentSignal

`PressurePlate` est une `AreaEntity` qui implémente `Logic`. Sa taille est définie par `width` et `height`. Elle maintient un ensemble d'acteurs activateurs ; à chaque mise à jour, elle retire ceux qui ne recouvrent plus la plaque et vérifie si toutes les cellules de la plaque sont couvertes. La plaque est active uniquement lorsque l'ensemble de ses cellules est couvert.

Le paramètre `slimeOnly` limite les activateurs acceptés au joueur. Lorsque ce paramètre vaut `false`, un `Block` peut également activer la plaque. Le joueur et les blocs ajoutent leur présence à la plaque via les interactions de cellule.

`PersistentSignal` enveloppe un `Logic` et mémorise si celui-ci a déjà été activé. Dès que le signal sous-jacent passe à `ON`, le signal persistant reste ensuite `ON`, même si la condition d'origine redevient fausse. Cette classe est notamment utilisée pour mémoriser l'activation simultanée des deux plaques de `DarkAnteroom`.

## 4. Création d'acteurs au moyen de fichiers JSON

### ICSlimeConfigLoader

Une aire peut recevoir le nom d'un fichier JSON dans son constructeur. `ICSlimeArea` conserve ce nom et `ICSlimeConfigLoader` lit le fichier correspondant dans le répertoire `configs`. Le fichier contient notamment les clés suivantes :
- `terrain_spawn` : coordonnées de départ de la zone décrite par le tableau `terrain`.
- `player_spawn` : coordonnées de départ du joueur dans l'aire.
- `legend` : associe chaque caractère du terrain à un type d'acteur ou de sol.
- `terrain` : tableau de chaînes décrivant ligne par ligne les éléments à créer.

Le chargeur parcourt les lignes du terrain de haut en bas. Comme les coordonnées du jeu ont leur origine en bas à gauche, l'ordonnée est inversée lors de la conversion :
`x = terrain_spawn.x + colonne` et `y = terrain_spawn.y + (nombre_de_lignes - 1 - ligne)`.
Cette conversion permet de placer les acteurs aux coordonnées attendues dans l'aire.

Pour chaque caractère, le chargeur consulte la légende. Les entrées correspondant au sol (`floor` ou `.`) ne créent pas d'acteur. Les autres valeurs permettent de créer notamment des pierres, des blocs, des fragments colorés, des pièces et des obstacles structurels (roches, arbres, buissons, igloos et montagnes). Un type inconnu ou un indice de sprite invalide provoque une erreur explicite.

### Utilisation dans Island et DarkAnteroom

`Island` utilise le constructeur `super("example3", BehaviorFactory.island(...))`. La grille est donc générée procéduralement, tandis que les acteurs et le point de départ du joueur sont issus de `example3.json`. Dans ce fichier, `player_spawn` est défini à `(8,11)`. Le chargeur ajoute les roches, blocs, fragments et autres éléments décrits par la légende.

Dans `DarkAnteroom`, le portail situé en haut à droite mène à `Island`, avec une arrivée en `(15,16)`. Son ouverture dépend d'un `And` entre la plaque activable par les blocs en `(4,10)` et la plaque réservée au slime en `(7,11)`. Le résultat de cette conjonction est enveloppé dans `PersistentSignal` : une fois les deux plaques activées simultanément, l'accès reste débloqué.

`Island` ajoute également une plaque réservée au slime de taille 2 × 2 en `(11,9)`. Le téléporteur de taille 2 × 2 placé en `(14,15)` mène à `Battlefield` et conduit le joueur en `(15,8)` lorsque la plaque est active.

Le parcours prévu par les aires enregistrées est donc : `DarkAnteroom` → `Island` → `Battlefield` → `Paradise`. Le premier passage est conditionné par les deux plaques de `DarkAnteroom` ; le passage d'`Island` à `Battlefield` dépend de la plaque 2 × 2 d'`Island`.

## 5. Vagues de monstres et aires finales

### MonsterWave

`MonsterWave` est une `AreaEntity` invisible, traversable et non interactive. Elle implémente également `Logic` afin de pouvoir servir de condition à un autre élément du jeu. Sa construction reçoit l'aire, la position, le signal déclencheur, la difficulté et le rayon de génération.

Les difficultés sont représentées par l'énumération `Difficulty`. Les compositions codées sont :

| Difficulté | Monstres faibles | Monstres moyens | Monstres forts |
|---|---:|---:|---:|
| `EASY` | 2 | 1 | 0 |
| `MEDIUM` | 1 | 2 | 0 |
| `HARD` | 0 | 2 | 2 |

À chaque `update()`, `MonsterWave` vérifie si son signal déclencheur est actif et si la vague n'a pas encore été lancée. Le booléen `triggered` empêche un second déclenchement. Une fois activée, la vague construit une réserve de positions candidates dans le carré centré sur sa position, de rayon `radius` : les décalages en x et en y vont de `-radius` à `+radius`.

Les monstres sont créés par ordre de force croissante : faibles, moyens, puis forts. Pour chaque monstre, une position est tirée au hasard dans la réserve. La position est retirée de la réserve, puis le jeu vérifie si le monstre peut entrer dans les cellules correspondantes. Si la case est bloquée ou inaccessible, elle n'est pas réutilisée et une autre position est tentée. Si aucune position valide ne reste, la vague peut contenir moins de monstres que prévu. Les orientations et les types de monstres sont également tirés au hasard.

`MonsterWave` maintient la liste des monstres qu'elle a créés. Tant que la vague est active, elle retire de cette liste les monstres qui ont terminé leur animation de mort et ont été retirés de l'aire. `Monster.isAlive()` reste vraie pendant l'animation de mort et ne devient fausse qu'une fois cette animation terminée. La vague est donc considérée comme vaincue après la fin de la mort du dernier monstre.

Comme `MonsterWave` implémente `Logic`, `isOn()` vaut `true` après le déclenchement et tant que la vague n'est pas vaincue. `isOff()` devient `true` une fois la vague terminée. Si aucun monstre n'a pu être placé, la vague est considérée comme vaincue immédiatement.

### Battlefield

`Battlefield` combine une grille procédurale carrée de 32 × 32, construite avec `WATER` à l'extérieur et `SNOW` dans la zone solide, et les acteurs décrits dans `example4.json`. Le fichier fournit notamment les obstacles structurels, fragments, blocs, pierres, pièces et la position de départ du joueur `(13,1)`.

L'aire contient deux plaques et deux vagues :
- La première plaque, en `(5,9)`, est de taille 1 × 1 et réservée au slime. Elle déclenche la première vague.
- La première vague apparaît autour de `(5,11)`, avec un rayon de 3 et une difficulté `EASY`.
- La seconde plaque, en `(15,20)`, est de taille 2 × 2 et réservée au slime. Elle intervient dans le déclenchement de la seconde vague.
- La seconde vague apparaît autour de `(15,21)`, avec un rayon de 3 et une difficulté `HARD`.

La première vague est déclenchée directement par la première plaque. Le signal de la seconde vague est une conjonction : la première vague doit avoir été déclenchée, être terminée et la seconde plaque doit être active. Le portail final, situé en `(11,19)` et de taille 2 × 2, mène à `Paradise` en `(15,15)` après la défaite de la seconde vague.

Dans le code actuel, la condition de la seconde vague consulte l'état courant de la seconde plaque : son activation n'est pas mémorisée par `PersistentSignal`. Elle doit donc être active au moment où la première vague est déjà vaincue pour que le signal combiné passe à `ON`. Si l'intention est de mémoriser une activation antérieure de la plaque, il faudrait envelopper cette condition dans un signal persistant.

### Paradise

`Paradise` est générée procéduralement sur une grille de 32 × 32, avec `WATER` comme type fluide et `PARADISE` comme type solide. Le point de départ du joueur est `(15,15)`. L'aire contient un cristal en `(12,15)`, un arbre en `(18,15)` et une pièce d'or en `(16,15)`. La pièce d'or constitue la récompense choisie dans cette version du projet ; le code ne crée pas le slime amical décrit comme exemple dans la vidéo de l'énoncé.

### Enregistrement des aires dans le jeu

La méthode `createAreas()` de `ICSlime` ajoute `DarkAnteroom`, `Island`, `Battlefield` et `Paradise`. Le jeu commence dans `DarkAnteroom`. À chaque mise à jour, il recherche un téléporteur ouvert recouvert par les cellules du joueur ; si un passage est trouvé, il initialise l'aire de destination et replace le joueur à la coordonnée d'arrivée du téléporteur.

## Mécaniques et classes importantes

### Génération et construction des aires

- `ICSlimeBehaviour` représente le comportement du terrain sous forme de grille. Chaque `ICSlimeCell` possède un type, des coordonnées et un masque graphique. `canEnter()` vérifie si une cellule est praticable et si les acteurs présents permettent l'entrée.
- `Tile` représente graphiquement une cellule. Elle choisit son sprite selon le type de cellule et son masque ; elle ne bloque pas le passage et n'est pas interactive.
- `GenerationMode` définit le contrat `buildBehavior(window, areaTitle)`, utilisé pour construire le comportement d'une aire.
- `BehaviorFactory` implémente ce contrat et fournit plusieurs formes de grilles : `square` (zone carrée), `island` (île formée de disques) et `Diamond` (zone en diamant).
- `ICSlimeArea` initialise une aire : elle installe le comportement du terrain, charge éventuellement une configuration JSON, appelle `createArea()`, ajoute les acteurs configurés et enregistre les `Tile` lorsque le terrain est généré procéduralement.

### Configuration JSON

`ICSlimeConfigLoader` lit les fichiers du dossier `configs`. Les principales clés sont :
- `terrain_spawn` : position de départ de la grille décrite dans le fichier.
- `player_spawn` : position d'apparition du joueur.
- `legend` : associe les caractères du terrain aux types d'acteurs ou au sol.
- `terrain` : tableau de chaînes qui décrit les éléments à placer, ligne par ligne.

Le chargeur convertit les coordonnées du tableau en coordonnées du jeu. Les lignes étant parcourues de haut en bas alors que l'origine du jeu est en bas à gauche, l'ordonnée est inversée. Les caractères représentant le sol (`floor` ou `.`) ne créent pas d'acteur ; les autres entrées de la légende permettent notamment de placer des blocs, pierres, fragments, pièces et obstacles structurels.

### Passages et plaques de pression

- `Door` représente un passage vers une autre aire. Il conserve la destination, la position d'arrivée et un signal `Logic` qui détermine s'il est ouvert.
- `Teleporter` est une spécialisation de `Door` qui ajoute une zone de taille configurable et une animation de portail. Le jeu vérifie les téléporteurs ouverts recouverts par le joueur, puis charge l'aire de destination et le replace à la position d'arrivée.
- `PressurePlate` implémente `Logic`. Elle devient active lorsque toutes ses cellules sont couvertes par les acteurs autorisés. Avec `slimeOnly`, seul le joueur peut l'activer ; sinon, un `Block` peut aussi être utilisé.
- `PersistentSignal` mémorise qu'un signal logique a déjà été activé. Une fois passé à `ON`, il reste actif même si la condition initiale redevient fausse. Il sert notamment à conserver le déblocage du passage de `DarkAnteroom`.

Ces signaux peuvent être combinés avec les opérateurs logiques pour conditionner l'ouverture d'un téléporteur ou le déclenchement d'une vague.

### Monstres et vagues

`Monster` est un `ICSlimeActor` qui possède un comportement propre, une portée de détection (`detectionRange`), des animations et des états qui organisent son comportement sous forme de machine à états.

`MonsterWave` est une entité invisible et traversable qui implémente `Logic`. Elle attend un signal déclencheur, puis crée une composition de monstres selon la difficulté (`EASY`, `MEDIUM` ou `HARD`). Les positions sont choisies aléatoirement dans un carré autour de son emplacement ; une position est retirée des possibilités après avoir été essayée. Une case bloquée ou inaccessible n'est donc pas réutilisée, et la vague peut contenir moins de monstres que prévu.

La vague reste active jusqu'à ce que tous les monstres créés aient terminé leur animation de mort et aient été retirés de l'aire. `isOff()` indique alors que la vague est terminée. Le booléen `triggered` empêche de lancer une même vague plusieurs fois.


## Déviations par rapport à l'énoncé

### Block

Le déplacement n'est pas fait conformément à l'énoncé. L'énoncé demande de téléporter le bloc poussé de l'autre côté de la chaîne de blocs. Pour avoir une animation plus agréable, notre implémentation les fait se déplacer un à un avec la méthode `move()`.

### Points d'attention relevés dans l'implémentation

- `ICSlimeBehaviorGraphicUtility.setMasks()` existe, mais aucun appel n'a été trouvé dans le flux d'initialisation des grilles. Les `Tile` reçoivent donc le masque initial `0`.
- `DiamondLand` utilise `BehaviorFactory.Diamond()`, mais cette aire n'est pas ajoutée à `ICSlime.createAreas()` dans la version analysée.
- L'activation de la seconde plaque de `Battlefield` n'est pas mémorisée : elle doit être active au moment où la première vague est vaincue.
- La récompense codée dans `Paradise` est une pièce d'or, et non le slime amical montré dans la vidéo de l'énoncé.
- L'analyse du dépôt confirme la structure du code, mais ne remplace pas un lancement du jeu et une vérification visuelle des positions et des animations.

## Attaques des Slime (5.3)

Les attaques des slime ont étées implémentées de manière simplifiée à cause de contraintes de temps.
- Les attaques se font dans les cellules directement devant le slime (les cellules rendues par `getFieldOfViewCells`), et les attaques des ennemis ainsi que celles des slimes n'ont pas de type.