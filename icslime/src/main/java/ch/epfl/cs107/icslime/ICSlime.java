package ch.epfl.cs107.icslime;

import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.window.Window;

import static ch.epfl.cs107.icslime.KeyBindings.*;
import static ch.epfl.cs107.play.math.Orientation.DOWN;

import ch.epfl.cs107.icslime.actor.ICSlimePlayer;
import ch.epfl.cs107.icslime.area.ICSlimeArea;
import ch.epfl.cs107.icslime.area.maps.DarkAnteroom;

public final class ICSlime extends AreaGame {
    //private final String[] areas = {"DarkAnteRoom"};
    private ICSlimePlayer player;



    @Override
    public String getTitle() {
        return "ICSlime";
    }

    private void createAreas() {
        addArea(new DarkAnteroom());
    }
    private void initArea(String areaKey) {
        ICSlimeArea area = (ICSlimeArea) setCurrentArea(areaKey, true);
        DiscreteCoordinates coords = area.getPlayerSpawnPosition();
        player = new ICSlimePlayer(area, Orientation.DOWN, coords);
        //player = new GhostPlayer(area, Orientation.DOWN, coords, "ghost.1");
        //player.enterArea(area, coords);
        //player.centerCamera();
    }

    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            createAreas();
            initArea("DarkAnteroom");
            return true;
        }
        return false;
    }

    @Override
    public void update(float deltaTime) {
        // run the normal function from AreaGame to update the game
        super.update(deltaTime);
        player.update(deltaTime);
        player.draw(getWindow());

        // our own things to put in update
        Keyboard keyboard = getWindow().getKeyboard();

        
    }

}
