package ch.epfl.cs107.icslime.handler;

import ch.epfl.cs107.icslime.actor.FragmentType;
import ch.epfl.cs107.play.engine.actor.Graphics;
import ch.epfl.cs107.play.engine.actor.ImageGraphics;
import ch.epfl.cs107.play.io.ResourcePath;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.math.shape.Polygon;
import ch.epfl.cs107.play.window.Canvas;

import java.awt.*;
import java.util.List;
import java.util.NoSuchElementException;

import static java.lang.Math.sqrt;
/**
 * Graphical information on the player's status:
 * <ul>
 *   <li>the fragments collected by the player, as one row of icons per
 *   {@link FragmentType} (red, blue and green) in the top-left corner of the
 *   screen. When there are too many icons, the spacing between them is reduced
 *   so that the row never overflows the screen;</li>
 *   <li>a gold bar in the bottom-right corner which reflects the player's wealth.
 *   </li>
 * </ul>
 *
 * <p>The HUD is drawn at a high depth so that it always appears above the other
 * graphics, and its size adapts to the aspect ratio of the canvas.</p>
 *
 * Pour des motifs pédagogique le commentaire est aussi donné en français:
 *
 * Informations graphiques sur l'état du joueur:
 * <ul>
 *   <li>fragments collectés par le joueur, sous la forme d'une rangée d'icônes
 *   par {@link FragmentType} (rouge, bleu et vert) dans le coin supérieur gauche de
 *   l'écran. Lorsqu'il y a trop d'icônes, l'espacement entre elles est réduit afin
 *   que la rangée ne déborde jamais de l'écran ;</li>
 *   <li>une barre de richesse qui reflète le nombre de pièces accumulées.</li>
 * </ul>
 *
 * <p>Le HUD est dessiné avec une profondeur élevée pour apparaître toujours
 * au-dessus des autres éléments graphiques, sa taille s'adapte au rapport
 * largeur/hauteur du canevas.</p>
 */

public final class ICSlimePlayerHUD implements Graphics {
    private final static int GRAPHIC_DEPTH = 2000;
    private final static int FRAGMENT_ICON_SOURCE_X = 768;
    private final static int FRAGMENT_ICON_SOURCE_Y = 0;
    private final static int FRAGMENT_ICON_SIZE = 128;
    private final static int FRAGMENT_ICON_DISPLAY_DIVISOR = 10;
    private final static int FRAGMENT_ICON_SPACING_DIVISOR = 20;
    private final static double RED_FRAGMENT_ROW_Y = 19d / 20d;
    private final static double BLUE_FRAGMENT_ROW_Y = 18d / 20d;
    private final static double GREEN_FRAGMENT_ROW_Y = 17d / 20d;
    private final static double HUD_BASE_HORIZONTAL_OFFSET = 40d;
    private final static double HUD_BOTTOM_OFFSET = 80d;
    private final static int HUD_BAR_DIVISOR = 4;
    private final static int HUD_BAR_HEIGHT_MULTIPLIER = 2;
    private final static int HUD_BAR_WIDTH_MULTIPLIER = 1;
    private final static int HUD_BAR_HEIGHT_DIVISOR = 100;
    private final static float BAR_BORDER_THICKNESS = .1f;
    private final static float BAR_FILL_THICKNESS = 0.5f;
    /* TODO: Enlever ce commentaire un fois que ICSlimePlayer est implémenté
    private final ICSlimePlayer player;

    public ICSlimePlayerHUD(ICSlimePlayer player) {
        this.player = player;
    }
     */

    @Override
    public void draw(Canvas canvas) {
        /* TODO: Enlever ce commentaire un fois que player.getMoney() et MAX_MONEY sont implémentés
        double width = canvas.getTransform().getX().getX();
        double height = canvas.getTransform().getY().getY();
        double ratio = canvas.getWidth() / (double) canvas.getHeight();
        if (ratio > 1) height = width / ratio;
        else width = height * ratio;
        Vector hudAnchor = canvas.getTransform().getOrigin().sub(new Vector(width / 2, height / 2));

        drawFragment(FragmentType.RED, width, height, hudAnchor, canvas);
        drawFragment(FragmentType.BLUE, width, height, hudAnchor, canvas);
        drawFragment(FragmentType.GREEN, width, height, hudAnchor, canvas);

        float rectangleHeight = HUD_BAR_HEIGHT_MULTIPLIER * (float) sqrt(height * width) / HUD_BAR_HEIGHT_DIVISOR;
        float rectangleWidth = HUD_BAR_WIDTH_MULTIPLIER * (float) sqrt(height * width) / HUD_BAR_DIVISOR;

        float goldWidth = rectangleWidth * (float) player.getMoney() / ICSlimePlayer.MAX_MONEY;

        double dx = hudAnchor.x + width - rectangleWidth - width / HUD_BOTTOM_OFFSET;
        double dy = hudAnchor.y + height / HUD_BOTTOM_OFFSET;

        canvas.drawShape(new Polygon(List.of(
                new Vector(0, 0),
                new Vector(rectangleWidth, 0),
                new Vector(rectangleWidth, rectangleHeight),
                new Vector(0, rectangleHeight)
        )), Transform.I.translated(dx, dy), Color.GRAY, Color.BLACK, BAR_BORDER_THICKNESS, 1, GRAPHIC_DEPTH);

        float startX = rectangleWidth - goldWidth;

        canvas.drawShape(new Polygon(List.of(
                new Vector(startX, 0),
                new Vector(rectangleWidth, 0),
                new Vector(rectangleWidth, rectangleHeight),
                new Vector(startX, rectangleHeight)
        )), Transform.I.translated(dx, dy), Color.YELLOW, null, 0, BAR_FILL_THICKNESS, GRAPHIC_DEPTH);
         */
    }

    private void drawFragment(FragmentType type, double width, double height,
                              Vector hudAnchor, Canvas canvas) {
        /* TODO: Enlever ce commentaire un fois que player.getFragmentsCount est implémenté
        double fragmentRawY;
        var fragmentFileName = "icslime/fragment/" + switch (type) {
            case RED -> {
                fragmentRawY = RED_FRAGMENT_ROW_Y;
                yield "red";
            }
            case BLUE -> {
                fragmentRawY = BLUE_FRAGMENT_ROW_Y;
                yield "blue";
            }
            case GREEN -> {
                fragmentRawY = GREEN_FRAGMENT_ROW_Y;
                yield "green";
            }
            default -> throw new NoSuchElementException();
        };
        double dw = width / HUD_BASE_HORIZONTAL_OFFSET;
        double dh = 0;
        int count = player.getFragmentsCount(type);
        double spacing = Math.min(width / FRAGMENT_ICON_SPACING_DIVISOR,
                (width - width / FRAGMENT_ICON_DISPLAY_DIVISOR) / Math.max(1, count));
        for (int f = 0; f < count; ++f) {
            ImageGraphics image = new ImageGraphics(ResourcePath.getSprite(fragmentFileName),
                    width / FRAGMENT_ICON_DISPLAY_DIVISOR, height / FRAGMENT_ICON_DISPLAY_DIVISOR,
                    new RegionOfInterest(FRAGMENT_ICON_SOURCE_X, FRAGMENT_ICON_SOURCE_Y, FRAGMENT_ICON_SIZE, FRAGMENT_ICON_SIZE),
                    hudAnchor.add(new Vector(f * spacing - dw, fragmentRawY * height + dh)), 1, GRAPHIC_DEPTH);
            image.draw(canvas);
        }
         */

    }
}
