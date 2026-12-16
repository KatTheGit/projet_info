package ch.epfl.cs107.icslime.actor.obstacles;

import java.util.Collections;
import java.util.List;

import ch.epfl.cs107.icslime.actor.ICSlimePlayer;
import ch.epfl.cs107.icslime.handler.ICSlimeInteractionHandler;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

public class Block extends Obstacle implements ICSlimeInteractionHandler, Interactor {

    private Sprite sprite;
    private boolean attemptingPush;
    private int currentPushCount;
    private int maxPushCount;

    public Block(Area area, DiscreteCoordinates coordinates) {
        super(area, coordinates);
        this.sprite = new Sprite("icslime/block", 1, 1, this);
    }

    
    @Override
    public void draw(Canvas canvas) {
        this.sprite.draw(canvas);
    }
    
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        if (this.isDisplacementOccurs()) {
            return;
        }
        // if a player is doing a view interaction
        if (v instanceof ICSlimePlayer && !isCellInteraction) {
            ICSlimePlayer player = (ICSlimePlayer) v;
            // if the player is pushing
            if (player.tryingToMove()) {
                this.attemptingPush = true;
                this.currentPushCount = 0;
                attemptPush(player.getOrientation(), 0, player.getDirectionalStrength());
            }
            else {
                this.attemptingPush = false;
            }
        }
        if (v instanceof Block) {
            Block otherBlock = (Block) v;
            if (otherBlock.isAttemptingPush()) {
                this.attemptingPush = true;
                this.orientate(otherBlock.getOrientation());
                attemptPush(this.getOrientation(), otherBlock.currentPushCount+1, otherBlock.maxPushCount);
            }
        }
    }
    // attempts push. returns whether it succeeded on this frame.
    private boolean attemptPush(Orientation orientation, int previousPushCount, int maxPushCount) {
        if (this.attemptingPush == false) {
            return false;
        }
        System.out.println("Current number: " + this.currentPushCount);
        this.currentPushCount = previousPushCount;
        this.maxPushCount = maxPushCount;
        if (currentPushCount >= maxPushCount) {
            this.attemptingPush = false;
            return false;
        }
        this.orientate(orientation);
        boolean success = this.move(3);
        if (success) {
            this.attemptingPush = false;
            return true;
        }
        return false;
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return Collections.singletonList(this.getCurrentMainCellCoordinates().jump(this.getOrientation().toVector()));
    }
    @Override
    public boolean wantsCellInteraction() {
        return false;
    }
    @Override
    public boolean wantsViewInteraction() {
        return true;
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(this, isCellInteraction);
    }
    public int getPushCount() {
        return this.currentPushCount;
    }
    public boolean isAttemptingPush() {
        return this.attemptingPush;
    }
}
