package ch.epfl.cs107.icslime.actor.obstacles;

import java.util.List;

import ch.epfl.cs107.icslime.actor.ICSlimePlayer;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

/**
 * Represents a stone that can be destroyed by the player if
 * pushed into.
 * 
 */
public class Stone extends Obstacle {


    Sprite stoneSprite;
    Animation explosionAnimation;
    boolean destroyed;

    Orientation currentRequiredPushOrientation = Orientation.DOWN; // defined for convenience, but this value will be overridden.
    Orientation currentPlayerOrientation = Orientation.DOWN; // defined for convenience, but this value will be overridden.
    float currentPushTime = 0f;
    boolean playerTryingToMove = false;

    // amount of seconds after which the stone gives in, and explodes.
    private static float PUSH_THRESHOLD = 0.5f;

    public Stone(Area area, DiscreteCoordinates position) {
        super(area, position);
        this.destroyed = false;
        this.stoneSprite = new Sprite("icslime/stone", 1, 1, this);
        this.explosionAnimation = new Animation ("icslime/explosion/2", 9, 3, 3, this , 306, 306, new Vector(-1f, -1f), 3, false);
    }

    @Override
    public boolean takeCellSpace() {
        // only returns false if the stone is destroyed.
        return !destroyed;
    }
    /**
     * Overridden to add its destruction behaviour.
     * 
     * @see ch.epfl.cs107.play.areagame.actor.Interactable#acceptInteraction(ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor, boolean)
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        // if player is interacting
        if (v instanceof ICSlimePlayer) {
            ICSlimePlayer player = (ICSlimePlayer) v;

            // find closest cell of the slime
            List<DiscreteCoordinates> playerCells = player.getCurrentCells();
            Vector closestCellVector = new Vector(0f, 0f);
            double distance = 10000000000.0;
            Vector stonePosition = this.getCurrentMainCellCoordinates().toVector();
            for (DiscreteCoordinates cell : playerCells) {
                Vector cellVector = cell.toVector();
                Vector distanceVector = cellVector.sub(stonePosition);
                double thisDistance = distanceVector.getLength();
                if (thisDistance < distance) {
                    distance = thisDistance;
                    closestCellVector = cell.toVector();
                }
            }
            // get distancce between stone and the closest cell of the slime
            Vector distanceToSelf = this.getPosition().sub(closestCellVector);
            // set all necessary variables for the update function to use.
            Orientation necessaryOrientation = Orientation.fromVector(distanceToSelf);
            this.currentRequiredPushOrientation = necessaryOrientation;
            this.playerTryingToMove = player.tryingToMove();
            this.currentPlayerOrientation = player.getOrientation();
        }
    }

    /**
     * Overridden to draw its sprite or its explosion animation.
     * 
     * @see ch.epfl.cs107.play.engine.actor.Actor#draw(ch.epfl.cs107.play.window.Canvas)
     */
    @Override
    public void draw(Canvas canvas) {
        if (!destroyed) {
            stoneSprite.draw(canvas);
        }
        else {
            explosionAnimation.draw(canvas);
        }
    }

    /**
     * Overridden to update its own behaviours.
     * 
     * @see ch.epfl.cs107.play.areagame.actor.MovableAreaEntity#update(float)
     */
    @Override
    public void update(float deltaTime) {
        
        super.update(deltaTime);
        if (destroyed) {
            explosionAnimation.update(deltaTime);
        }
        // removes itself after the animation is completed.
        if (explosionAnimation.isCompleted()) {
            this.remove();
        }


        // check if player is pushing into us
        if (this.playerTryingToMove && this.currentRequiredPushOrientation == this.currentPlayerOrientation) {
            this.currentPushTime += deltaTime;
            // reset player moving flag. must be set again by acceptInteraction, to ensure
            // the player is still moving.
            this.playerTryingToMove = false;
            if (this.currentPushTime > PUSH_THRESHOLD) {
                this.destroyed = true;
            }
        }
        else {
            this.currentPushTime = 0f;
        }
    }
}
