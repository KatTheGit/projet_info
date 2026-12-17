package ch.epfl.cs107.icslime.area;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Window;
import ch.epfl.cs107.play.data.json.JSONObject;
import java.util.ArrayList;
import java.util.List;
import ch.epfl.cs107.icslime.actor.Teleporter;

/** Aire de jeu ICSlime : grille image, grille procédurale et/ou configuration JSON. */
public abstract class ICSlimeArea extends Area {
    public static final float DEFAULT_SCALE_FACTOR=26f;
    private final String configName;
    private final GenerationMode generationMode;
    private JSONObject configuration;
    private final List<Teleporter> teleporters=new ArrayList<>();

    protected ICSlimeArea() { this(null,null); }
    protected ICSlimeArea(GenerationMode generationMode) { this(null,generationMode); }
    protected ICSlimeArea(String configName, GenerationMode generationMode) {
        this.configName=configName;
        this.generationMode=generationMode;
    }

    protected abstract void createArea();

    public DiscreteCoordinates getPlayerSpawnPosition() {
        if(configuration!=null) return ICSlimeConfigLoader.getPlayerSpawn(configuration);
        return new DiscreteCoordinates(6,3);
    }
    protected final JSONObject getConfiguration() { return configuration; }
    protected final void addTeleporter(Teleporter teleporter) {
        teleporters.add(teleporter);
        registerActor(teleporter);
    }
    public final Teleporter getOpenTeleporterFor(List<DiscreteCoordinates> playerCells) {
        for(Teleporter t:teleporters) if(t.isOpen() && t.getCurrentCells().stream().anyMatch(playerCells::contains)) return t;
        return null;
    }

    @Override public boolean begin(Window window, FileSystem fileSystem) {
        if(!super.begin(window,fileSystem)) return false;
        teleporters.clear();
        configuration=null;
        ICSlimeBehaviour behavior = generationMode!=null
                ? generationMode.buildBehavior(window,getTitle())
                : new ICSlimeBehaviour(window,getTitle());
        setBehavior(behavior);
        if(configName!=null) configuration=ICSlimeConfigLoader.read(configName);
        createArea();
        if(configuration!=null) ICSlimeConfigLoader.populate(this,configuration);
        if(generationMode!=null) behavior.registerCellActors(this);
        return true;
    }
    @Override public final float getCameraScaleFactor() { return DEFAULT_SCALE_FACTOR; }
    @Override public boolean isViewCentered() { return true; }
}
