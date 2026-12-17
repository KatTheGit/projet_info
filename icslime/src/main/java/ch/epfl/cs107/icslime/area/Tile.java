package ch.epfl.cs107.icslime.area;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

/** Représentation graphique d'une cellule de la grille. */
public final class Tile extends AreaEntity {
    private final Sprite sprite;
    public Tile(Area area, ICSlimeBehaviour.ICSlimeCell cell) {
        super(area, Orientation.DOWN, new DiscreteCoordinates(cell.getCoordinates().x, cell.getCoordinates().y));
        String folder = cell.getType().getFolder();
        String path = folder.isEmpty() ? "icslime/tile/plain/" : "icslime/tile/" + folder + "/";
        sprite = new Sprite(path + cell.getMask(), 1.1f, 1.1f, this);
    }
    @Override public void draw(Canvas canvas) { sprite.draw(canvas); }
    @Override public java.util.List<DiscreteCoordinates> getCurrentCells() { return java.util.Collections.singletonList(getCurrentMainCellCoordinates()); }
    @Override public boolean takeCellSpace() { return false; }
    @Override public boolean isCellInteractable() { return false; }
    @Override public boolean isViewInteractable() { return false; }
    @Override public void acceptInteraction(ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor v, boolean cell) {}
}
