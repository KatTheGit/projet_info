package ch.epfl.cs107.icslime.actor.obstacles;

import java.util.ArrayList;
import java.util.List;

import ch.epfl.cs107.icslime.actor.util.RandomGenerator;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

/**
 * A static, decorative obstacle (tree, rock, cactus, igloo, ...) placed on the area grid.
 * <p>
 * A structural obstacle occupies one or several cells (see {@link Type#getWidth()} and
 * {@link Type#getLength()}), which blocks other actors from entering them. Its visual is a
 * sprite chosen among several variants of the same {@link Type}. Sprites are loaded from
 * {@code icslime/structure/<type folder>/<variant index + 1>}.
 * <p>
 * Sprites taller than the footprint of the obstacle (for example trees) must be drawn in the
 * foreground so that they visually overlap actors walking behind them.
 *
 * Pour des motifs pédagogiques, le commentaire est aussi donné en français:
 ** Obstacle statique et décoratif (arbre, rocher, cactus, igloo, ...) placé sur la grille de l'aire.
 * <p>
 * Un StructuralObstacle occupe une ou plusieurs cellules (voir {@link Type#getWidth()} et
 * {@link Type#getLength()}), et empêche les autres acteurs d'y entrer. Son apparence est un
 * sprite choisi parmi plusieurs variantes d'un même {@link Type}. Les sprites sont chargés depuis
 * {@code icslime/structure/<dossier du type>/<indice de variante + 1>}.
 * <p>
 * Les sprites plus hauts que l'emprise de l'obstacle (par exemple les arbres) doivent être dessinés au
 * premier plan, afin de recouvrir visuellement les acteurs qui passent derrière eux.
 */
public final class StructuralObstacle extends Obstacle {

    private final static int SPRITE_INDEX_OFFSET = 1;
    private final static float FOREGROUND_DEPTH = 1000f;

    private final Type obstacleType;
    private Sprite sprite;

    public StructuralObstacle(Area area, DiscreteCoordinates position, StructuralObstacle.Type obstacleType, int index) {
        super(area, position, obstacleType.width, obstacleType.length);
        this.obstacleType = obstacleType;
        this.sprite = new Sprite("icslime/structure/" + this.obstacleType.name() + "/" + index, this.obstacleType.width, this.obstacleType.length, this);
    }
    public StructuralObstacle(Area area, DiscreteCoordinates position, StructuralObstacle.Type obstacleType) {
        this(area, position, obstacleType, RandomGenerator.RANDOM.nextInt(1, obstacleType.configs.length+1));
        System.out.println(obstacleType.configs.length);
    }

    @Override
    public void draw(Canvas canvas) {
        this.sprite.draw(canvas);
    }

    @Override
    public boolean takeCellSpace() {
        return true;
    }
    @Override
    public boolean isCellInteractable() {
        return true;
    }
    @Override
    public boolean isViewInteractable() {
        return true;
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        
    }


