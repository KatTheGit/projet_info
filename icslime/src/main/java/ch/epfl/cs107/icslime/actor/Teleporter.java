package ch.epfl.cs107.icslime.actor;
import java.util.ArrayList;
import java.util.List;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

/** Porte carrée animée servant au déplacement entre deux aires. */
public final class Teleporter extends Door {
    private final int width, height;
    private final Animation animation;
    public Teleporter(Area area, DiscreteCoordinates position, int width, int height,
                      String destination, DiscreteCoordinates arrival, Logic signal) {
        super(area, position, destination, arrival, signal, extraCells(position,width,height));
        if (width<1 || height<1) throw new IllegalArgumentException("Taille invalide");
        this.width=width; this.height=height;
        animation=new Animation("icslime/portal", 8, width, height, this, 32, 32, 4, true);
    }
    private static List<DiscreteCoordinates> extraCells(DiscreteCoordinates p,int w,int h) {
        List<DiscreteCoordinates> cells=new ArrayList<>();
        for(int x=0;x<w;x++) for(int y=0;y<h;y++)
            if(x!=0 || y!=0) cells.add(p.jump(x,y));
        return cells;
    }
    @Override public void update(float deltaTime) {
        // Interroge le signal à chaque frame afin que PersistentSignal mémorise
        // l'instant où les deux plaques sont simultanément activées.
        isOpen();
        animation.update(deltaTime);
    }
    @Override public void draw(Canvas canvas) { if(isOpen()) animation.draw(canvas); }
}
