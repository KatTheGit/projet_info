package ch.epfl.cs107.icslime.actor;

import static ch.epfl.cs107.icslime.KeyBindings.PLAYER_QWERT;

import ch.epfl.cs107.icslime.KeyBindings.PlayerKeyBindings;
import ch.epfl.cs107.icslime.actor.util.RandomGenerator;
import ch.epfl.cs107.icslime.actor.Door;
import ch.epfl.cs107.icslime.actor.PressurePlate;
import ch.epfl.cs107.icslime.actor.SlimeType.AttackRange;
import ch.epfl.cs107.icslime.handler.ICSlimeInteractionHandler;
import ch.epfl.cs107.icslime.handler.ICSlimePlayerHUD;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.icslime.actor.PressurePlate;
import ch.epfl.cs107.icslime.actor.Door;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Button;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;

/**
 * Class representing the player. Contains all behaviours unique to the player.
 */
public class ICSlimePlayer extends FragmentedActor implements ICSlimeInteractionHandler {

    private final static int MOVE_DURATION = 6;
    private static PlayerKeyBindings PLAYER_KEYBINDS = PLAYER_QWERT; // set a default

    private static int ANIMATION_DURATION = 4;
    private static int IDLE_FRAMES = 6;
    private static int WALK_FRAMES = 8;
    private static int DEATH_FRAMES = 10;
    //private static int RUN_FRAMES = 8;
    private static float DEFAULT_SIZE = 4f;

    private SlimeType slimeType;
    private SlimeState slimeState = SlimeState.IDLE;

    private float timeSinceLastDamage = 0f;
    private static float IMMUNITY_TIME = 1f;

    private static final int MAX_WEALTH = 100;
    private int wealth = 0;

    private OrientedAnimation animation;

    // whether any movement keys are held down.
    private boolean tryingToMove = false;


    private ICSlimePlayerHUD hud;
    private Door pendingDoor;
    
    // our constructors, one of which includes slimeType

    // default, verbose constructor
    public ICSlimePlayer(Area area, Orientation orientation, DiscreteCoordinates coordinates, SlimeType slimeType) {
        // call the previous constructor (I think?)
        super(area, orientation, coordinates);
        // overridden with desired slime type value.
        this.slimeType = slimeType;
        this.hud = new ICSlimePlayerHUD(this);
        this.setAnimation();
    }
    // simple constructor
    public ICSlimePlayer(Area area, Orientation orientation, DiscreteCoordinates coordinates) {
        // Slime type not provided, use random value
        this(area, orientation, coordinates, RandomGenerator.randomEnumValue(SlimeType.class));
    }

    /**
     * Overridden for behaviours unique to the player, like handling keybinds.
     * 
     * @see ch.epfl.cs107.icslime.actor.FragmentedActor#update(float)
     */
    @Override
    public void update(float deltaTime) {

        Keyboard keyboard = getOwnerArea().getKeyboard();
        // movement
        if (this.slimeState != SlimeState.ATTACK) {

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
        }
        if (this.slimeState == SlimeState.DEATH) {
            if (this.animation.isCompleted()) {
                // the player died.
            }
        }
        // attempt an attack
        if (keyboard.get(PLAYER_KEYBINDS.attack()).isDown()) {
            if (this.slimeState == SlimeState.IDLE || this.slimeState == SlimeState.WALK) {
                this.slimeState = SlimeState.ATTACK;
                setAnimation();
            }
        }
        if (this.slimeState == SlimeState.ATTACK && this.animation.isCompleted()) {

            // attack completed
            AttackRange range = this.slimeType.attackRange;

            this.slimeState = SlimeState.IDLE;
            setAnimation();
        }

        // Shoot fragments
        for (FragmentType fragmentType : FragmentType.values()) {
            if (keyboard.get(PLAYER_QWERT.throwKey(fragmentType)).isPressed()) {
                this.throwFragment(fragmentType);
                break;
            }
        }

        this.timeSinceLastDamage += deltaTime;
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
                boolean canMove = this.move(MOVE_DURATION);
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
        this.hud.draw(canvas);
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
        return true;
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        if (v instanceof ICSlimeInteractionHandler)
            ((ICSlimeInteractionHandler) v).interactWith(this, isCellInteraction);
    }

    @Override
    public void interactWith(PressurePlate plate, boolean isCellInteraction) {
        if (isCellInteraction) plate.addActivator(this);
    }

    @Override
    public void interactWith(Door door, boolean isCellInteraction) {
        if (isCellInteraction && door.canContain(getCurrentCells())) pendingDoor = door;
    }