    /**
     * The different kinds of StructuralObstacles that can be placed in an area.
     * <p>
     * Each type defines the folder containing its sprites, its footprint on the grid
     * (width x length, in cells) and the list of its sprite variants.
     * <p>
     * Les différents types de structures pouvant être placés dans une aire.
     * <p>
     * Chaque type définit le dossier contenant ses sprites, sa taille sur la grille
     * (largeur x longueur, en cellules) et la liste de ses variantes de sprite.
     *
     */
    public enum Type {
        TREE("tree/", 1, 1,
                new SpriteConfig(3f, 222f / 70f, -.9f, 0f),
                new SpriteConfig(2.5f, 185f / 63f, -.7f, 0f),
                new SpriteConfig(3f, 213f / 58f, -.9f, 0f),
                new SpriteConfig(3f, 207f / 61f, -1f, 0f),
                new SpriteConfig(2.3f, 163.3f / 61f, -.7f, 0f),
                new SpriteConfig(3f, 207f / 62f, -1f, 0f),
                new SpriteConfig(3f, 204f / 63f, -1f, 0f),
                new SpriteConfig(3f, 222f / 63f, -.95f, 0f),
                new SpriteConfig(3f, 213f / 66f, -.95f, 0f),
                new SpriteConfig(3f, 222f / 62f, -1.05f, 0f),
                new SpriteConfig(3f, 186f / 60f, -.95f, 0f),
                new SpriteConfig(3f, 162f / 48f, -1f, 0f),
                new SpriteConfig(3f, 174f / 47f, -.85f, 0f),
                new SpriteConfig(2.5f, 155f / 49f, -.8f, 0f),
                new SpriteConfig(2f, 116f / 48f, -.6f, 0f),
                new SpriteConfig(3f, 174f / 50f, -1.05f, 0f),
                new SpriteConfig(3f, 162f / 53f, -1.15f, 0f),
                new SpriteConfig(3f, 165f / 49f, -1f, 0f),
                new SpriteConfig(2.5f, 152.5f / 54f, -.7f, 0f),
                new SpriteConfig(2.5f, 155f / 53f, -.85f, 0f),
                new SpriteConfig(2.5f, 105f / 39f, -.8f, 0f),
                new SpriteConfig(2f, 66f / 27f, -.5f, 0f),
                new SpriteConfig(2f, 70f / 30f, -.55f, 0f),
                new SpriteConfig(2f, 80f / 38f, -.5f, 0f),
                new SpriteConfig(2f, 68f / 31f, -.55f, 0f),
                new SpriteConfig(2f, 64f / 33f, -.5f, 0f),
                new SpriteConfig(2f, 78f / 33f, -.5f, 0f),
                new SpriteConfig(2f, 86f / 39f, -.5f, 0f),
                new SpriteConfig(3f, 24f / 7f, -1f, 0f),
                new SpriteConfig(3f, 144f / 29f, -.9f, 0f),
                new SpriteConfig(3f, 135f / 31f, -1.25f, 0f),
                new SpriteConfig(3f, 132f / 27f, -1.05f, 0f),
                new SpriteConfig(3f, 114f / 23f, -.9f, 0f),
                new SpriteConfig(3f, 117f / 27f, -.9f, 0f),
                new SpriteConfig(3f, 114f / 26f, -.9f, 0f),
                new SpriteConfig(2f, 44f / 15f, -.45f, 0f),
                new SpriteConfig(3f, 111f / 39f, -.8f, .2f),
                new SpriteConfig(3f, 111f / 27f, -.6f, .2f),
                new SpriteConfig(3f, 105f / 19f, -.9f, 0f),
                new SpriteConfig(2f, 50f / 13f, -.5f, 0f)
        ),

        DEAD_TREE("dead_tree/", 1, 1,
                new SpriteConfig(3f, 129f / 39f, -.8f, 0f),
                new SpriteConfig(3f, 111f / 31f, -.8f, 0f),
                new SpriteConfig(2.5f, 102.5f / 29f, -.8f, 0f),
                new SpriteConfig(1f, 14f / 15f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 12f / 14f, 0f, .1f),
                new SpriteConfig(1.5f, 42f / 23f, -.2f, 0f),
                new SpriteConfig(1.2f, 30f / 24f, -.1f, 0f),
                new SpriteConfig(2.5f, 160f / 56f, -.5f, 0.1f),
                new SpriteConfig(2.5f, 150f / 49f, -.7f, 0f),
                new SpriteConfig(1.5f, 39f / 20f, -.3f, 0f),
                new SpriteConfig(1.4f, 23.8f / 15f, -.2f, 0f),
                new SpriteConfig(2f, 74f / 28f, -.6f, 0f)

        ),

        DEAD_TREE2x1("dead_tree2x1/", 2, 1,
                new SpriteConfig(2f, 40f / 34f, 0f, 0f),
                new SpriteConfig(2f, 70f / 77f, 0f, .2f),
                new SpriteConfig(2f, 32f / 24f, 0f, 0f),
                new SpriteConfig(2f, 18f / 14f, 0f, 0f),
                new SpriteConfig(2f, 28f / 19f, 0f, 0f),
                new SpriteConfig(2f, 52f / 32f, 0f, 0f),
                new SpriteConfig(2f, 38f / 24f, 0f, 0f)
        ),

        CACTUS("cactus/", 1, 1,
                new SpriteConfig(1f, 27f / 16f, 0f, 0f),
                new SpriteConfig(1f, 23f / 17f, 0f, 0f),
                new SpriteConfig(1f, 17f / 11f, 0f, 0f),
                new SpriteConfig(1f, 27f / 29f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 12f / 14f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 25f / 26f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f)
        ),

