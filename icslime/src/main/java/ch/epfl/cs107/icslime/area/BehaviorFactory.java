package ch.epfl.cs107.icslime.area;
import ch.epfl.cs107.icslime.area.ICSlimeBehaviour.ICSlimeCellType;
import ch.epfl.cs107.play.window.Window;

/** Fabrique de comportements de grille procédurale. */
public final class BehaviorFactory implements GenerationMode {
    private final ICSlimeCellType[][] cellTypes;
    private BehaviorFactory(ICSlimeCellType[][] cellTypes) { this.cellTypes = cellTypes; }

    public static BehaviorFactory Diamond(ICSlimeCellType fluid, ICSlimeCellType solid, int width, int height) {
        if (width <= 0 || height <= 0) throw new IllegalArgumentException("Dimensions invalides");
        ICSlimeCellType[][] types = new ICSlimeCellType[width][height];
        int cx = (width - 1) / 2, cy = (height - 1) / 2;
        int radius = Math.min(width, height) / 2;
        for (int x = 0; x < width; x++)
            for (int y = 0; y < height; y++)
                types[x][y] = Math.abs(x-cx) + Math.abs(y-cy) <= radius ? solid : fluid;
        return new BehaviorFactory(types);
    }

    @Override public ICSlimeBehaviour buildBehavior(Window window, String areaTitle) {
        return new ICSlimeBehaviour(window, areaTitle, cellTypes);
    }
}
