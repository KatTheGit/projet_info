package ch.epfl.cs107.icslime.area.maps;

import ch.epfl.cs107.icslime.actor.collectable.Coin;
import ch.epfl.cs107.icslime.actor.obstacles.StructuralObstacle;
import ch.epfl.cs107.icslime.area.BehaviorFactory;
import ch.epfl.cs107.icslime.area.ICSlimeArea;
import ch.epfl.cs107.icslime.area.ICSlimeBehaviour.ICSlimeCellType;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

/** Aire finale paradisiaque ; la récompense choisie est une pièce d'or. */
public final class Paradise extends ICSlimeArea {
    public Paradise() { super(null,BehaviorFactory.square(ICSlimeCellType.WATER,ICSlimeCellType.PARADISE,32,32)); }
    @Override protected void createArea() {
        registerActor(new Background("Island-ICMaze",32,32,null));
        registerActor(new StructuralObstacle(this,new DiscreteCoordinates(12,15),StructuralObstacle.Type.CRYSTAL));
        registerActor(new StructuralObstacle(this,new DiscreteCoordinates(18,15),StructuralObstacle.Type.TREE));
        registerActor(new Coin(this,new DiscreteCoordinates(16,15),Coin.CoinType.GOLD));
    }
    @Override public DiscreteCoordinates getPlayerSpawnPosition() { return new DiscreteCoordinates(15,15); }
    @Override public String getTitle() { return "Paradise"; }
}
