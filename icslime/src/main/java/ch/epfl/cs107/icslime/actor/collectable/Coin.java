package ch.epfl.cs107.icslime.actor.collectable;

import java.util.Collections;
import java.util.List;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.icslime.actor.ICSlimePlayer;
import ch.epfl.cs107.icslime.actor.util.Cooldown;
import ch.epfl.cs107.icslime.actor.util.RandomGenerator;
/**
 * A coin that can be collected by the player, increasing their wealth.
 */
public class Coin extends ICSlimeCollectableAreaEntity {

    private CoinType coinType;
    private float despawnsAfter = 20f; //seconds
    private float startsBlinkingAfter = despawnsAfter / 5f;
    private boolean drawCoin = true; // used for blinking

    private Animation animation;
    private int ANIMATION_DURATION = 3;
    private Cooldown blinkCooldown = new Cooldown(0.125f);

    /**
     * Represents the type of a {@link Coin}.
     * 
     * Contains data about its value and the name of its sprite.
     */
    public enum CoinType {
        BRONZE(10, "bronze"),
        SILVER(20, "silver"),
        GOLD(30, "gold");

        int coinValue;
        String spriteName;

        CoinType(int coinValue, String spriteName) {
            this.coinValue = coinValue;
            this.spriteName = spriteName;
        }

        /**
         * 
         * @return (int) the value of the coin
         */
        public int getValue() {
            return this.coinValue;
        }
        /**
         * 
         * @return (String) the name of the sprite image, without ".png" appended.
         */
        public String getSpriteName() {
            return this.spriteName;
        }
    }

    // Constructors
    public Coin(Area area, DiscreteCoordinates position) {
        this(area, position, RandomGenerator.randomEnumValue(CoinType.class));
    }
    public Coin(Area area, DiscreteCoordinates position, CoinType coinType) {
        super(area, position);
        this.coinType = coinType;
        String spriteName = coinType.getSpriteName();
        this.animation = new Animation ("icslime/coin/"+spriteName , 10, 0.6f, 0.6f,
        this , 564, 564, new Vector(0.2f, 0.5f),
        ANIMATION_DURATION , true);
    }

    /**
     * Overridden to update its animation, and to time itself out after a delay.
     * 
     * @see ch.epfl.cs107.icslime.actor.collectable.ICSlimeCollectableAreaEntity#update(float)
     */
    @Override
    public void update(float deltaTime) {
        // decrement despawn delay
        despawnsAfter -= deltaTime;
        // remove if we're past the delay
        if (despawnsAfter < 0) {
            this.remove();
        }
        super.update(deltaTime);
        this.animation.update(deltaTime);
        if (despawnsAfter < startsBlinkingAfter) {
            // blink
            if (blinkCooldown.ready(deltaTime)) {
                this.drawCoin = !this.drawCoin;
            }
        }
    }
    /**
     * Overridden to draw its animation.
     * 
     * @see ch.epfl.cs107.play.engine.actor.Actor#draw(ch.epfl.cs107.play.window.Canvas)
     */
    @Override
    public void draw(Canvas canvas) {
        if (this.drawCoin) {
            this.animation.draw(canvas);
        }
    }
    /**
     * Overridden to add wealth to the interactor if it is a player
     * 
     * @see ch.epfl.cs107.icslime.actor.collectable.ICSlimeCollectableAreaEntity#acceptInteraction(ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor, boolean)
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        if (v instanceof ICSlimePlayer) {
            ICSlimePlayer player = (ICSlimePlayer) v;
            player.addWealth(this.coinType.getValue());
        }
        super.acceptInteraction(v, isCellInteraction);
    }
}
