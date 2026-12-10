package ch.epfl.cs107.icslime.actor;

/**
 * Represents the different types of fragments that the slime can collect or throw, each with different effects:
 * <p>
 * 1. GREEN: Controls the slime's width.
 * - Physical impact: Increases the width of the slime's body.
 * - Interaction: Provides strength to push horizontal obstacles (East/West).
 * <p>
 * 2. BLUE: Controls the slime's length.
 * - Physical impact: Increases the length of the slime's body.
 * - Interaction: Provides strength to push vertical obstacles (North/South).
 * <p>
 * 3. RED: Controls the slime's "vitality".
 * - Vitality: Represents the slime's life reserve. The slime must keep at least 1 fragment of each type to survive.
 * - Projections: Used as a destructive projectile (deals damage to monsters).
 *
 * Pour des motifs pédagogique, le commentaire est aussi donné en français:
 *
 * Représente les différents types de fragments que le slime peut collecter ou projeter, ils ont differents impacts :
 * <p>
 * 1. GREEN : Contrôle la largeur du slime.
 * - Impact physique : Augmente la largeur du corps du slime.
 * - Interaction : Donne de la force pour pousser les obstacles horizontaux (Est/Ouest).
 * <p>
 * 2. BLUE : Contrôle la longueur du slime.
 * - Impact physique : Augmente la longueur du corps du slime.
 * - Interaction : Donne de la force pour pousser les obstacles verticaux (Nord/Sud).
 * <p>
 * 3. RED : Contrôle la "vitalité" du slime.
 * - Vitalité : Représente la réserve de vie du slime. Le slime doit conserver au moins 1 fragment de chaque type pour survivre.
 * - Projections : Utilisé comme projectile destructeur (fais des degats aux monstres).
 */
public enum FragmentType {
    GREEN("green"),
    BLUE("blue"),
    RED("red");

    public final static String PATH = "icslime/fragment/";
    public final String spriteName;

    FragmentType(String spriteName) {
        this.spriteName = spriteName;
    }
}
