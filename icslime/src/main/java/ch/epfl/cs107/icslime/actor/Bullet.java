package ch.epfl.cs107.icslime.actor;

import java.util.Collections;
import java.util.List;

import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

/**
 * 
 * An abstract class used to represent bullets/projectiles. Has default behaviour of a bullet,
 * making it linearly move in the direction of its orientation.
 * 
 * Used by {@link FragmentBullet}.
 */
public abstract class Bullet extends ICSlimeActor implements SoftBody {

    public Bullet(Area area, Orientation orientation, DiscreteCoordinates coordinates) {
        super(area, orientation, coordinates);
    }

    @Override
    public boolean takeCellSpace() {
        return true;
    }
    @Override
    public boolean isCellInteractable() {
        return true;
    }
    @Override
    public boolean isViewInteractable() {
        return true;
    }
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {

    }
    @Override
    public boolean wantsCellInteraction() {
        return false;
    }
    @Override
    public boolean wantsViewInteraction() {
        return false;
    }
    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        
    }

    /**
     * Overridden to apply bullet's movement.
     * 
     * @see ch.epfl.cs107.play.areagame.actor.MovableAreaEntity#update(float)
     */
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        // If it's not moving:
        if (!this.isDisplacementOccurs()) {
            // make it move.
            boolean moveSuccessful = this.move(getMoveFrames());
            // if it can't move, TERMINATE IT.
            if (!moveSuccessful) {
                this.stopAftermath();
            }
        }
    }

    /**
     * 
     * @return (int) movement frames used for the movement of the bullet
     */
    protected int getMoveFrames() {
        return 8;
    }

    /**
     * Called when the bullet is stupped.
     * 
     * Function meant to be overridden. By default,
     * just removes the bullet.
     */
    protected void stopAftermath() {
        this.remove();
    }
}
