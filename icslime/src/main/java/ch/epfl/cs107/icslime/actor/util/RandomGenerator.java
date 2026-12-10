package ch.epfl.cs107.icslime.actor.util;

import java.util.Random;

public final class RandomGenerator {

    public static Random RANDOM = new Random();

    public static <T extends Enum<T>> T randomEnumValue(Class<T> enumClass) {
        T[] constants = enumClass.getEnumConstants();
        return constants[RANDOM.nextInt(constants.length)];
    }

    public static boolean bernoulli(double p) {
        return RANDOM.nextDouble() < p;
    }
}
