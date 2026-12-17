package ch.epfl.cs107.icslime.actor;

import java.util.ArrayList;
import java.util.List;

import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;

/**
 * An abstract class representing a generic actor for our game.
 * This actor supports sizes larger than (1, 1) and exposes functions regarding its cells
 * for the convenience of subclasses like {@link Monster} and {@link ICSlimePlayer}.
 */
public abstract class ICSlimeActor extends MovableAreaEntity implements Interactor {

    protected int currentWidth;
    protected int currentHeight;

    ICSlimeActor(Area area, Orientation orientation, DiscreteCoordinates coordinates) {
        this(area, orientation, coordinates, 1, 1);
    }
    ICSlimeActor(Area area, Orientation orientation, DiscreteCoordinates coordinates, int width, int height) {
        super(area, orientation, coordinates);
        this.currentHeight = height;
        this.currentWidth = width;
    }

    /**
     * Unregisters this actor from its area.
     */
    public void remove() {
        getOwnerArea().unregisterActor(this);
    }

    /**
     * Overridden to return all cells adjascent to our character in the direction
     * of its orientation.
     * 
     * @see ch.epfl.cs107.play.areagame.actor.Interactor#getFieldOfViewCells()
     */
    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        List<DiscreteCoordinates> cellsInFOV = new ArrayList<DiscreteCoordinates>();
        for (DiscreteCoordinates cellPosition : this.getCurrentCells()) {
            // Avoid placing duplicates. I don't know how this could happen, but the
            // énoncé requests it.
            DiscreteCoordinates adjascentCell = cellPosition.jump(getOrientation().toVector());
            if (!cellsInFOV.contains(adjascentCell)
             && !this.getCurrentCells().contains(adjascentCell)) {
                cellsInFOV.add(adjascentCell);
            }
        }
        return cellsInFOV;
    }
    /**
     * Overridden to adequately return all cells of this actor whose size may be
     * more than (1,1)
     * 
     * @see ch.epfl.cs107.play.areagame.actor.Interactable#getCurrentCells()
     */
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        List<DiscreteCoordinates> currentCells = new ArrayList<DiscreteCoordinates>();
        for (int x = 0; x < currentWidth; x++) {
            for (int y = 0; y < currentHeight; y++) {
                currentCells.add(getCurrentMainCellCoordinates().jump(new Vector(x, y)));
            }
        }
        return currentCells;
    }
    /**
     * 
     * @return (int) current width of the actor.
     */
    public int getCurrentWidth() {
        return this.currentWidth;
    }
    /**
     * 
     * @return (int) current height of the actor.
     */
    public int getCurrentHeight() {
        return this.currentHeight;
    }
}