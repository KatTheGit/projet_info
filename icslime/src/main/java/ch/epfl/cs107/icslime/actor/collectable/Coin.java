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

public class Coin extends ICSlimeCollectableAreaEntity {

    private CoinType coinType;
    private float despawnsAfter = 20f; //seconds
    private float startsBlinkingAfter = despawnsAfter / 5f;
    private boolean drawCoin = true; // used for blinking

    private Animation animation;
    private int ANIMATION_DURATION = 3;
    private Cooldown blinkCooldown = new Cooldown(0.125f);

    public enum CoinType {
        BRONZE,
        SILVER,
        GOLD;

        public int getValue() {
            switch(this) {
                case CoinType.BRONZE : return 10;
                case CoinType.SILVER : return 20;
                case CoinType.GOLD   : return 30;
                default : return 0;
            }
        }
    }

    // Constructors
    public Coin(Area area, DiscreteCoordinates position) {
        this(area, position, RandomGenerator.randomEnumValue(CoinType.class));
    }
    public Coin(Area area, DiscreteCoordinates position, CoinType coinType) {
        super(area, position);
        this.coinType = coinType;
        String spriteName = "";
        switch (this.coinType) {
            case CoinType.BRONZE -> spriteName = "bronze";
            case CoinType.SILVER -> spriteName = "silver";
            case CoinType.GOLD -> spriteName = "gold";
        }
        this.animation = new Animation ("icslime/coin/"+spriteName , 10, 0.6f, 0.6f,
        this , 564, 564, new Vector(0.2f, 0.5f),
        ANIMATION_DURATION , true);
    }

    @Override
    public boolean takeCellSpace() {
        return false;
    }
    @Override
    public boolean isViewInteractable() {
        return false;
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        if (!isCellInteraction) {
            // I'm not sure this code ever runs...
            return;
        }
        System.out.println("coin interaction!");
        // if it's a player...
        if (v.getClass() == ICSlimePlayer.class) {
            this.collect();
            ICSlimePlayer player = (ICSlimePlayer) v;
            player.addWealth(this.coinType.getValue());
        }
    }
    

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }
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
    @Override
    public void draw(Canvas canvas) {
        if (this.drawCoin) {
            this.animation.draw(canvas);
        }
    }
}
