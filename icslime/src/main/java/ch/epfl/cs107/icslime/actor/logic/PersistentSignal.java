package ch.epfl.cs107.icslime.actor.logic;

import ch.epfl.cs107.play.signal.logic.Logic;

/**
 * * Class representing a persistent logic signal.
 * The purpose of this class is to ensure that once a signal has been activated,
 * it stays activated indefinitely, regardless of its subsequent state.
 *
 * Pour des motifs pédagogiques le commentaire est donné en français aussi:
 * Classe représentant un signal logique persistant.
 * Le but de cette classe est de garantir qu'une fois qu'un signal s'est activé,
 * il reste activé indéfiniment, quel que soit son état ultérieur.
 *
 */
public final class PersistentSignal implements Logic {
    private final Logic signal;
    private boolean wasOn;

    public PersistentSignal(Logic signal) {
        this.signal = signal;
        this.wasOn = signal.isOn();
    }

    @Override
    public boolean isOn() {
        if (signal.isOn()) {
            wasOn = true;
        }

        return wasOn;
    }

    @Override
    public boolean isOff() {
        return !isOn();
    }
}