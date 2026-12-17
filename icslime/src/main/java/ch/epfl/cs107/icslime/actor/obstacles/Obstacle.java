package ch.epfl.cs107.icslime.actor.obstacles;

import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

import java.util.ArrayList;
import java.util.List;

import static ch.epfl.cs107.play.math.Orientation.DOWN;

/**
 * Abstract definition of an obstacle of variable size.
 * 
 */
public abstract class Obstacle extends MovableAreaEntity {
    protected int width;
    protected int height;
    Obstacle(Area area, DiscreteCoordinates position, int width, int height) {
        super(area, DOWN, position);
        this.width = width;
        this.height = height;
        //getOwnerArea().enterAreaCells(this, getCurrentCells());
    }
    Obstacle(Area area, DiscreteCoordinates position) {
        this(area, position, 1, 1);
    }
    /**
     * Overridden to take into account its size.
     * 
     * @see ch.epfl.cs107.play.areagame.actor.Interactable#getCurrentCells()
     */
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
            int height = this.getHeight();
            int width = this.getWidth();
            List<DiscreteCoordinates> currentCells = new ArrayList<DiscreteCoordinates>();
            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    currentCells.add(getCurrentMainCellCoordinates().jump(x, y));
                }
            }
            return currentCells;
    }
    /**
     * 
     * @return (int) width of the obstacle in tiles
     */
    public int getWidth() {
        return width;
    }
    /**
     * 
     * @return (int) height of the obstacle in tiles
     */
    public int getHeight() {
        return height;
    }

    /**
     * Removes itself from its owner's area.
     */
    void remove() {
        this.getOwnerArea().unregisterActor(this);
    }
    @Override
    public boolean isCellInteractable() {
        return true;
    }
    @Override
    public boolean isViewInteractable() {
        return true;
    }
    @Override
    public boolean takeCellSpace() {
        return true;
    }
    

}