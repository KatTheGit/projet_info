package ch.epfl.cs107.icslime.area.maps;

import ch.epfl.cs107.icslime.area.ICSlimeArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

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
    }

    @Override
    public String getTitle() {
        return "DarkAnteroom";
    }

}
