package ch.epfl.cs107.icslime.area;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Window;

/**
 * A subclass of {@link Area} overriding a few functions for the creation
 * and use of areas for this game.
 */
public abstract class ICSlimeArea extends Area {
    public static final float DEFAULT_SCALE_FACTOR = 13.f;
    private final GenerationMode mode;
    protected ICSlimeArea() { this(null); }
    protected ICSlimeArea(GenerationMode mode) { this.mode = mode; }
    protected abstract void createArea();
    public abstract DiscreteCoordinates getPlayerSpawnPosition();

    /**
     * Callback to initialise the instance of the area
     * @param window (Window): display context. Not null
     * @param fileSystem (FileSystem): given file system. Not null
     * @return true if the area is instantiated correctly, false otherwise
     */
    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            if (mode != null) {
                ICSlimeBehaviour behavior = mode.buildBehavior(window, getTitle());
                setBehavior(behavior);
                behavior.registerCellActors(this);
            } else {
                setBehavior(new ICSlimeBehaviour(window, getTitle()));
            }
            createArea();
            return true;
        }
        return false;
    }
    @Override public final float getCameraScaleFactor() { return 26f; }
    @Override public boolean isViewCentered() { return true; }
}
