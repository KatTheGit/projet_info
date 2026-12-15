package ch.epfl.cs107.icslime.actor;

import static ch.epfl.cs107.icslime.KeyBindings.PLAYER_QWERT;
import static java.lang.Math.random;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

import ch.epfl.cs107.icslime.KeyBindings.PlayerKeyBindings;
import ch.epfl.cs107.icslime.actor.util.RandomGenerator;
import ch.epfl.cs107.icslime.handler.ICSlimeInteractionHandler;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.area.AreaBehavior.Cell;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Button;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;

// player. many properties are defined by overriding abstract functions
// of its superclasses and interface(s). Inherits from our actor we defined.
public class ICSlimePlayer extends ICSlimeActor implements Interactor, ICSlimeInteractionHandler {

    private final static int MOVE_DURATION = 6;
    private static PlayerKeyBindings PLAYER_KEYBINDS = PLAYER_QWERT; // set a default

    private static int ANIMATION_DURATION = 4;
    private static int IDLE_FRAMES = 6;
    private static int WALK_FRAMES = 8;
    private static int RUN_FRAMES = 8;
    private static float SIZE = 4f;

    private SlimeType slimeType;
    private SlimeState slimeState;

    private int wealth = 0;

    private OrientedAnimation animation;

    // whether any movement keys are held down.
    private boolean tryingToMove = false;
    
    // our constructors, one of which includes slimeType

    // default, verbose constructors
    public ICSlimePlayer(Area area, Orientation orientation, DiscreteCoordinates coordinates, SlimeType slimeType) {
        // call the previous constructor (I think?)
        super(area, orientation, coordinates);
        // overridden with desired slime type value.
        this.slimeType = slimeType;
    }
    // simple constructor
    public ICSlimePlayer(Area area, Orientation orientation, DiscreteCoordinates coordinates) {
        // Slime type not provided, use random value
        this(area, orientation, coordinates, RandomGenerator.randomEnumValue(SlimeType.class));
    }

    @Override
    public void update(float deltaTime) {

        // movement
        Keyboard keyboard = getOwnerArea().getKeyboard();
        // moveIfPressed updates state.
        tryingToMove = false;
        moveIfPressed(Orientation.LEFT, keyboard.get(PLAYER_KEYBINDS.moveKey(Orientation.LEFT)));
        moveIfPressed(Orientation.UP, keyboard.get(PLAYER_KEYBINDS.moveKey(Orientation.UP)));
        moveIfPressed(Orientation.RIGHT, keyboard.get(PLAYER_KEYBINDS.moveKey(Orientation.RIGHT)));
        moveIfPressed(Orientation.DOWN, keyboard.get(PLAYER_KEYBINDS.moveKey(Orientation.DOWN)));
        // update state if no movement
        if (!isDisplacementOccurs()) {
            if (slimeState != SlimeState.IDLE) {
                this.slimeState = SlimeState.IDLE;
                setAnimation();
            }
        }

        // apply interactions
        


        super.update(deltaTime);
        this.animation.update(deltaTime);
    }
    /**
     * Orientate and Move this player in the given orientation if the given button is down
     *
     * @param orientation (Orientation): given orientation, not null
     * @param b           (Button): button corresponding to the given orientation, not null
     */
    private void moveIfPressed(Orientation orientation, Button b) {
        if (b.isDown()) {
            tryingToMove = true;
            if (!isDisplacementOccurs()) {
                orientate(orientation);
                boolean canMove = move(MOVE_DURATION);
                // we are moving, so set walking animation
                if (this.slimeState != SlimeState.WALK && canMove) {
                    this.slimeState = SlimeState.WALK;
                    setAnimation();
                }
            }
        }
    }

    // draws our player.
    @Override
    public void draw(Canvas canvas) {
        this.animation.draw(canvas);
    }

    // nontraversible
    @Override
    public boolean takeCellSpace() {
        return true;
    }
    @Override
    public boolean isCellInteractable() {
        return false;
    }
    @Override
    public boolean isViewInteractable() {
        return false;
    }
    // As defined in GhostPlayer.java of tutorial 2.
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        // Returns its single current inhibiting cell, I assume
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        System.out.println("Player accepted interaction");
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(this, isCellInteraction);
    }

    enum SlimeState {
        WALK,
        IDLE;
    }

    // starts the adequate current animation
    private void setAnimation() {
        // Animations
        // Select current desired animation.
        String path = "icslime/slime/" + slimeType.folderName;
        Vector anchor = new Vector(-1.5f, -1.5f);
        String animation_path;
        int frame_count;
        if(slimeState == SlimeState.IDLE) {animation_path = path + "Idle";} else {animation_path = path + "Walk";};
        if(slimeState == SlimeState.IDLE) {frame_count = IDLE_FRAMES;} else {frame_count = WALK_FRAMES;};
        this.animation = new OrientedAnimation(animation_path, ANIMATION_DURATION , this , anchor ,
            slimeType.order(slimeState == SlimeState.IDLE), frame_count , SIZE , SIZE ,
            slimeType.regionSize , slimeType.regionSize , true);
    }
    

    // I assume this only returns the cells in front of us.
    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        List<DiscreteCoordinates> cellsInFOV = new ArrayList<DiscreteCoordinates>();
        for (DiscreteCoordinates cellPosition : this.getCurrentCells()) {
            // avoid placing duplicates. I don't know how this could happen, but the
            // tutorial requests it.
            if (!cellsInFOV.contains(cellPosition.jump(getOrientation().toVector()))) {
                // I assume this is the cell in front
                cellsInFOV.add(cellPosition.jump(getOrientation().toVector()));
            }
        }
        return cellsInFOV;
    }

    @Override
    public boolean wantsCellInteraction() {
        return true;
    }
    @Override
    public boolean wantsViewInteraction() {
        return true;
    }

    // I don't see the advantage of an "interactionhandler", so I won't use it.

    //class ICSlimePlayerInteractor implements ICSlimeInteractionHandler {
    //    @Override
    //    public void interactWith(Interactable other, boolean isCellInteraction) {
    //        other.acceptInteraction(this, isCellInteraction);
    //    }
    //}

    // wealth getters and setters
    public void setWealth(int value) {
        this.wealth = value;
    }
    public int getWealth() {
        return this.wealth;
    }
    public void addWealth(int value) {
        setWealth(getWealth() + value);
    }
    public boolean tryingToMove() {
        return this.tryingToMove;
    }
    
}
