package ch.epfl.cs107.icslime.actor;


import static java.lang.Math.abs;

import java.util.ArrayList;
import java.util.List;

import ch.epfl.cs107.icslime.actor.collectable.Coin;
import ch.epfl.cs107.icslime.actor.harmful.MonsterType;
import ch.epfl.cs107.icslime.actor.util.Cooldown;
import ch.epfl.cs107.icslime.actor.util.RandomGenerator;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

/**
 * 
 * Represents a monster, which is a type of enemy that intends to
 * harm the player through semi-predictable behaviour.
 * 
 * Attempts to attack the player among other behaviours.
 */
public class Monster /* how should I feel? */ extends ICSlimeActor implements AreaInteractionVisitor {

    private MonsterType monsterType;
    private MonsterStrength strength;
    private int health;
    private int detectionRange;
    private MonsterState monsterState;
    private StatusEffect currentStatusEffect;
    private float statusEffectSince = 0f;
    private ICSlimePlayer player = null;
    private boolean isTargeting = false;
    private Cooldown waitCooldown = new Cooldown(RandomGenerator.RANDOM.nextFloat(0.1f, 1.0f));
    private static float IMMUNITY_TIME = 1.0f;
    private float immunitySince = IMMUNITY_TIME;

    private OrientedAnimation animation;

    private static final int DEFAULT_DETECTION_RANGE = 2;
    private static final float DEFAULT_ATTACK_RANGE = 1f;
    private static final float STATUS_EFFECT_DURATION = 4f;

    // many many constructors
    public Monster(Area area, DiscreteCoordinates coordinates) {
        this(area, coordinates, RandomGenerator.randomEnumValue(Orientation.class), RandomGenerator.randomEnumValue(MonsterType.class));
    }
    public Monster(Area area, DiscreteCoordinates coordinates, MonsterType monsterType) {
        this(area, coordinates, RandomGenerator.randomEnumValue(Orientation.class), monsterType);
    }
    public Monster(Area area, DiscreteCoordinates coordinates, Orientation orientation) {
        this(area, coordinates, orientation, RandomGenerator.randomEnumValue(MonsterType.class));
    }
    public Monster(Area area, DiscreteCoordinates coordinates, Orientation orientation, MonsterType monsterType) {
        this(area, coordinates, orientation, monsterType, RandomGenerator.randomEnumValue(MonsterStrength.class));
    }
    public Monster(Area area, DiscreteCoordinates coordinates, Orientation orientation, MonsterStrength monsterStrength) {
        this(area, coordinates, orientation, RandomGenerator.randomEnumValue(MonsterType.class), monsterStrength);
    }
    public Monster(Area area, DiscreteCoordinates coordinates, Orientation orientation, MonsterType monsterType, MonsterStrength monsterStrength) {
        super(area, orientation, coordinates);
        this.monsterType = monsterType;
        this.strength = monsterStrength;
        this.health = monsterStrength.getMultiplier();
        this.detectionRange = DEFAULT_DETECTION_RANGE * monsterStrength.getMultiplier();;
        this.setState(MonsterState.IDLE);
    }

    enum MonsterStrength {
        WEAK(Coin.CoinType.BRONZE),
        MID(Coin.CoinType.SILVER),
        STRONG(Coin.CoinType.GOLD);

        Coin.CoinType coinType;

        MonsterStrength(Coin.CoinType coinType) {
            this.coinType = coinType;
        }

        /**
         * 
         * @return (Coin.CoinType) The associated coin type to this monster.
         * Depends on its difficulty. For example, a WEAK monster returns
         * Coin.CoinType.BRONZE.
         */
        public Coin.CoinType getCoinType() {
            return this.coinType;
        }

