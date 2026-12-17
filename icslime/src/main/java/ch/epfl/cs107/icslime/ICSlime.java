package ch.epfl.cs107.icslime;

import ch.epfl.cs107.icslime.actor.ICSlimePlayer;
import ch.epfl.cs107.icslime.actor.Teleporter;
import ch.epfl.cs107.icslime.area.ICSlimeArea;
import ch.epfl.cs107.icslime.area.maps.Battlefield;
import ch.epfl.cs107.icslime.area.maps.DarkAnteroom;
import ch.epfl.cs107.icslime.area.maps.DiamondLand;
import ch.epfl.cs107.icslime.area.maps.Island;
import ch.epfl.cs107.icslime.area.maps.Paradise;
import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.window.Window;

/** Jeu principal et gestion des transitions entre les aires. */
public final class ICSlime extends AreaGame {
    private ICSlimePlayer player;
    private ICSlimeArea currentArea;
    private static final int RESET_GAME=KeyBindings.RESET_GAME;

    @Override public String getTitle() { return "ICSlime"; }
    private void createAreas() {
        addArea(new DarkAnteroom());
        addArea(new DiamondLand());
        addArea(new Island());
        addArea(new Battlefield());
        addArea(new Paradise());
    }
    private void initArea(String key, DiscreteCoordinates spawn) {
        currentArea=(ICSlimeArea)setCurrentArea(key,true);
        DiscreteCoordinates start=spawn==null?currentArea.getPlayerSpawnPosition():spawn;
        player=new ICSlimePlayer(currentArea,Orientation.DOWN,start);
        currentArea.registerActor(player);
    }
    private void initArea(String key) { initArea(key,null); }

    @Override public boolean begin(Window window, FileSystem fileSystem) {
        if(!super.begin(window,fileSystem)) return false;
        createAreas();
        initArea("DarkAnteroom");
        return true;
    }
    @Override public void update(float deltaTime) {
        super.update(deltaTime);
        Keyboard keyboard=getWindow().getKeyboard();
        if(keyboard.get(RESET_GAME).isPressed()) {
            begin(getWindow(),getFileSystem());
            return;
        }
        // AreaEntity portals are checked centrally because only AreaGame can switch the active area.
        if(player!=null && currentArea!=null) {
            Teleporter portal=currentArea.getOpenTeleporterFor(player.getCurrentCells());
            if(portal!=null) initArea(portal.getDestination(),portal.getArrival());
        }
    }
}
