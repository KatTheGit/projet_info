package ch.epfl.cs107.icslime.actor;
import java.util.*;
import ch.epfl.cs107.icslime.handler.ICSlimeInteractionHandler;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

/** Plaque logique activée lorsque des activateurs la recouvrent entièrement. */
public final class PressurePlate extends AreaEntity implements Logic {
    private final int width, height;
    private final boolean slimeOnly;
    private final Set<Interactable> activators = new HashSet<>();
    private final Sprite sprite;
    private boolean active;

    public PressurePlate(Area area, DiscreteCoordinates position, int width, int height, boolean slimeOnly) {
        super(area, Orientation.DOWN, position);
        if (width < 1 || height < 1) throw new IllegalArgumentException("Taille invalide");
        this.width=width; this.height=height; this.slimeOnly=slimeOnly;
        sprite = new Sprite(slimeOnly ? "icslime/slime_only_pressure_plate" : "icslime/pressure_plate",
                width, height, this, null, ch.epfl.cs107.play.math.Vector.ZERO, 1f, -1);
    }
    public boolean isSlimeOnly() { return slimeOnly; }
    public void addActivator(Interactable activator) {
        if (activator instanceof ICSlimePlayer || (!slimeOnly && activator instanceof ch.epfl.cs107.icslime.actor.obstacles.Block))
            activators.add(activator);
    }
    @Override public void update(float deltaTime) {
        activators.removeIf(a -> Collections.disjoint(getCurrentCells(), a.getCurrentCells()));
        Set<DiscreteCoordinates> uncovered = new HashSet<>(getCurrentCells());
        for (Interactable a : activators) uncovered.removeAll(a.getCurrentCells());
        active = uncovered.isEmpty();
    }
    @Override public boolean isOn() { return active; }
    @Override public boolean isOff() { return !active; }
    @Override public float getIntensity() { return active ? 1f : 0f; }
    @Override public float getIntensity(float time) { return getIntensity(); }
    @Override public List<DiscreteCoordinates> getCurrentCells() {
        List<DiscreteCoordinates> cells = new ArrayList<>();
        for(int x=0;x<width;x++) for(int y=0;y<height;y++) cells.add(getCurrentMainCellCoordinates().jump(x,y));
        return cells;
    }
    @Override public void draw(Canvas canvas) { sprite.draw(canvas); }
    @Override public boolean takeCellSpace() { return false; }
    @Override public boolean isCellInteractable() { return true; }
    @Override public boolean isViewInteractable() { return false; }
    @Override public void acceptInteraction(AreaInteractionVisitor visitor, boolean cell) {
        if (cell && visitor instanceof ICSlimeInteractionHandler)
            ((ICSlimeInteractionHandler)visitor).interactWith(this, true);
    }
}
