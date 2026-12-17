package ch.epfl.cs107.icslime.area;
import ch.epfl.cs107.play.window.Window;
public interface GenerationMode {
    ICSlimeBehaviour buildBehavior(Window window, String areaTitle);
}
