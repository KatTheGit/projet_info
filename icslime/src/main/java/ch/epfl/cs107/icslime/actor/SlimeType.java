package ch.epfl.cs107.icslime.actor;

import ch.epfl.cs107.play.math.Orientation;

import static ch.epfl.cs107.icslime.actor.StatusEffect.*;
import static ch.epfl.cs107.play.math.Orientation.*;

/**
 * Enumeration giving the characteristics of the different categories of slimes.
 * <p>
 * Each category defines:
 * <ul>
 *     <li>the associated graphic resources (sprite folder and region size);</li>
 *     <li>the attack animation parameters (number of frames, start and end frames
 *     during which the attack is active);</li>
 *     <li>the attack range ({@link AttackRange});</li>
 *     <li>the number of frames in the death animation;</li>
 *     <li>the status effect ({@link StatusEffect}) inflicted on the monsters that are hit.</li>
 * </ul>
 *
 * Pour des motifs pédagogiques, le commentaire est donné en françai aussi:
 * Énumération donnant les caractéristiques de différentes catégories de slimes.
 * <p>
 * Chaque catégorie définit :
 * <ul>
 *     <li>les ressources graphiques associées (dossier de sprites et taille des régions) ;</li>
 *     <li>les paramètres de l'animation d'attaque (nombre d'images, images de début et de fin
 *     pendant lesquelles l'attaque est active) ;</li>
 *     <li>la portée de l'attaque ({@link AttackRange}) ;</li>
 *     <li>le nombre d'images de l'animation de mort ;</li>
 *     <li>l'effet de statut ({@link StatusEffect}) infligé aux monstres touchés.</li>
 * </ul>
 */
public enum SlimeType {
    AMETHYST("amethyst/", 64, 9, false,
            AttackRange.ALL_AROUND, 10, STUN),
    BOMB("bomb/", 64, 10, false,
            AttackRange.ALL_AROUND, 8, BURN),
    DEMON("demon/", 64, 10, false,
            AttackRange.FRONT, 10, FEAR),
    EARTH("earth/", 128, 10, true,
            AttackRange.ALL_AROUND, 10, STUN),
    FIRE("fire/", 64, 10, false,
            AttackRange.ALL_AROUND, 10, BURN),
    ICE("ice/", 64, 10, false,
            AttackRange.FRONT, 10, SLOW),
    MAGMA("magma/", 64, 9, false,
            AttackRange.ALL_AROUND, 10, BURN),
    NORMAL("normal/", 64, 10, false,
            AttackRange.ALL_AROUND, 10, NONE),
    THUNDER("thunder/", 64, 10, false,
            AttackRange.ALL_AROUND, 10, STUN),
    UNDEAD("undead/", 64, 11, false,
            AttackRange.FRONT, 10, FEAR),
    WATER("water/", 128, 9, true,
            AttackRange.ALL_AROUND, 10, SLOW),
    WIND("wind/", 128, 10, true,
            AttackRange.ALL_AROUND, 10, SLOW);

    private final static Orientation[] BASIC_ORDER = new Orientation[]{DOWN, UP, LEFT, RIGHT};
    private final static Orientation[] REVERSED_ORDER = new Orientation[]{DOWN, UP, RIGHT, LEFT};
    public final String folderName;
    public final int regionSize;
    public final int attackFrames;
    public final AttackRange attackRange;
    public final int deathFrames;
    public final StatusEffect statusEffect;
    private final boolean orderReversedIfIdle;
    SlimeType(String folderName, int regionSize, int attackFrames, boolean orderReversedIfIdle,
              AttackRange attackRange,
              int deathFrames, StatusEffect statusEffect) {
        this.folderName = folderName;
        this.regionSize = regionSize;
        this.attackFrames = attackFrames;
        this.orderReversedIfIdle = orderReversedIfIdle;
        this.attackRange = attackRange;
        this.deathFrames = deathFrames;
        this.statusEffect = statusEffect;
    }

    public Orientation[] order(boolean isIdle) {
        return isIdle && orderReversedIfIdle ? REVERSED_ORDER : BASIC_ORDER;
    }

    public enum AttackRange {
        FRONT,
        ALL_AROUND
    }
}