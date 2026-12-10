package ch.epfl.cs107.icslime.actor.harmful;

/**
 * Enumeration describing the visual and animation properties of each monster species in the game.
 * <p>
 * Each constant holds the data needed to load and play a monster's animations:
 * the folder containing its images, the size of a sprite frame, and the
 * number of frames in each animation (idle, walk, run, attack, death). It also defines
 * the window of frames during which an attack is considered active.
 *
 * Pour des motifs pédagogiques, le commentaire est donné en français aussi:
 * Décrit les propriétés visuelles et d'animation de chaque espèce de monstre du jeu.
 * <p>
 * Chaque constante contient les données nécessaires pour charger et jouer les animations
 * d'un monstre : le dossier contenant ses images, la taille d'une image (frame) de sprite, et le
 * nombre d'images de chaque animation (repos, marche, course, attaque, mort). Elle définit également
 * la fenêtre d'images pendant laquelle une attaque est considérée comme active.
 * <p>
 */

public enum MonsterType {
    ALIEN("alien/", 64, 12, 8,
            8, 12, 9),
    DEMON("demon/", 128, 4, 6,
            8, 10, 13),
    GHOST("ghost/", 64, 4, 6,
            6, 12, 9),
    GOBLIN("goblin/", 64, 4, 6,
            8, 5, 6),
    GOLEM("golem/", 128, 4, 8,
            8, 9, 8),
    //GREMLIN("gremlin/", 64, 4, 6, 8, 6, 10),
    HYENA("hyena/", 64, 4, 6,
            8, 10, 6),
    //LICH("lich/", 64, 4, 6, 6, 8, 10),
    LIZARDMAN("lizardman/", 64, 4, 6,
            8, 7, 7),
    MUSHROOM("mushroom/", 64, 4, 6,
            6, 8, 9),
    ORC("orc/", 64, 4, 6,
            8, 8, 8),
    PLANT("plant/", 64, 4, 6,
            8, 7, 8),
    RAT("rat/", 128, 6, 6,
            6, 8, 5),
    SKELETON("skeleton/", 64, 4, 6,
            8, 9, 6),
    TREE("tree/", 128, 4, 6,
            8, 7, 6),
    VAMPIRE("vampire/", 64, 4, 6,
            8, 12, 11),
    ZOMBIE("zombie/", 64, 4, 6,
            8, 10, 9);

    public final String folderName;
    public final int regionSize;
    public final int idleFrames;
    public final int walkFrames;
    public final int runFrames;
    public final int attackFrames;
    public final int deathFrames;

    MonsterType(String folderName,
                int regionSize,
                int idleFrames,
                int walkFrames,
                int runFrames,
                int attackFrames,
                int deathFrames) {
        this.folderName = folderName;
        this.regionSize = regionSize;
        this.idleFrames = idleFrames;
        this.walkFrames = walkFrames;
        this.runFrames = runFrames;
        this.attackFrames = attackFrames;
        this.deathFrames = deathFrames;
    }

}
