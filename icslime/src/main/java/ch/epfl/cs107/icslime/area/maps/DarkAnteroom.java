package ch.epfl.cs107.icslime.area.maps;

import ch.epfl.cs107.icslime.actor.FragmentType;
import ch.epfl.cs107.icslime.actor.Monster;
import ch.epfl.cs107.icslime.actor.collectable.Coin;
import ch.epfl.cs107.icslime.actor.collectable.Fragment;
import ch.epfl.cs107.icslime.area.ICSlimeArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.icslime.actor.obstacles.Block;
import ch.epfl.cs107.icslime.actor.obstacles.Stone;
import ch.epfl.cs107.icslime.actor.obstacles.StructuralObstacle;

// this room extends the room "blueprint" and we override its functions
// to the values we want.
public final class DarkAnteroom extends ICSlimeArea {
    /**
     * @return the player's spawn position in the area
     */
    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(6, 3);
    }

    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));

        registerActor(new Coin(this, new DiscreteCoordinates(5, 5)));
        registerActor(new Coin(this, new DiscreteCoordinates(6, 5)));
        registerActor(new Coin(this, new DiscreteCoordinates(5, 6)));
        registerActor(new Coin(this, new DiscreteCoordinates(6, 6)));
        registerActor(new Stone(this, new DiscreteCoordinates(8, 5)));
        registerActor(new Stone(this, new DiscreteCoordinates(8, 6)));
        registerActor(new Stone(this, new DiscreteCoordinates(9, 5)));
        registerActor(new Stone(this, new DiscreteCoordinates(9, 6)));
        registerActor(new Block(this, new DiscreteCoordinates(3, 6)));
        registerActor(new Block(this, new DiscreteCoordinates(3, 7)));
        registerActor(new Block(this, new DiscreteCoordinates(3, 8)));
        registerActor(new Block(this, new DiscreteCoordinates(8, 12)));
        registerActor(new Block(this, new DiscreteCoordinates(9, 12)));
        registerActor(new Monster(this, new DiscreteCoordinates(12, 3), Orientation.DOWN));
        registerActor(new Fragment(this, new DiscreteCoordinates(6, 15), FragmentType.GREEN));
        registerActor(new Fragment(this, new DiscreteCoordinates(14, 4), FragmentType.BLUE));
        registerActor(new Fragment(this, new DiscreteCoordinates(12, 2), FragmentType.BLUE));
        registerActor(new StructuralObstacle(this, new DiscreteCoordinates(5, 5), StructuralObstacle.Type.DEAD_TREE2x1));
    }

    @Override
    public String getTitle() {
        return "DarkAnteroom";
    }

}
