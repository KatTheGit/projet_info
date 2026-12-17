package ch.epfl.cs107.icslime;

import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.window.Window;
import ch.epfl.cs107.icslime.actor.ICSlimePlayer;
import ch.epfl.cs107.icslime.area.ICSlimeArea;
import ch.epfl.cs107.icslime.area.maps.DarkAnteroom;
import ch.epfl.cs107.icslime.area.maps.DiamondLand;
import ch.epfl.cs107.icslime.actor.Door;

public final class ICSlime extends AreaGame {
    private ICSlimePlayer player;

    private int RESET_GAME = KeyBindings.RESET_GAME;

    @Override
    public String getTitle() {
        return "ICSlime";
    }

    private void createAreas() {
        addArea(new DarkAnteroom());
        addArea(new DiamondLand());
    }
    private void initArea(String areaKey) {
        ICSlimeArea area = (ICSlimeArea) setCurrentArea(areaKey, true);
        DiscreteCoordinates coords = area.getPlayerSpawnPosition();
        player = new ICSlimePlayer(area, Orientation.DOWN, coords);
        area.registerActor(player);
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

        Door door = player.consumePendingDoor();
        if (door != null && door.isOpen()) {
            ICSlimeArea destination = (ICSlimeArea) setCurrentArea(door.getDestination(), false);
            if (destination != null) player.transferTo(destination, door.getArrival());
        }

        Keyboard keyboard = getWindow().getKeyboard();
        if (keyboard.get(RESET_GAME).isPressed()) {
            System.out.println("GAME RESET");
            this.begin(getWindow(), getFileSystem());
        }
        
    }

}
