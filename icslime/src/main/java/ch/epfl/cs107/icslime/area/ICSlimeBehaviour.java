package ch.epfl.cs107.icslime.area;

import ch.epfl.cs107.icslime.actor.FragmentedActor;
import ch.epfl.cs107.icslime.actor.Monster;
import ch.epfl.cs107.icslime.actor.SoftBody;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.AreaBehavior;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Window;

/**
 * 
 * Unique behaviour to areas inside this game. Used as the behaviour
 * of choice when initialising areas. Contains notably custom cells
 * with a custom canEnter() implementation.
 */
public class ICSlimeBehaviour extends AreaBehavior {
    public ICSlimeBehaviour(Window window, String name) {
        super(window, name);
        int width = getWidth(), height = getHeight();
        for (int y = 0; y < height; y++)
            for (int x = 0; x < width; x++) {
                ICSlimeCellType type = ICSlimeCellType.toType(getRGB(height - 1 - y, x));
                setCell(x, y, new ICSlimeCell(x, y, type));
            }
    }

    public ICSlimeBehaviour(Window window, String name, ICSlimeCellType[][] cellTypes) {
        super(null, cellTypes.length, cellTypes[0].length);
        if (cellTypes.length == 0 || cellTypes[0].length == 0) throw new IllegalArgumentException("Grille vide");
        for (ICSlimeCellType[] column : cellTypes) {
            if (column == null || column.length != cellTypes[0].length) throw new IllegalArgumentException("Grille non rectangulaire");
        }
        for (int x = 0; x < cellTypes.length; x++)
            for (int y = 0; y < cellTypes[x].length; y++)
                setCell(x, y, new ICSlimeCell(x, y, cellTypes[x][y]));
    }

    public void registerCellActors(ch.epfl.cs107.play.areagame.area.Area area) {
        for (int x = 0; x < getWidth(); x++)
            for (int y = 0; y < getHeight(); y++)
                area.registerActor(new Tile(area, (ICSlimeCell) getCell(x, y)));
    }

    /**
     * Cells specific to this game. Specifies custom canEnter().
     * 
     */
    public class ICSlimeCell extends Cell {
        private final ICSlimeCellType type;
        private int mask;
        public ICSlimeCell(int x, int y, ICSlimeCellType type) {
            super(x, y);
            this.type = type;
        }
        @Override protected boolean canLeave(Interactable entity) { return true; }
        @Override protected boolean canEnter(Interactable entity) {

            // make an exception for tiles (decorative tiles)
            if (entity instanceof Tile) return true;

            if (!type.isWalkable) return false;
            for (Interactable occupant : entities) {
                if (occupant.takeCellSpace() && entity.takeCellSpace()) {
                    if ((entity instanceof SoftBody && occupant instanceof FragmentedActor)
                            || (entity instanceof FragmentedActor && occupant instanceof SoftBody)
                            || (entity instanceof Monster && occupant instanceof SoftBody)
                            || (entity instanceof SoftBody && occupant instanceof Monster)
                            || (entity instanceof SoftBody && occupant instanceof SoftBody)) continue;
                    return false;
                }
            }
            return true;
        }
        @Override public boolean isCellInteractable() { return true; }
        @Override public boolean isViewInteractable() { return false; }
        @Override public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
            if (v instanceof ch.epfl.cs107.icslime.handler.ICSlimeInteractionHandler)
                ((ch.epfl.cs107.icslime.handler.ICSlimeInteractionHandler)v).interactWith(this, isCellInteraction);
        }
        public DiscreteCoordinates getCoordinates() { return coordinates; }
        public boolean isSolid() { return type.isSolid; }
        public ICSlimeCellType getType() { return type; }
        public int getMask() { return mask; }
        public void setMask(int mask) { this.mask = mask; }
    }

    public enum ICSlimeCellType {
        NONE(0, false, false, ""),
        GROUND(0xFF000000, true, true, ""),
        WALL(-14112955, false, false, ""),
        HOLE(0xFFFF0000, true, true, ""),
        DESERT(0xFFD1851E, true, true, "desert"),
        WASTE(0xFFA7ACBA, true, true, "waste"),
        GROVE(0xFF427F3A, true, true, "grove"),
        ICE(0xFF9BF0FC, false, false, "ice"),
        MAGMA(0xFFD01946, false, false, "magma"),
        MEADOW(0xFF80A53E, true, true, "meadow"),
        PLAIN(0xFF8A961E, true, true, "plain"),
        SNOW(0xFFCAE6F4, true, true, "snow"),
        PARADISE(0xFFB9E8C8, true, true, "snow"),
        WATER(0xFF62ABD4, false, false, "water"),
        NULL(0, false, false, "");
        final int rgb;
        final boolean isWalkable;
        final boolean isSolid;
        final String folder;
        ICSlimeCellType(int rgb, boolean walkable, boolean solid, String folder) {
            this.rgb = rgb; this.isWalkable = walkable; this.isSolid = solid; this.folder = folder;
        }
        public String getFolder() { return folder; }
        public static ICSlimeCellType toType(int rgb) {
            for (ICSlimeCellType type : values()) if (type.rgb == rgb) return type;
            return NULL;
        }
    }
}