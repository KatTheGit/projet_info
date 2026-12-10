package ch.epfl.cs107.icslime.area;

import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;

/**
 * Code fourni
 */
public class ICSlimeBehaviorGraphicUtility {

    /**
     * Computes a binary mask (0 to 15) for each cell of the map.
     * <p>
     * How it works:
     * 1. We iterate over the 4 orientations (UP, RIGHT, DOWN, LEFT).
     * 2. For each orientation, we check the neighboring cells to determine whether a bit should be set to 1 or 0.
     * 3. We shift the mask left by 1 bit (`mask << 1`) and add the computed bit (`| bit`).
     * 4. The result is a number between 0 and 15, used as an index to load the right border texture.
     *
     *
     * Calcule un masque binaire (0 à 15) pour chaque cellule de la carte.
     * <p>
     * Principe :
     * 1. On parcourt les 4 orientations (UP, RIGHT, DOWN, LEFT).
     * 2. À chaque orientation, on teste les cases voisines pour déterminer si un bit doit être mis à 1 ou 0.
     * 3. On décale le masque vers la gauche de 1 bit (`mask << 1`) et on ajoute le bit calculé (`| bit`).
     * 4. Le résultat est un nombre entre 0 et 15 servant d'index pour charger la bonne texture de bordure.
     */

    /*    ================================ TODO: Supprimer cette ligne en temps voulu ================================
    static void setMasks(ICSlimeBehavior.Cell[][] cells, double width, double height) {
        for (int x = 0; x < width; ++x) {
            for (int y = 0; y < height; ++y) {
                ICSlimeBehavior.ICSlimeCell cell = (ICSlimeBehavior.ICSlimeCell) cells[x][y];
                int mask = 0;
                // On parcourt les 4 orientations dans l'ordre
                for (Orientation orientation : Orientation.values()) {

                    if (cell.isSolid()) {
                        Vector o = orientation.toVector();
                        int dx = x + (int) o.getX();
                        int dy = y + (int) o.getY();

                        // Une cellule solide veut savoir si sa voisine directe est du VIDE ou HORS-MAP.
                        // Si la voisine est hors-limites OU n'est pas solide, il y a une bordure/un vide.
                        // bit = 1 (MASK_BIT_SET) s'il y a du vide, sinon 0 (INITIAL_MASK).
                        boolean bit = isOutside(dx, dy, width, height)
                                || !((ICSlimeBehavior.ICSlimeCell) cells[dx][dy]).isSolid();

                        mask = (mask << 1) | (bit ? 1 : 0);

                    } else {
                        // pour le sol
                        Vector d1 = orientation.toVector();
                        Vector d2 = orientation.hisRight().toVector();
                        Vector d3 = d1.add(d2);

                        // Coordonnées de la voisine direct (d1)
                        int dx1 = x + (int) d1.getX();
                        int dy1 = y + (int) d1.getY();

                        // Coordonnées de la voisine droite (d2)
                        int dx2 = x + (int) d2.getX();
                        int dy2 = y + (int) d2.getY();

                        // Coordonnées de la case diagonale (d3)
                        int dx3 = x + (int) d3.getX();
                        int dy3 = y + (int) d3.getY();

                        // Si l'une de ces 3 cases est un obstacle solide ou hors-carte,
                        // une cellule non-solide doit afficher une ombre de coin ou de bord
                        boolean bit = isOutside(dx1, dy1, width, height)
                                || ((ICSlimeBehavior.ICSlimeCell) cells[dx1][dy1]).isSolid()
                                || isOutside(dx2, dy2, width, height)
                                || ((ICSlimeBehavior.ICSlimeCell) cells[dx2][dy2]).isSolid()
                                || isOutside(dx3, dy3, width, height)
                                || ((ICSlimeBehavior.ICSlimeCell) cells[dx3][dy3]).isSolid();

                        // Accumulation binaire du bit pour cette orientation dans le masque 4-bits
                        mask = (mask << 1) | (bit ? 1 : 0);
                    }
                }

                // On enregistre le masque final dans l'objet cellule
                cell.setMask(mask);

            }
        }
    }
================================ TODO :Supprimer cette ligne en temps voulu ================================ */
    /**
     * True if the position (x,y) is outside the rectangle (0,0) - (width,height). False otherwise
     */
    private static boolean isOutside(int x, int y, double width, double height) {
        return x < 0 || x >= width || y < 0 || y >= height;
    }
}
