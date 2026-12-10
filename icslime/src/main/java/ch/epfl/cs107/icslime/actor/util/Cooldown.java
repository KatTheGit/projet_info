package ch.epfl.cs107.icslime.actor.util;
/**
 * A simple timer used to space out recurring actions (attacks, idle moves,
 * status effects, etc.) in the game loop.
 *
 * <p>The cooldown accumulates elapsed time through {@link #ready(float)}.
 * Once the accumulated time reaches the configured duration, the cooldown
 * signals that it is ready and automatically restarts from zero.</p>
 *
 * <p>Typical usage, called once per update:</p>
 * <pre>{@code
 * Cooldown idleCooldown = new Cooldown(2f);
 * ...
 * if (idleCooldown.ready(deltaTime)) {
 *     // the action can be triggered
 * }
 * }</pre>
 *
 * Pour des motifs pédagogique le commentaire est aussi donné en français:
 * Un compteur simple servant à espacer des actions récurrentes (attaques,
 * déplacements au repos, effets de statut, etc.) dans la boucle de jeu.
 *
 * <p>Le cooldown accumule le temps écoulé via {@link #ready(float)}.
 * Dès que le temps accumulé atteint la durée configurée, le cooldown
 * indique qu'il est prêt et repart automatiquement de zéro.</p>
 *
 * <p>Utilisation typique, à appeler une fois par mise à jour :</p>
 * <pre>{@code
 * Cooldown idleCooldown = new Cooldown(2f);
 * ...
 * if (idleCooldown.ready(deltaTime)) {
 *     // l'action peut être déclenchée
 * }
 * }</pre>
 */
public final class Cooldown {
    private final float duration;
    private float time = 0f;

    public Cooldown(float duration) {
        this.duration = duration;
    }

    public boolean ready(float deltaTime) {
        time += deltaTime;
        if (time >= duration) {
            time = 0f;
            return true;
        }
        return false;
    }

    public void reset() {
        time = 0f;
    }

    public float getTime() {
        return time;
    }

}
