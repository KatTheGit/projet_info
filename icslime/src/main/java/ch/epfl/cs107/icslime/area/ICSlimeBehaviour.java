package ch.epfl.cs107.icslime.area;

import java.util.Set;

import ch.epfl.cs107.icslime.actor.FragmentedActor;
import ch.epfl.cs107.icslime.actor.SoftBody;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.AreaBehavior;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.window.Window;

/**
 * 
 * This class is used by most of the rest of the code (it is set as the behaviour
 * for our area in {@link ICSlimeArea}) as it implements new behaviours useful
 * to this game. Notably, the cells for our own maps and new canEnter behaviour modified
 * to handle {@link SoftBody} objects as intended.
 */
public class ICSlimeBehaviour extends AreaBehavior {

    // CLASS CONSTRUCTOR for areabehaviour
    public ICSlimeBehaviour(Window window, String name) {
        super(window, name);
        int height = getHeight();
        int width = getWidth();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                ICSlimeCellType color = ICSlimeCellType.toType(getRGB(height - 1 - y, x));
                setCell(x, y, new ICSlimeCell(x, y, color));
            }
        }
    }

    
    public class ICSlimeCell extends Cell {
        private final ICSlimeCellType type;


        // constructor of a cell
        public ICSlimeCell(int x, int y, ICSlimeCellType type) {
            super(x, y); //accesses superclass ("Cell", I think)
            this.type = type;
        }

        // method definitions necessary (i hate java)
        @Override
        protected boolean canLeave(Interactable entity) {
            return true;
        }

        @Override
        protected boolean canEnter(Interactable entity) {
            // default walkability check
            boolean isWalkable = type.isWalkable;


            // another check to see if anyone is in the cell
            Set<Interactable> entities = super.entities;
            // iterate through entities
            for (Interactable entity_in_cell : entities) {
                // of both take cell space
                if (entity_in_cell.takeCellSpace() && entity.takeCellSpace()) {
                    // override is walkable to false
                    isWalkable = false;
                    
                    // however, this is untrue if either is a softbody and the other
                    // is a fragmented character
                    if (entity instanceof SoftBody && entity_in_cell instanceof FragmentedActor
                     || entity instanceof FragmentedActor && entity_in_cell instanceof SoftBody
                     || entity instanceof SoftBody && entity_in_cell instanceof SoftBody) {
                        isWalkable = true;
                    }
                }
            }
            return isWalkable;
        }

        @Override
        public boolean isCellInteractable() {
            return true;
        }

        @Override
        public boolean isViewInteractable() {
            return false;
        }

        @Override
        public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        }
        
        
    }


    public enum ICSlimeCellType {
        //https://stackoverflow.com/questions/25761438/understanding-bufferedimage-getrgb-output-values
        NONE (0, false),
        GROUND (0xFF000000 , true),
        WALL(-14112955, false),
        HOLE (0xFFFF0000 , true),
        NULL(0, false),
        ;

        final int type;
        final boolean isWalkable;

        // this is a constructor
        ICSlimeCellType(int type, boolean isWalkable) {
            this.type = type;
            this.isWalkable = isWalkable;
        }

        public static ICSlimeCellType toType(int type) {
            for (ICSlimeCellType ict : ICSlimeCellType.values()) {
                if (ict.type == type)
                    return ict;
            }
            // When you add a new color, you can print the int value here before assign it to a type
            System.out.println(type);
            return NULL;
        }
    }
}
