package ch.epfl.cs107.icslime.actor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import ch.epfl.cs107.icslime.actor.Monster.MonsterStrength;
import ch.epfl.cs107.icslime.actor.harmful.MonsterType;
import ch.epfl.cs107.icslime.actor.util.RandomGenerator;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

/** Déclenche une seule vague de monstres à l'activation de son signal. */
public final class MonsterWave extends AreaEntity implements Logic {
    public enum Difficulty { EASY, MEDIUM, HARD }
    private final Logic trigger;
    private final Difficulty difficulty;
    private final int radius;
    private final List<Monster> monsters=new ArrayList<>();
    private boolean triggered;
    private boolean defeated;

    public MonsterWave(Area area, DiscreteCoordinates position, Logic trigger, Difficulty difficulty, int radius) {
        super(area, Orientation.DOWN, position);
        if(trigger==null || difficulty==null || radius<0) throw new IllegalArgumentException("Paramètres de vague invalides");
        this.trigger=trigger; this.difficulty=difficulty; this.radius=radius;
    }
    @Override public void update(float deltaTime) {
        if(!triggered && trigger.isOn()) {
            triggered=true;
            spawnWave();
            defeated=monsters.isEmpty();
        }
        if(triggered && !defeated) {
            monsters.removeIf(m -> !m.isAlive());
            defeated=monsters.isEmpty();
        }
    }
    private void spawnWave() {
        int weak=0, medium=0, strong=0;
        switch(difficulty) {
            case EASY -> { weak=2; medium=1; }
            case MEDIUM -> { weak=1; medium=2; }
            case HARD -> { medium=2; strong=2; }
        }

        // Une seule réserve de cases est partagée par tous les types de monstres.
        // Une case choisie ou refusée est retirée : aucun chevauchement entre monstres.
        List<DiscreteCoordinates> candidates=new ArrayList<>();
        DiscreteCoordinates center=getCurrentMainCellCoordinates();
        for(int dx=-radius;dx<=radius;dx++) {
            for(int dy=-radius;dy<=radius;dy++) {
                candidates.add(center.jump(dx,dy));
            }
        }
        spawn(MonsterStrength.WEAK, weak, candidates);
        spawn(MonsterStrength.MID, medium, candidates);
        spawn(MonsterStrength.STRONG, strong, candidates);
        defeated=monsters.isEmpty();
    }

    private void spawn(MonsterStrength strength, int count, List<DiscreteCoordinates> candidates) {
        for(int i=0;i<count && !candidates.isEmpty();i++) {
            boolean placed=false;
            while(!candidates.isEmpty() && !placed) {
                int index=RandomGenerator.RANDOM.nextInt(candidates.size());
                DiscreteCoordinates candidate=candidates.remove(index);
                Monster monster=new Monster(getOwnerArea(),candidate,
                        RandomGenerator.randomEnumValue(Orientation.class),
                        RandomGenerator.randomEnumValue(MonsterType.class),strength);
                if(getOwnerArea().canEnterAreaCells(monster,monster.getCurrentCells())) {
                    getOwnerArea().registerActor(monster);
                    monsters.add(monster);
                    placed=true;
                }
            }
        }
    }
    public boolean hasBeenTriggered() { return triggered; }
    public boolean isDefeated() { return defeated; }
    public List<Monster> getMonstersSnapshot() { return Collections.unmodifiableList(new ArrayList<>(monsters)); }
    @Override public boolean isOn() { return triggered && !defeated; }
    @Override public boolean isOff() { return !isOn(); }
    @Override public float getIntensity() { return isOn()?1f:0f; }
    @Override public List<DiscreteCoordinates> getCurrentCells() { return List.of(getCurrentMainCellCoordinates()); }
    @Override public boolean takeCellSpace() { return false; }
    @Override public boolean isCellInteractable() { return false; }
    @Override public boolean isViewInteractable() { return false; }
    @Override public void acceptInteraction(AreaInteractionVisitor visitor, boolean isCellInteraction) { }
    @Override public void draw(Canvas canvas) { }
}
