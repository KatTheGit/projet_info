package ch.epfl.cs107.icslime.area;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import ch.epfl.cs107.icslime.actor.FragmentType;
import ch.epfl.cs107.icslime.actor.collectable.Coin;
import ch.epfl.cs107.icslime.actor.collectable.Fragment;
import ch.epfl.cs107.icslime.actor.obstacles.Block;
import ch.epfl.cs107.icslime.actor.obstacles.Stone;
import ch.epfl.cs107.icslime.actor.obstacles.StructuralObstacle;
import ch.epfl.cs107.play.data.json.JSONArray;
import ch.epfl.cs107.play.data.json.JSONObject;
import ch.epfl.cs107.play.data.json.JSONParser;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

/** Chargement des acteurs et du point de départ depuis configs/*.json (section 5.2). */
public final class ICSlimeConfigLoader {
    private ICSlimeConfigLoader() {}

    public static JSONObject read(String configName) {
        String name=configName.endsWith(".json")?configName:configName+".json";
        String[] candidates={"icslime/src/main/resources/configs/"+name,
                "src/main/resources/configs/"+name,
                "resources/configs/"+name};
        for(String candidate:candidates) if(Files.exists(Path.of(candidate)))
            return (JSONObject) JSONParser.readJSONFromFile(candidate);
        throw new IllegalStateException("Configuration JSON introuvable : "+name+". Chemins testés : "+String.join(", ",candidates));
    }

    public static DiscreteCoordinates getPlayerSpawn(JSONObject config) {
        JSONObject spawn=config.getObject("player_spawn");
        return new DiscreteCoordinates(spawn.getInt("x"),spawn.getInt("y"));
    }

    /** Ajoute les acteurs déclarés par terrain/legend. Les lignes JSON sont lues de haut en bas. */
    public static void populate(ICSlimeArea area, JSONObject config) {
        JSONObject terrainSpawn=config.getObject("terrain_spawn");
        JSONObject legend=config.getObject("legend");
        JSONArray terrain=config.getArray("terrain");
        int baseX=terrainSpawn.getInt("x"), baseY=terrainSpawn.getInt("y");
        for(int row=0;row<terrain.size();row++) {
            String line=terrain.getString(row);
            for(int col=0;col<line.length();col++) {
                String key=String.valueOf(line.charAt(col));
                if(!legend.containsKey(key)) continue;
                String actor=legend.getString(key);
                int x=baseX+col, y=baseY+(terrain.size()-1-row);
                DiscreteCoordinates p=new DiscreteCoordinates(x,y);
                if(actor.equals("floor") || actor.equals(".")) continue;
                if(actor.equals("stone") || actor.equals("s")) area.registerActor(new Stone(area,p));
                else if(actor.equals("block") || actor.equals("b")) area.registerActor(new Block(area,p));
                else if(actor.equals("blue") || actor.equals("B")) area.registerActor(new Fragment(area,p,FragmentType.BLUE));
                else if(actor.equals("green") || actor.equals("G")) area.registerActor(new Fragment(area,p,FragmentType.GREEN));
                else if(actor.equals("red") || actor.equals("R")) area.registerActor(new Fragment(area,p,FragmentType.RED));
                else if(actor.equals("coin") || actor.equals("c")) area.registerActor(new Coin(area,p));
                else if(actor.startsWith("rock_")) addStructure(area,p,StructuralObstacle.Type.ROCK,actor.substring(5));
                else if(actor.startsWith("tree_")) addStructure(area,p,StructuralObstacle.Type.TREE,actor.substring(5));
                else if(actor.startsWith("bush_")) addStructure(area,p,StructuralObstacle.Type.BUSH,actor.substring(5));
                else if(actor.startsWith("igloo_")) addStructure(area,p,StructuralObstacle.Type.IGLOO,actor.substring(5));
                else if(actor.startsWith("mountain_")) addStructure(area,p,StructuralObstacle.Type.MOUNTAIN,actor.substring(9));
                else throw new IllegalArgumentException("Type d'acteur JSON non reconnu : "+actor);
            }
        }
    }
    private static void addStructure(ICSlimeArea area, DiscreteCoordinates p, StructuralObstacle.Type type, String index) {
        int spriteIndex;
        try { spriteIndex=Integer.parseInt(index); }
        catch(NumberFormatException e) { throw new IllegalArgumentException("Indice de sprite invalide : "+index,e); }
        area.registerActor(new StructuralObstacle(area,p,type,spriteIndex));
    }
}