        /**
         * 
         * @return (int) the generic multiplier for the monster's statistics bassed
         * on its strength.
         */
        public int getMultiplier() {
            return switch (this) {
                case WEAK -> 1;
                case MID -> 2;
                case STRONG -> 3;
            };
        }
    }
    enum MonsterState {
        IDLE,
        PURSUIT,
        ATTACK,
        FLEE,
        DEAD,
    }
    @Override
    public void update(float deltaTime) {

        // main update
        // update thingies
        this.animation.update(deltaTime);
        super.update(deltaTime);
        immunitySince += deltaTime;

        // if player undefined, no targeting.
        if (player == null) {
            this.isTargeting = false;
        }
        if (!this.isTargeting) {
            if (this.player != null) {
                // if player within range
                if (withinRange(player.getCurrentMainCellCoordinates())) {
                    this.isTargeting = true;
                }
            }
        }
        if (this.isTargeting) {
            //if (!withinRange(player.getCurrentMainCellCoordinates())) {
            //    this.isTargeting = false;
            //}
        }

        // status effects
        int walkFrames = this.monsterType.walkFrames;
        StatusEffect statusEffect = this.currentStatusEffect;
        if (statusEffect != StatusEffect.NONE) {
            // update timer
            this.statusEffectSince += deltaTime;
            // status effect ended.
            if (statusEffectSince > STATUS_EFFECT_DURATION) {
                // reset status effect
                this.currentStatusEffect = StatusEffect.NONE;
                this.statusEffectSince = 0f;

                // handle status end effects
                if (statusEffect == StatusEffect.FEAR) {
                    this.setState(MonsterState.IDLE);
                }
                if (statusEffect == StatusEffect.BURN) {
                    // apply burn, once
                    // TODO have a setter for this...
                    this.health -= 1;   
                }
            }

            // handle status effects
            if (statusEffect == StatusEffect.STUN) {
                // do nothing.
                return;
            }
            if (statusEffect == StatusEffect.SLOW) {
                walkFrames += 5; // increase walking frames to slow walk.
            }
        }

        if (this.health <= 0 && this.monsterState != MonsterState.DEAD) {
            this.setState(MonsterState.DEAD);
        }

        switch (this.monsterState) {
            case IDLE -> {
                if (isDisplacementOccurs()) {
                    // do nothing
                }
                else {
                    // wait a little

                    // If this is the first update of this waiting period, set our animation to idle
                    if (waitCooldown.getTime() == 0) {
                        setAnimation("Idle");
                    }

                    if (waitCooldown.ready(deltaTime)) {
                        // reset cooldown for next time
                        waitCooldown = new Cooldown(RandomGenerator.RANDOM.nextFloat(0.1f, 1.0f));
                        
                        // cooldown is over
                        if (this.isTargeting && withinRange(this.player.getCurrentMainCellCoordinates())) {
                            // if player is within range, begin pursuit.
                            this.setState(MonsterState.PURSUIT);
                        }
                        
                        this.orientate(RandomGenerator.randomEnumValue(Orientation.class));
                        setAnimation("Walk");
                        this.move(walkFrames);
                    }
                }
            }
            case FLEE -> {
                if (isDisplacementOccurs()) {
                    // do nothing
                }
                else {
                    Orientation newMovementOrientation;
                    // if target in range
                    if (this.isTargeting) {
                        // opposite direction
                        newMovementOrientation = getOrientationFromVectorDistance(this.player.getPosition().sub(this.getPosition()));
                    }
                    // otherwise
                    else {
                        // random direction
                        newMovementOrientation = RandomGenerator.randomEnumValue(Orientation.class);
                    }
                    this.orientate(newMovementOrientation);
                    move(walkFrames);
                }
            }
            case PURSUIT -> {
                if (this.isTargeting) {
                    if (!isDisplacementOccurs()) {
                        
                        float distanceToPlayer = DiscreteCoordinates.distanceBetween(this.player.getCurrentMainCellCoordinates(), getCurrentMainCellCoordinates());
                        
                        // if too far
                        if (distanceToPlayer > detectionRange) {
                            this.setState(MonsterState.IDLE);
                            this.isTargeting = false;
                        }
                        // if within range
                        else if (distanceToPlayer <= detectionRange && distanceToPlayer > DEFAULT_ATTACK_RANGE) {
                            this.orientate(getOrientationFromVectorDistance(this.player.getPosition().sub(this.getPosition())));
                            this.move(walkFrames);
                        }
                        // if adjascent
                        else if (distanceToPlayer <= DEFAULT_ATTACK_RANGE) {
                            this.setState(MonsterState.ATTACK);
                        }
                    }
                }
                else {
                    this.setState(MonsterState.IDLE);
                }
            }
            case ATTACK -> {
                this.orientate(getOrientationFromVectorDistance(this.player.getPosition().sub(this.getPosition())));
                if (this.animation.isCompleted()) {
                    this.setState(MonsterState.PURSUIT);
                    // attack is completed, do damage.
                    this.player.damage();
                }
            }
            case DEAD -> {
                
                if (this.animation.isCompleted()) {
                    getOwnerArea().registerActor(
                        new Coin(getOwnerArea(), getCurrentMainCellCoordinates(), this.strength.getCoinType())
                    );
                    //this.remove(); // THIS IS DONE MY MONSTERWAVE NOW
                }
            }
        }
    }