    public Door consumePendingDoor() {
        Door result = pendingDoor;
        pendingDoor = null;
        return result;
    }

    /** Déplace le joueur vers une autre aire après validation par le jeu. */
    public void transferTo(Area destination, DiscreteCoordinates arrival) {
        Area previous = getOwnerArea();
        previous.unregisterActor(this);
        previous.purgeAreaCellsFrom(this);
        setOwnerArea(destination);
        setCurrentPosition(arrival.toVector());
        resetMotion();
        destination.registerActor(this);
    }

    /**
     * Damages (tries to remove a vitality fragment) the player.
     * 
     * @return (boolean) whether the player was damaged. This will return
     * false if the player has immunity because of the last time it
     * was damaged.
     */
    public boolean damage() {
        if (this.timeSinceLastDamage > IMMUNITY_TIME) {
            this.removeFragments(FragmentType.RED, 1);
            this.timeSinceLastDamage = 0f;
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(this, isCellInteraction);
    }

    /**
     * 
     * SlimeState represents the current action the slime is performing.
     * 
     * Can be obtained through ICSlimePlayer::getSlimeState().
     */
    public enum SlimeState {
        WALK,
        ATTACK,
        DEATH,
        IDLE;
    }
    // starts the adequate current animation
    private void setAnimation() {
        // Animations
        // Select current desired animation.
        String path = "icslime/slime/" + slimeType.folderName;
        Vector anchor = new Vector(-1.5f, -1.5f).mul(getCurrentWidth(), getCurrentHeight());
        String animation_path;
        int frame_count;
        boolean repeat = true;
        if(slimeState == SlimeState.IDLE) {
            animation_path = path + "Idle";
            frame_count = IDLE_FRAMES;
        }
        else if (slimeState == SlimeState.WALK) {
            animation_path = path + "Walk";
            frame_count = WALK_FRAMES;
        }
        else if (slimeState == SlimeState.ATTACK) {
            animation_path = path + "Attack";
            frame_count = this.slimeType.attackFrames;
            repeat = false;
        }
        else {
            animation_path = path + "Death";
            frame_count = DEATH_FRAMES;
            repeat = false;

        }
        this.animation = new OrientedAnimation(animation_path, ANIMATION_DURATION , this , anchor ,
            slimeType.order(slimeState == SlimeState.IDLE), frame_count , DEFAULT_SIZE * this.getCurrentWidth() , DEFAULT_SIZE * this.getCurrentHeight() ,
            slimeType.regionSize , slimeType.regionSize , repeat);
    }

    @Override
    public boolean wantsCellInteraction() {
        return true;
    }
    @Override
    public boolean wantsViewInteraction() {
        return true;
    }

    // wealth getters and setters
    private void setWealth(int value) {
        this.wealth = value;
    }
    /**
     * 
     * @return (int) The wealth of the player. Gained by collecting coins.
     */
    public int getWealth() {
        return this.wealth;
    }
    /**
     * @param value (int) make the player richer by this amount!
     */
    public void addWealth(int value) {
        this.setWealth(this.getWealth() + value);
        if (this.getWealth() > getMaxWealth()) {
            this.setWealth(getMaxWealth());
        }
    }

    /**
     * 
     * @return (boolean) whether the player is holding down movement keys.
     */
    public boolean tryingToMove() {
        return this.tryingToMove;
    }

    /**
     * Overridden to reset its animation after growth.
     * 
     * 
     * @see ch.epfl.cs107.icslime.actor.FragmentedActor#successfulGrowthAftermath()
     */
    @Override
    protected void successfulGrowthAftermath() {
        setAnimation();
    }

    /**
     * 
     * @return (int) the strength of the player (determined by its fragment count) in
     * its current orientation.
     */
    public int getDirectionalStrength() {
        return switch (this.getOrientation()) {
            case LEFT -> this.getFragmentCount(FragmentType.GREEN);
            case RIGHT -> this.getFragmentCount(FragmentType.GREEN);
            case UP -> this.getFragmentCount(FragmentType.BLUE);
            case DOWN -> this.getFragmentCount(FragmentType.BLUE);
        };
    }
    /**
     * 
     * @return (int) the most money a player is allowed to have.
     */
    public static int getMaxWealth() {
        return MAX_WEALTH;
    }

    /**
     * 
     * @return (ICSlimePlayer.SlimeState) the slime's current state (i.e ATTACK, IDLE)
     */
    public SlimeState getSlimeState() {
        return this.slimeState;
    }
}