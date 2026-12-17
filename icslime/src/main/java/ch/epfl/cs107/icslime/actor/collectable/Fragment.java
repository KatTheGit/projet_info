package ch.epfl.cs107.icslime.actor.collectable;

import java.util.Vector;

import ch.epfl.cs107.icslime.actor.FragmentType;
import ch.epfl.cs107.icslime.actor.FragmentedActor;
import ch.epfl.cs107.icslime.actor.ICSlimePlayer;
import ch.epfl.cs107.icslime.actor.util.RandomGenerator;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Canvas;

/**
 * Represents a slime fragment. Mostly used by {@link FragmentedActor}.
 * Contains a {@link FragmentType} which changes its appearance and behaviour in
 * {@link FragmentedActor}.
 */
public class Fragment extends ICSlimeCollectableAreaEntity {

    private FragmentType fragmentType;
    private Animation animation;

    // Constructors
    public Fragment(Area area, DiscreteCoordinates position, FragmentType fragmentType) {
        super(area, position);
        this.fragmentType = fragmentType;
        String spriteName = FragmentType.PATH + fragmentType.spriteName;
        this.animation = new Animation(spriteName , 13, 1.6f, 1.6f, this , 128, 128, new ch.epfl.cs107.play.math.Vector(-0.3f, 0.15f), 3, true);
    }
    // Constructor with random value
    public Fragment(Area area, DiscreteCoordinates position) {
        this(area, position, RandomGenerator.randomEnumValue(FragmentType.class));
    }

    /**
     * Overridden to add a fragment to the {@link FragmentedActor} that steps on it.
     * 
     * @see ch.epfl.cs107.icslime.actor.collectable.ICSlimeCollectableAreaEntity#acceptInteraction(ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor, boolean)
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        // if player
        if (v instanceof FragmentedActor) {
            FragmentedActor player = (FragmentedActor) v;
            player.addFragments(fragmentType, 1);
        }
        super.acceptInteraction(v, isCellInteraction);  
    }
    /**
     * Overridden to draw its animation.
     * 
     * @see ch.epfl.cs107.play.engine.actor.Actor#draw(ch.epfl.cs107.play.window.Canvas)
     */
    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }
    /**
     * Overridden to update its animation.
     * 
     * @see ch.epfl.cs107.icslime.actor.collectable.ICSlimeCollectableAreaEntity#update(float)
     */
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        animation.update(deltaTime);
    }
}
