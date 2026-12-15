package ch.epfl.cs107.icslime.actor.obstacles;

import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.List;

import static ch.epfl.cs107.play.math.Orientation.DOWN;

public abstract class Obstacle extends AreaEntity {
    private int width;
    private int height;
    Obstacle(Area area, DiscreteCoordinates position, int width, int height) {
        super(area, DOWN, position);
        this.width = width;
        this.height = height;
    }
    Obstacle(Area area, DiscreteCoordinates position) {
        this(area, position, 1, 1);
    }
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
            int height = this.getHeight();
            int width = this.getWidth();
            List<DiscreteCoordinates> currentCells = new ArrayList<DiscreteCoordinates>();
            for (int x = 0; x < width; x++) {
                for (int y = 0; x < height; x++) {
                    currentCells.add(getCurrentMainCellCoordinates().jump(x, y));
                }
            }
            return currentCells;
    }
    public int getWidth() {
        return width;
    }
    public int getHeight() {
        return height;
    }

    // removes self
    void remove() {
        this.getOwnerArea().unregisterActor(this);
    }
}