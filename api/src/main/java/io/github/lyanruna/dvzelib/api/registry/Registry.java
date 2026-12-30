package io.github.lyanruna.dvzelib.api.registry;

import io.github.lyanruna.dvzelib.common.key.Key;

import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

public interface Registry<T> {

    void register(Key key, T value);
    Optional<T> unregister(Key key);

    Optional<T> get(Key key);
    default T getOrThrow(Key key) {
        return get(key).orElseThrow(() -> new NoSuchElementException("Unknown key: " + key));
    }

    boolean contains(Key key);

    Set<Key> keys();
    Collection<T> values();

    int size();
    default boolean isEmpty() {
        return size() == 0;
    }

    void freeze();
    boolean isFrozen();

}
