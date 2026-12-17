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
    /**
     * For interaction with ICSlimeCells.
     * 
     * 
     * @param cell
     * @param isCellInteraction
     */
    default void interactWith(ICSlimeBehaviour.ICSlimeCell cell, boolean isCellInteraction) {}
    
    /**
     * For interaction with players.
     * 
     * 
     * @param player
     * @param isCellInteraction
     */
    default void interactWith(ICSlimePlayer player, boolean isCellInteraction) {}
    /**
     * For interaction with pressure plates
     * 
     * 
     * @param plate
     * @param isCellInteraction
     */
    default void interactWith(PressurePlate plate, boolean isCellInteraction) {}
    /**
     * For interaction with teleporters
     * 
     * 
     * @param teleporter
     * @param isCellInteraction
     */
    default void interactWith(Teleporter teleporter, boolean isCellInteraction) {}
    /**
     * For interactions with doors.
     * 
     * 
     * @param door
     * @param isCellInteraction
     */
    default void interactWith(Door door, boolean isCellInteraction) {}
    /**
     * For interactions with blocks.
     * 
     * @param block
     * @param isCellInteraction
     */
    default void interactWith(Block block, boolean isCellInteraction) {}
}
