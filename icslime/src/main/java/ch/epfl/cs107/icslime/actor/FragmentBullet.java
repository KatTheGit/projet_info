package ch.epfl.cs107.icslime.actor;

import ch.epfl.cs107.icslime.actor.collectable.Fragment;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

/**
 * Fragment projectiles shot by the player. It is of type bullet to injerit the behaviours of a bullet,
 * and contains additional information, like the type of the fragment ({@link FragmentType}) and an animation.
 * It also has a unique stopAftermath() to "drop" a fragment on collision.
 * 
 */
public class FragmentBullet extends Bullet {

    private FragmentType fragmentType;

    private Animation animation;

    public FragmentBullet(Area area, Orientation orientation, DiscreteCoordinates coordinates, FragmentType fragmentType) {
        super(area, orientation, coordinates);
        this.fragmentType = fragmentType;
        String spriteName = "icslime/fragment/" + fragmentType.spriteName;
        this.animation = new Animation (spriteName , 13 , 1.6f, 1.6f,this , 128 , 128 , new Vector( -0.3f,0.15f), 3, true);
    }

    /**
     * Overridden to also drop a fragment on collision.
     * 
     * @see ch.epfl.cs107.icslime.actor.Bullet#stopAftermath()
     */
    @Override
    protected void stopAftermath() {  
        // create a fragment here.      
        getOwnerArea().registerActor(new Fragment(getOwnerArea(), getCurrentMainCellCoordinates(), fragmentType));
        super.stopAftermath();
    }

    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }

    /**
     * 
     * @return (FragmentType) the fragment type of the bullet
     */
    public FragmentType getFragmentType() {
        return this.fragmentType;
    }
}
