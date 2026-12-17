package ch.epfl.cs107.icslime.area.maps;

import ch.epfl.cs107.icslime.actor.PressurePlate;
import ch.epfl.cs107.icslime.actor.Teleporter;
import ch.epfl.cs107.icslime.area.BehaviorFactory;
import ch.epfl.cs107.icslime.area.ICSlimeArea;
import ch.epfl.cs107.icslime.area.ICSlimeBehaviour.ICSlimeCellType;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.signal.logic.Logic;

/** Aire Island : grille de l'annexe 7.6.5 et contenu chargé depuis example3.json. */
public final class Island extends ICSlimeArea {
    private PressurePlate exitPlate;
    public Island() { super("example3", BehaviorFactory.island(ICSlimeCellType.WATER, ICSlimeCellType.MEADOW)); }
    @Override protected void createArea() {
        registerActor(new Background(this,null,"Island-ICMaze"));
        exitPlate=new PressurePlate(this,new DiscreteCoordinates(11,9),2,2,true);
        registerActor(exitPlate);
        addTeleporter(new Teleporter(this,new DiscreteCoordinates(14,15),2,2,
                "Battlefield",new DiscreteCoordinates(15,8),exitPlate));
    }
    @Override public DiscreteCoordinates getPlayerSpawnPosition() { return super.getPlayerSpawnPosition(); }
    @Override public String getTitle() { return "Island"; }
}
