package ch.epfl.cs107.icslime.area;

import ch.epfl.cs107.play.areagame.area.AreaBehavior;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;

/** Calcule les masques de bordure des cellules (valeurs de 0 à 15). */
public final class ICSlimeBehaviorGraphicUtility {
    private ICSlimeBehaviorGraphicUtility() {}
    public static void setMasks(AreaBehavior.Cell[][] cells, int width, int height) {
        for (int x = 0; x < width; x++) for (int y = 0; y < height; y++) {
            ICSlimeBehaviour.ICSlimeCell cell = (ICSlimeBehaviour.ICSlimeCell) cells[x][y];
            int mask = 0;
            for (Orientation orientation : Orientation.values()) {
                Vector f = orientation.toVector();
                boolean border;
                if (cell.isSolid()) {
                    int nx=x+(int) Math.round(f.getX()), ny=y+(int) Math.round(f.getY());
                    border=outside(nx,ny,width,height) || !((ICSlimeBehaviour.ICSlimeCell)cells[nx][ny]).isSolid();
                } else {
                    Vector r=orientation.hisRight().toVector();
                    int x1=x+(int) Math.round(f.getX()), y1=y+(int) Math.round(f.getY());
                    int x2=x+(int) Math.round(r.getX()), y2=y+(int) Math.round(r.getY());
                    int x3=x1+(int) Math.round(r.getX()), y3=y1+(int) Math.round(r.getY());
                    border=solidOrOutside(cells,x1,y1,width,height) || solidOrOutside(cells,x2,y2,width,height) || solidOrOutside(cells,x3,y3,width,height);
                }
                mask=(mask<<1)|(border?1:0);
            }
            cell.setMask(mask);
        }
    }
    private static boolean solidOrOutside(AreaBehavior.Cell[][] cells,int x,int y,int w,int h) {
        return outside(x,y,w,h) || ((ICSlimeBehaviour.ICSlimeCell)cells[x][y]).isSolid();
    }
    private static boolean outside(int x,int y,int w,int h) { return x<0 || y<0 || x>=w || y>=h; }
}
