package ch.epfl.cs107.icslime.area.maps;
import ch.epfl.cs107.icslime.area.BehaviorFactory;
import ch.epfl.cs107.icslime.actor.Teleporter;
import ch.epfl.cs107.icslime.area.ICSlimeArea;
import ch.epfl.cs107.icslime.area.ICSlimeBehaviour.ICSlimeCellType;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

public final class DiamondLand extends ICSlimeArea {
    public DiamondLand() {
        super(BehaviorFactory.Diamond(ICSlimeCellType.WATER, ICSlimeCellType.MEADOW, 20, 20));
    }
    @Override public DiscreteCoordinates getPlayerSpawnPosition() { return new DiscreteCoordinates(9, 9); }
    @Override protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(new Teleporter(this, new DiscreteCoordinates(10, 6), 1, 1,
                "DarkAnteroom", new DiscreteCoordinates(6, 3), ch.epfl.cs107.play.signal.logic.Logic.TRUE));
    }
    @Override public String getTitle() { return "DiamondLand"; }
}
