package ch.epfl.cs107.icslime.actor.collectable;

import java.util.Collections;
import java.util.List;

import ch.epfl.cs107.icslime.actor.ICSlimePlayer;
import ch.epfl.cs107.play.areagame.actor.CollectableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

/**
 * An abstract class representing a generic collectable entity, which
 * provides useful default behaviours. Used by {@link Fragment} and {@link Coin}.
 * 
 */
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

    /**
     * Overridden to run `.collect()` on self if the interactor is a player.
     * 
     * @see ch.epfl.cs107.play.areagame.actor.Interactable#acceptInteraction(ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor, boolean)
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        // if it's a player...
        if (v instanceof ICSlimePlayer) {
            // let them collect the coin.
            this.collect();
        }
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
    public boolean takeCellSpace() {
        return false;
    }

    @Override
    public void collect() {
        // TODO Auto-generated method stub
        super.collect();
        this.remove();
    }

}