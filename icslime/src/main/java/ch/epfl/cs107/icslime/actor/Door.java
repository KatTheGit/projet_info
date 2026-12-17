package ch.epfl.cs107.icslime.actor;
import java.util.*;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

/** Porte traversable reliant deux aires du jeu. */
public abstract class Door extends AreaEntity {
    private final String destination;
    private final DiscreteCoordinates arrival;
    private final Logic signal;
    private final List<DiscreteCoordinates> additionalCells;
    public Door(Area area, DiscreteCoordinates position, String destination, DiscreteCoordinates arrival,
                Logic signal, List<DiscreteCoordinates> additionalCells) {
        super(area, Orientation.DOWN, position);
        this.destination=destination; this.arrival=arrival; this.signal=signal;
        this.additionalCells=new ArrayList<>(additionalCells);
    }
    public boolean isOpen() { return signal.isOn(); }
    public String getDestination() { return destination; }
    public DiscreteCoordinates getArrival() { return arrival; }
    @Override public List<DiscreteCoordinates> getCurrentCells() {
        List<DiscreteCoordinates> result=new ArrayList<>();
        result.add(getCurrentMainCellCoordinates()); result.addAll(additionalCells);
        return result;
    }
    @Override public boolean takeCellSpace() { return false; }
    @Override public boolean isCellInteractable() { return isOpen(); }
    @Override public boolean isViewInteractable() { return false; }
    @Override public void acceptInteraction(AreaInteractionVisitor visitor, boolean cell) {
        if (cell && isOpen() && visitor instanceof ICSlimePlayer player && canContain(player.getCurrentCells())) {
            player.interactWith(this, true);
        }
    }
    public boolean canContain(List<DiscreteCoordinates> cells) { return isOpen() && getCurrentCells().containsAll(cells); }
}