    private void setState(MonsterState newState) {
        this.monsterState = newState;
        String animation = "";
        switch (newState) {
            case IDLE -> animation = "Idle";
            case DEAD -> animation = "Death";
            case PURSUIT -> animation = "Walk";
            case FLEE -> animation = "Walk";
            case ATTACK -> animation = "Attack";
        }
        setAnimation(animation);
    }
    @Override
    public void draw(Canvas canvas) {
        this.animation.draw(canvas);
    }

    private boolean withinRange(DiscreteCoordinates coordinates) {
        float distance = DiscreteCoordinates.distanceBetween(this.getCurrentMainCellCoordinates(), coordinates);
        return (distance <= (float) this.detectionRange);
    }

    /**
     * Overridden to return the cells within the square
     * of its detection range instead.
     * 
     * @see ch.epfl.cs107.icslime.actor.ICSlimeActor#getFieldOfViewCells()
     */
    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        List<DiscreteCoordinates> inRangeCells = new ArrayList<DiscreteCoordinates>();
        for (int x = -this.detectionRange; x <= this.detectionRange; x++) {
            for (int y = -this.detectionRange; y <= this.detectionRange; y++) {
                inRangeCells.add(getCurrentMainCellCoordinates().jump(x, y));
            }
        }
        return inRangeCells;
    }

    /**
     * Overridden to update its own "player" value if it finds the player, so it can
     * keep track of the player.
     * 
     * @see ch.epfl.cs107.play.areagame.actor.Interactor#interactWith(ch.epfl.cs107.play.areagame.actor.Interactable, boolean)
     */
    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {

        if (other instanceof ICSlimePlayer && !isCellInteraction) {
            ICSlimePlayer player = (ICSlimePlayer) other;
            this.player = player;
            if (player.getSlimeState() == ICSlimePlayer.SlimeState.ATTACK) {
                // take damage
                if (this.immunitySince > IMMUNITY_TIME) {
                    immunitySince = 0.0f;
                    this.health -= 1;
                    System.out.println("damage!");
                }
            }
        }
        if (other instanceof FragmentBullet) {
            FragmentBullet bullet = (FragmentBullet) other;
            if (bullet.getCurrentMainCellCoordinates().equals(this.getCurrentMainCellCoordinates())) {

                int damage = 0;
                switch (bullet.getFragmentType()) {
                    case RED ->  damage = 100;
                    case GREEN ->  damage = 1;
                    case BLUE ->  damage = 1;
                }   
                this.health -= damage;
                bullet.remove();
            }
        }
        other.acceptInteraction(this, isCellInteraction);
    }
    @Override
    public boolean takeCellSpace() {
        return true;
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
    public boolean isCellInteractable() {
        return true;
    }
    @Override
    public boolean isViewInteractable() {
        return true;
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        if (v != this) {
            //System.out.println("acceptInteraction: " + v);   
            if (v instanceof ICSlimePlayer) {
                ICSlimePlayer player = (ICSlimePlayer) v;

            }
        }
    }

    private void setAnimation(String animation) {
        Orientation [] orders = { Orientation.DOWN, Orientation .UP, Orientation.LEFT, Orientation.RIGHT};
        Vector anchor = new Vector(-1.f, -1.f);

        boolean animationRepeats = false;
        if (animation == "Idle" || animation == "Walk") animationRepeats = true;

        this.animation = new OrientedAnimation("icslime/monster/" + this.monsterType.name() + "/" + (this.strength.ordinal()+1) + "/" + animation, 4, this , anchor ,
            orders , this.monsterType.idleFrames , 3f, 3f, monsterType.regionSize ,
            this.monsterType.regionSize , animationRepeats);
    }
    private Orientation getOrientationFromVectorDistance(Vector vector) {
        if (abs(vector.getX()) > abs(vector.getY())) {
            if (vector.getX() >= 0) {
                return Orientation.RIGHT;
            }
            else {
                return Orientation.LEFT;
            }
        }
        else {
            if (vector.getY() >= 0) {
                return Orientation.UP;
            }
            else {
                return Orientation.DOWN;
            }
        }
    }
    public boolean isAlive() {
        return (this.monsterState == MonsterState.DEAD);
    }
}
