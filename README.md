# Question 1

Comment pourriez-vous en tirer parti pour mettre en oeuvre un jeu de Pacman par exemple ? Que suffirait-il de définir ?

- Un petit changement de la gestion du mouvement du joueur (pour qu'il ne puisse s'arrêter)
  - Quand un mouvement finit, on en redémarre un dans la direction d'avant, ou si possible, dans la nouvelle direction désirée
- Ajouter les fantômes en utilisant la classe ICSlimeActor
  - Abstraire les classes utiles dans ICSlimePlayer pour que la classe du fantôme puisse les utiliser, comme les animations etc.
  - Ajouter des comportements uniques dans update
- Ajouter une condition de victoire

Pour un jeu si différent, ce n'est pas beaucoup de modifications, et surtout il n'y a presque pas de refactoring.

# Question 2

Pourquoi un type énuméré pour représenter les catégories de fragments plutôt que des
sous-classes ?

Les fragments ont tous le même comportement et la même structure, à part pour deux différences qui sont l'attribut qu'ils font croître chez le joueur et leurs animations. Il est donc beaucoup plus efficace et moins redondant d'en faire un même classe avec un type énuméré qui représente leur comportement. Une sous classe est plus adéquate pour représenter des structures avec plus de variation.

# Question 3

# Question 4