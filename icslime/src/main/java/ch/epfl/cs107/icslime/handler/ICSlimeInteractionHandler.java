package ch.epfl.cs107.icslime.handler;

import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;

public interface ICSlimeInteractionHandler extends AreaInteractionVisitor {
    @Override
    default void interactWith(Interactable other, boolean isCellInteraction) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'interactWith'");
    }
}
