package ch.epfl.cs107.icslime.handler;
import ch.epfl.cs107.icslime.area.ICSlimeBehaviour;
import ch.epfl.cs107.icslime.actor.ICSlimePlayer;
import ch.epfl.cs107.icslime.actor.obstacles.Block;
import ch.epfl.cs107.icslime.actor.PressurePlate;
import ch.epfl.cs107.icslime.actor.Teleporter;
import ch.epfl.cs107.icslime.actor.Door;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;

/** Visiteur des interactions propres au jeu ICSlime. */
public interface ICSlimeInteractionHandler extends AreaInteractionVisitor {
    default void interactWith(ICSlimeBehaviour.ICSlimeCell cell, boolean isCellInteraction) {}
    default void interactWith(ICSlimePlayer player, boolean isCellInteraction) {}
    default void interactWith(PressurePlate plate, boolean isCellInteraction) {}
    default void interactWith(Teleporter teleporter, boolean isCellInteraction) {}
    default void interactWith(Door door, boolean isCellInteraction) {}
    default void interactWith(Block block, boolean isCellInteraction) {}
}
