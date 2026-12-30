package io.github.lyanruna.dvzelib.common.key;

import io.github.lyanruna.dvzelib.common.validation.Checks;

import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

public record Key(String namespace, String value) {

    private static final Pattern NAMESPACE_PATTERN = Pattern.compile("[a-z0-9_.-]+");
    private static final Pattern VALUE_PATTERN = Pattern.compile("[a-z0-9_./-]+");

    public Key {
        Objects.requireNonNull(namespace);
        Objects.requireNonNull(value);

        Checks.argument(NAMESPACE_PATTERN.matcher(namespace).matches(), "Invalid namespace:" + namespace);
        Checks.argument(VALUE_PATTERN.matcher(value).matches(), "Invalid value: " + value);
    }

    public static Key of(String namespace, String value) {
        return new Key(namespace, value);
    }

    public static Key parse(String input) {
        Objects.requireNonNull(input);

        int separator = input.indexOf(':');
        Checks.argument(separator >= 0, () -> "Missing separator in key: " + input);

        return new Key(input.substring(0, separator), input.substring(separator + 1));
    }

    public static Optional<Key> tryParse(String input) {
        try {
            return Optional.of(parse(input));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    @Override
    public String toString() {
        return namespace + ":" + value;
    }

}