        BUSH("bush/", 1, 1,
                new SpriteConfig(1f, 29f / 31f, 0f, 0f),
                new SpriteConfig(1f, 36f / 35f, 0f, 0f),
                new SpriteConfig(1f, 34f / 35f, 0f, 0f),
                new SpriteConfig(1f, 28f / 30f, 0f, 0f),
                new SpriteConfig(1f, 37f / 39f, 0f, 0f),
                new SpriteConfig(1f, 28f / 27f, 0f, 0f),
                new SpriteConfig(1f, 30f / 29f, 0f, 0f),
                new SpriteConfig(1f, 34f / 40f, 0f, 0f),
                new SpriteConfig(1f, 32f / 36f, 0f, 0f),
                new SpriteConfig(1f, 30f / 32f, 0f, 0f),
                new SpriteConfig(1f, 22f / 24f, 0f, 0f),
                new SpriteConfig(1f, 27f / 28f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 20f / 22f, 0f, 0f),
                new SpriteConfig(1f, 25f / 28f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 22f / 21f, 0f, 0f),
                new SpriteConfig(1f, 23f / 22f, 0f, 0f),
                new SpriteConfig(1f, 18f / 21f, 0f, 0f),
                new SpriteConfig(1f, 19f / 23f, 0f, 0f),
                new SpriteConfig(1f, 14f / 16f, 0f, 0f),
                new SpriteConfig(1f, 14f / 16f, 0f, 0f),
                new SpriteConfig(1f, 14f / 15f, 0f, 0f),
                new SpriteConfig(1f, 13f / 14f, 0f, 0f),
                new SpriteConfig(1f, 14f / 16f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 15f / 14f, 0f, 0f),
                new SpriteConfig(1f, 13f / 12f, 0f, 0f),
                new SpriteConfig(1f, 14f / 15f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f)
        ),


        CRYSTAL("crystal/", 1, 1,
                new SpriteConfig(1f, 49f / 37f, 0f, 0f),
                new SpriteConfig(1f, 43f / 46f, 0f, 0f),
                new SpriteConfig(1f, 48f / 46f, 0f, 0f),
                new SpriteConfig(1f, 40f / 37f, 0f, 0f),
                new SpriteConfig(1f, 45f / 48f, 0f, 0f),
                new SpriteConfig(1f, 48f / 40f, 0f, 0f),
                new SpriteConfig(1f, 43f / 42f, 0f, 0f),
                new SpriteConfig(1f, 49f / 54f, 0f, 0f),
                new SpriteConfig(1f, 57f / 48f, 0f, 0f),
                new SpriteConfig(1f, 47f / 49f, 0f, 0f),
                new SpriteConfig(1f, 38f / 29f, 0f, 0f),
                new SpriteConfig(1f, 30f / 33f, 0f, 0f),
                new SpriteConfig(1f, 35f / 37f, 0f, 0f),
                new SpriteConfig(1f, 31f / 30f, 0f, 0f),
                new SpriteConfig(1f, 37f / 38f, 0f, 0f),
                new SpriteConfig(1f, 39f / 33f, 0f, 0f),
                new SpriteConfig(1f, 37f / 38f, 0f, 0f),
                new SpriteConfig(1f, 34f / 39f, 0f, 0f),
                new SpriteConfig(1f, 39f / 34f, 0f, 0f),
                new SpriteConfig(1f, 37f / 40f, 0f, 0f),
                new SpriteConfig(1f, 26f / 18f, 0f, 0f),
                new SpriteConfig(1f, 21f / 23f, 0f, 0f),
                new SpriteConfig(1f, 24f / 26f, 0f, 0f),
                new SpriteConfig(1f, 19f / 17f, 0f, 0f),
                new SpriteConfig(1f, 22f / 28f, 0f, 0f),
                new SpriteConfig(1f, 27f / 21f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 21f / 22f, 0f, 0f),
                new SpriteConfig(1f, 29f / 23f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 14f / 10f, 0f, 0f),
                new SpriteConfig(1f, 12f / 13f, 0f, 0f),
                new SpriteConfig(1f, 13f / 12f, 0f, 0f),
                new SpriteConfig(1f, 12f / 11f, 0f, 0f),
                new SpriteConfig(1f, 14f / 12f, 0f, 0f),
                new SpriteConfig(1f, 14f / 13f, 0f, 0f),
                new SpriteConfig(1f, 14f / 10f, 0f, 0f),
                new SpriteConfig(1f, 11f / 12f, 0f, 0f),
                new SpriteConfig(1f, 14f / 10f, 0f, 0f),
                new SpriteConfig(1f, 14f / 13f, 0f, 0f),
                new SpriteConfig(52f / 55f, 1f, 0f, 0f),
                new SpriteConfig(1f, 63f / 77f, 0f, 0f),
                new SpriteConfig(1f, 52f / 44f, 0f, 0f),
                new SpriteConfig(1f, 31f / 22f, 0f, 0f)
        ),

        CRYSTAL2X1("crystal2x1/", 2, 1,
                new SpriteConfig(2f, 92f / 57f, 0f, 0f),
                new SpriteConfig(2f, 36f / 31f, 0f, 0f)
        ),

        IGLOO("igloo/", 2, 2,
                new SpriteConfig(2f, 2f, 0f, 0f),
                new SpriteConfig(2f, 54f / 35f, 0f, 0f),
                new SpriteConfig(2f, 54f / 32f, 0f, 0f),
                new SpriteConfig(2f, 54f / 35f, 0f, 0f)
        ),

