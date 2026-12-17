package ch.epfl.cs107.icslime.area;

import ch.epfl.cs107.icslime.area.ICSlimeBehaviour.ICSlimeCellType;
import ch.epfl.cs107.play.window.Window;

/** Fabrique les grilles procédurales décrites dans l'annexe 7.6. */
public final class BehaviorFactory implements GenerationMode {
    private final ICSlimeCellType[][] cells;
    private BehaviorFactory(ICSlimeCellType[][] cells) { this.cells = cells; }

    /** Aire carrée (distance de Chebyshev), conformément à l'annexe 7.6.2. */
    public static BehaviorFactory square(ICSlimeCellType fluid, ICSlimeCellType solid, int width, int height) {
        int cx = (width - 1) / 2, cy = (height - 1) / 2;
        int sideLength = Math.min(width, height) / 2;
        return square(fluid, solid, width, height, cx, cy, sideLength);
    }
    public static BehaviorFactory square(ICSlimeCellType fluid, ICSlimeCellType solid,
                                         int width, int height, int cx, int cy, int sideLength) {
        if (width <= 0 || height <= 0 || sideLength < 0) throw new IllegalArgumentException("Dimensions invalides");
        ICSlimeCellType[][] grid = new ICSlimeCellType[width][height];
        for (int x=0; x<width; x++) for (int y=0; y<height; y++)
            grid[x][y] = Math.max(Math.abs(x-cx), Math.abs(y-cy)) <= sideLength/2.0 ? solid : fluid;
        return new BehaviorFactory(grid);
    }

    /** Aire en île 32×32 : union du disque central et des quatre disques de coin. */
    public static BehaviorFactory island(ICSlimeCellType fluid, ICSlimeCellType solid) {
        int width=32, height=32;
        int[][] centers={{15,15,14},{0,0,7},{0,31,7},{31,0,7},{31,31,7}};
        ICSlimeCellType[][] grid = new ICSlimeCellType[width][height];
        for (int x=0;x<width;x++) for(int y=0;y<height;y++) {
            boolean inside=false;
            for(int[] c:centers) if((x-c[0])*(x-c[0])+(y-c[1])*(y-c[1])<=c[2]*c[2]) { inside=true; break; }
            grid[x][y]=inside?solid:fluid;
        }
        return new BehaviorFactory(grid);
    }

    /** Ancienne fabrique en diamant conservée pour compatibilité. */
    public static BehaviorFactory Diamond(ICSlimeCellType fluid, ICSlimeCellType solid, int width, int height) {
        ICSlimeCellType[][] grid=new ICSlimeCellType[width][height];
        int cx=(width-1)/2, cy=(height-1)/2, radius=Math.min(width,height)/2;
        for(int x=0;x<width;x++) for(int y=0;y<height;y++)
            grid[x][y]=Math.abs(x-cx)+Math.abs(y-cy)<=radius?solid:fluid;
        return new BehaviorFactory(grid);
    }
    @Override public ICSlimeBehaviour buildBehavior(Window window, String title) {
        return new ICSlimeBehaviour(window, title, cells);
    }
}