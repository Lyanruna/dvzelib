package io.github.lyanruna.dvzelib.common.validation;

import java.util.function.Supplier;

public final class Checks {

    private Checks() {}

    public static void argument(boolean condition, String message) {
        if (!condition) {
            throw new IllegalArgumentException(message);
        }
    }

    public static void argument(boolean condition, Supplier<String> message) {
        if (!condition) {
            throw new IllegalArgumentException(message.get());
        }
    }

    public static void state(boolean condition, String message) {
        if (!condition) {
            throw new IllegalStateException(message);
        }
    }

    public static void state(boolean condition, Supplier<String> message) {
        if (!condition) {
            throw new IllegalStateException(message.get());
        }
    }

    public static void check(boolean condition, Supplier<? extends RuntimeException> exception) {
        if (!condition) {
            throw exception.get();
        }
    }

}
