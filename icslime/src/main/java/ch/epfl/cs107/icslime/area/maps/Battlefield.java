package ch.epfl.cs107.icslime.area.maps;

import ch.epfl.cs107.icslime.actor.MonsterWave;
import ch.epfl.cs107.icslime.actor.PressurePlate;
import ch.epfl.cs107.icslime.actor.Teleporter;
import ch.epfl.cs107.icslime.actor.logic.PersistentSignal;
import ch.epfl.cs107.icslime.area.BehaviorFactory;
import ch.epfl.cs107.icslime.area.ICSlimeArea;
import ch.epfl.cs107.icslime.area.ICSlimeBehaviour.ICSlimeCellType;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.signal.logic.Logic;

/** Aire de combat : configuration example4, deux plaques et deux vagues successives. */
public final class Battlefield extends ICSlimeArea {
    public Battlefield() { super("example4", BehaviorFactory.square(ICSlimeCellType.WATER,ICSlimeCellType.SNOW,32,32,15,15,30)); }
    @Override protected void createArea() {
        registerActor(new Background("Island-ICMaze",32,32,null));
        PressurePlate firstPlate=new PressurePlate(this,new DiscreteCoordinates(5,9),1,1,true);
        PressurePlate secondPlate=new PressurePlate(this,new DiscreteCoordinates(15,20),2,2,true);
        registerActor(firstPlate); registerActor(secondPlate);
        MonsterWave firstWave=new MonsterWave(this,new DiscreteCoordinates(5,11),firstPlate,MonsterWave.Difficulty.EASY,3);
        registerActor(firstWave);
        Logic secondTrigger=new Logic() {
            @Override public boolean isOn() { return firstWave.hasBeenTriggered() && firstWave.isOff() && secondPlate.isOn(); }
            @Override public boolean isOff() { return !isOn(); }
            @Override public float getIntensity() { return isOn()?1f:0f; }
        };
        MonsterWave secondWave=new MonsterWave(this,new DiscreteCoordinates(15,21),secondTrigger,MonsterWave.Difficulty.HARD,3);
        registerActor(secondWave);
        Logic afterSecondWave=new Logic() {
            @Override public boolean isOn() { return secondWave.hasBeenTriggered() && secondWave.isOff(); }
            @Override public boolean isOff() { return !isOn(); }
            @Override public float getIntensity() { return isOn()?1f:0f; }
        };
        addTeleporter(new Teleporter(this,new DiscreteCoordinates(11,19),2,2,
                "Paradise",new DiscreteCoordinates(15,15),afterSecondWave));
    }
    @Override public String getTitle() { return "Battlefield"; }
}
