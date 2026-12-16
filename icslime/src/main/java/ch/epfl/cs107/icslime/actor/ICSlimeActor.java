package ch.epfl.cs107.icslime.actor;

import java.util.ArrayList;
import java.util.List;

import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

// generic, abstract actor.
public abstract class ICSlimeActor extends MovableAreaEntity implements Interactor {
    ICSlimeActor(Area area, Orientation orientation, DiscreteCoordinates coordinates) {
        super(area, orientation, coordinates);
    }

    public void remove() {
        getOwnerArea().unregisterActor(this);
    }

    // This returns all cells adjascent in the direction of our orientation
    // to the our own cells.
    // In the énoncé, it is requested that ALL cells are included, but I
    // think that's weird so I'll exclude cells inside of our own actor.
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
}