        MOUNTAIN("mountain/", 2, 1,
                new SpriteConfig(2f, 52f / 56f, 0f, 0f),
                new SpriteConfig(2f, 56f / 60f, 0f, 0f),
                new SpriteConfig(2f, 80f / 68f, 0f, 0f)

        ),

        ROCK("rock/", 1, 1,
                new SpriteConfig(1f, 58f / 46f, 0f, 0f),
                new SpriteConfig(1f, 55f / 53f, 0f, 0f),
                new SpriteConfig(1f, 58f / 50f, 0f, 0f),
                new SpriteConfig(1f, 50f / 52f, 0f, 0f),
                new SpriteConfig(1f, 62f / 53f, 0f, 0f),
                new SpriteConfig(1f, 54f / 53f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 56f / 61f, 0f, 0f),
                new SpriteConfig(1f, 43f / 31f, 0f, 0f),
                new SpriteConfig(1f, 42f / 43f, 0f, 0f),
                new SpriteConfig(1f, 46f / 44f, 0f, 0f),
                new SpriteConfig(1f, 38f / 42f, 0f, 0f),
                new SpriteConfig(1f, 52f / 39f, 0f, 0f),
                new SpriteConfig(1f, 42f / 41f, 0f, 0f),
                new SpriteConfig(1f, 41f / 38f, 0f, 0f),
                new SpriteConfig(1f, 48f / 49f, 0f, 0f),
                new SpriteConfig(1f, 31f / 26f, 0f, 0f),
                new SpriteConfig(1f, 30f / 28f, 0f, 0f),
                new SpriteConfig(1f, 30f / 29f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 31f / 28f, 0f, 0f),
                new SpriteConfig(1f, 31f / 30f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 28f / 30f, 0f, 0f),
                new SpriteConfig(1f, 22f / 16f, 0f, 0f),
                new SpriteConfig(1f, 20f / 15f, 0f, 0f),
                new SpriteConfig(1f, 22f / 20f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 25f / 20f, 0f, 0f),
                new SpriteConfig(1f, 25f / 22f, 0f, 0f),
                new SpriteConfig(1f, 16f / 13f, 0f, 0f),
                new SpriteConfig(1f, 29f / 30f, 0f, 0f),
                new SpriteConfig(1f, 15f / 13f, 0f, 0f),
                new SpriteConfig(1f, 13f / 10f, 0f, 0f),
                new SpriteConfig(1f, 15f / 12f, 0f, 0f),
                new SpriteConfig(1f, 14f / 15f, 0f, 0f),
                new SpriteConfig(1f, 15f / 13f, 0f, 0f),
                new SpriteConfig(1f, 14f / 12f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 1f, 0f, 0f),
                new SpriteConfig(1f, 47f / 39f, 0f, 0f),
                new SpriteConfig(1f, 37f / 34f, 0f, 0f),
                new SpriteConfig(1f, 31f / 38f, 0f, 0f)
        ),

        ROCK2X1("rock2x1/", 2, 1,
                new SpriteConfig(2f, 56f / 49f, 0f, 0f),
                new SpriteConfig(2f, 70f / 53f, 0f, 0f),
                new SpriteConfig(2f, 54f / 40f, 0f, 0f),
                new SpriteConfig(2f, 20f / 27f, 0f, 0f),
                new SpriteConfig(2f, 66f / 44f, 0f, 0f),
                new SpriteConfig(2f, 54f / 41f, 0f, 0f),
                new SpriteConfig(2f, 76f / 51f, 0f, 0f),
                new SpriteConfig(2f, 46f / 38f, 0f, 0f),
                new SpriteConfig(2f, 50f / 40f, 0f, 0f),
                new SpriteConfig(2f, 24f / 23f, 0f, 0f)
        );

        private final String folderName;
        private final int width;
        private final int length;
        private final Type.SpriteConfig[] configs;

        Type(String folderName, int width, int length, Type.SpriteConfig... configs) {
            this.folderName = folderName;
            this.width = width;
            this.length = length;
            this.configs = configs;
        }

        public int getWidth() {
            return width;
        }

        public int getLength() {
            return length;
        }

    /**
     * Rendering parameters of one sprite variant.
     * <p>
     * The anchor is the offset of the sprite
     * relative to the main cell of the obstacle, used to align the picture with the grid.
     *
     * Paramètres d'affichage d'une variante de sprite.
         * <p>
         * L'ancre est le décalage du sprite
         * par rapport à la cellule principale de l'obstacle, utilisée pour aligner l'image sur la grille.
     */
        private static final class SpriteConfig {
            private final float width;
            private final float height;
            private final float anchorX;
            private final float anchorY;


            private SpriteConfig(float width, float height, float anchorX, float anchorY) {
                this.width = width;
                this.height = height;
                this.anchorX = anchorX;
                this.anchorY = anchorY;
            }
        }
    }

}
