package ch.epfl.cs107.icslime;

import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.window.Window;

import static ch.epfl.cs107.icslime.KeyBindings.*;
import static ch.epfl.cs107.play.math.Orientation.DOWN;

public final class ICSlime extends AreaGame {

    @Override
    public String getTitle() {
        return "ICSlime";
    }

    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            // TODO: complete
            return true;
        }
        return false;
    }

    @Override
    public void update(float deltaTime) {
        Keyboard keyboard = getWindow().getKeyboard();

        // TODO: complete
    }

}
