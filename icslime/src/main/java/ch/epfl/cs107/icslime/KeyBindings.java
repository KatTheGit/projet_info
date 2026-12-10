package ch.epfl.cs107.icslime;

import ch.epfl.cs107.icslime.actor.FragmentType;
import ch.epfl.cs107.play.math.Orientation;

import static ch.epfl.cs107.play.window.Keyboard.*;

public final class KeyBindings {

    public static final PlayerKeyBindings PLAYER_AZERTY = new PlayerKeyBindings(Z, Q, S, D, J, R, G, B);
    public static final PlayerKeyBindings PLAYER_QWERT = new PlayerKeyBindings(W, A, S, D, J, R, G, B);

    public static final int RESET_GAME = E;
    public static final int PAUSE_GAME = P;
    public static final int SPAWN_MONSTER = M;
    public static final int NEXT_SLIME_TYPE = T;

    private KeyBindings() {
    }

    public static PlayerKeyBindings playerKeyBindings(boolean azerty) {
        return azerty ? PLAYER_AZERTY : PLAYER_QWERT;
    }

    public static final class PlayerKeyBindings {
        private final int up;
        private final int left;
        private final int down;
        private final int right;
        private final int attack;
        private final int throwRed;
        private final int throwGreen;
        private final int throwBlue;

        public PlayerKeyBindings(int up,
                                 int left,
                                 int down,
                                 int right,
                                 int attack,
                                 int throwRed,
                                 int throwGreen,
                                 int throwBlue) {
            this.up = up;
            this.left = left;
            this.down = down;
            this.right = right;
            this.attack = attack;
            this.throwRed = throwRed;
            this.throwGreen = throwGreen;
            this.throwBlue = throwBlue;
        }

        public int attack() {
            return attack;
        }

        public int moveKey(Orientation orientation) {
            return switch (orientation) {
                case UP -> up;
                case RIGHT -> right;
                case DOWN -> down;
                case LEFT -> left;
            };
        }

        public int throwKey(FragmentType type) {
            return switch (type) {
                case RED -> throwRed;
                case GREEN -> throwGreen;
                case BLUE -> throwBlue;
            };
        }

    }
}
