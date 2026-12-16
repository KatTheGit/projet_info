package ch.epfl.cs107.icslime.actor;

import java.util.Collections;
import java.util.List;

import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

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
        // TODO Auto-generated method stub
        return false;
    }
    @Override
    public boolean wantsViewInteraction() {
        // TODO Auto-generated method stub
        return false;
    }
    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        // TODO Auto-generated method stub
        
    }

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

    // default
    protected int getMoveFrames() {
        return 8;
    }

    protected void stopAftermath() {
        this.remove();
    }
}
