package ch.epfl.cs107.icmaze.actor.object;

import ch.epfl.cs107.icmaze.actor.util.Cooldown;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.data.json.JSONArray;
import ch.epfl.cs107.play.data.json.JSONObject;
import ch.epfl.cs107.play.data.json.JSONParser;
import ch.epfl.cs107.play.data.json.JSONValue;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.List;

/**
 * Rock Actor which allows for video rendering, using a prebuilt json file (Built with {@link ch.epfl.cs107.GenerateVideo})
 */
public class BadRock extends Rock {
    // since it is static, there is one instance, and we don't have to parse the (huge) JSON file more than once
    static JSONObject rockTimingsJSON = JSONParser.readJSONFromFile("icmaze/src/main/resources/data/bad-apple.json");

    List<Float> cooldowns;
    int currentCooldown = 0;

    Cooldown switchColorCooldown = new Cooldown(0f);

    final String xKey;
    final String yKey;

    /**
     * Rock constructor, creates a rock with a sprite object, the default orientation of a rock is downwards
     *
     * @param area     (Area): Owner area. Not null
     * @param position (DiscreteCoordinate): Initial position of the entity in the Area. Not null
     */
    public BadRock(Area area, DiscreteCoordinates position) {
        super(area, position.jump(1, 1));

        xKey = Integer.toString(position.x);
        yKey = Integer.toString(31 - position.y);

        cooldowns = new ArrayList<Float>();

        loadTimingsFromJson();

        switchColorCooldown = getCurrentCooldown(0f);

        // The "pixels" are black by default
        setCanDraw(false);
    }

    /**
     * Whether this takes cell space
     * @return {@literal boolean} -> always false
     */
    @Override
    public boolean takeCellSpace() {
        return false;
    }

    /**
     * Draws the rock sprite depending on the current state -- canDraw() function
     * @param canvas target, not null
     */
    @Override
    public void draw(Canvas canvas) {
        if (canDraw())
            rockSprite.draw(canvas);

        if (isDead())
            super.draw(canvas);
    }

    /**
     * Update the graphics of the pixel rock. Switches state if the cooldown is elapsed
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     */
    @Override
    public void update(float deltaTime) {
        float margin = Math.min(switchColorCooldown.getRemainingTime() - deltaTime, 0f);

        if (switchColorCooldown.ready(deltaTime)) {
            nextCooldown(margin);
            this.setCanDraw(!canDraw());
        }

        super.update(deltaTime);
    }

    /**
     * Loads the timings in seconds (float) for this pixel out of the common static JSON file
     */
    void loadTimingsFromJson() {
        JSONObject obj = rockTimingsJSON;

        JSONValue val = obj.get(xKey);

        if (val instanceof JSONObject v) {
            JSONValue t = v.get(yKey);
            if (t instanceof JSONArray timingsArray) {
                for (int i = 0; i < timingsArray.size(); i++) {
                    JSONValue jsonTimingValue = timingsArray.get(i);
                    int intTimingValue = Integer.parseInt(jsonTimingValue.toString());

                    float cooldownTimingValue = intTimingValue / 30f;
                    cooldowns.add(cooldownTimingValue);
                }
            }
        }
    }

    /**
     * generate a new cooldown object that will determine when we switch draw states
     * @param delta {@literal float} -> the margin of error (of the previous cooldown)
     * @return {@link Cooldown} -> the new cooldown object that will determine when we switch states
     */
    Cooldown getCurrentCooldown(float delta) {
        if (currentCooldown < cooldowns.toArray().length)
            return new Cooldown(cooldowns.get(currentCooldown) - Math.abs(delta));

        getHealth().decrease(getMaxHealth());

        return new Cooldown(999f); // we have to generate a new cooldown nonetheless, this is a placeholder
    }

    /**
     * Generate the next cooldown object in the sequence, accounting for any margin of error caused by deltaTime
     * @param delta {@literal float} -> the margin of error caused by over-decrementing deltatime
     */
    void nextCooldown(float delta) {
        currentCooldown++;
        switchColorCooldown = getCurrentCooldown(delta);
    }

    /**
     * Can we draw this rock ?
     * @return {@literal boolean} -> depending on the current state we are in
     */
    @Override
    public boolean canDraw() {
        return drawSprite;
    }

    /**
     * @return is the actor interactable on actor's cell
     */
    @Override
    public boolean isCellInteractable() {
        return false;
    }

    /**
     * @return : whether the actor adjacently interactable
     */
    @Override
    public boolean isViewInteractable() {
        return false;
    }
}
