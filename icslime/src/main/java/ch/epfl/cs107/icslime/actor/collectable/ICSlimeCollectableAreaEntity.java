package ch.epfl.cs107.icslime.actor.collectable;

import java.util.Collections;
import java.util.List;

import ch.epfl.cs107.play.areagame.actor.CollectableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

public abstract class ICSlimeCollectableAreaEntity extends CollectableAreaEntity {

    // Many constructors
    public ICSlimeCollectableAreaEntity(Area area, DiscreteCoordinates position) {
        this(area, Orientation.DOWN, position, false);
    }
    public ICSlimeCollectableAreaEntity(Area area, Orientation orientation, DiscreteCoordinates position) {
        this(area, orientation, position, false);
    }
    public ICSlimeCollectableAreaEntity(Area area, Orientation orientation, DiscreteCoordinates position, boolean isCollected) {
        super(area, orientation, position, isCollected);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
    }

    @Override
    public boolean isCellInteractable() {
        return true;
    }
    @Override
    public boolean isViewInteractable() {
        return false;
    }

    // removes self
    void remove() {
        this.getOwnerArea().unregisterActor(this);
    }

    @Override
    public void collect() {
        super.collect();
        this.remove();
    }
    @Override
    public boolean takeCellSpace() {
        return false;
    }

}