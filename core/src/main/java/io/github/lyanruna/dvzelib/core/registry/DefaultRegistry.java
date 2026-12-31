package io.github.lyanruna.dvzelib.core.registry;

import io.github.lyanruna.dvzelib.api.registry.Registry;
import io.github.lyanruna.dvzelib.common.key.Key;
import io.github.lyanruna.dvzelib.common.validation.Checks;

import java.util.*;

public final class DefaultRegistry<T> implements Registry<T> {

    private final Map<Key, T> data = new LinkedHashMap<>();
    private boolean frozen = false;

    @Override
    public void register(Key key, T value) {
        Objects.requireNonNull(key);
        Objects.requireNonNull(value);
        Checks.state(!frozen, "The registry is frozen");
        Checks.argument(!data.containsKey(key), "Duplicate key: " + key);
        data.put(key, value);
    }

    @Override
    public Optional<T> unregister(Key key) {
        Objects.requireNonNull(key);
        Checks.state(!frozen, "The registry is frozen");
        return Optional.ofNullable(data.remove(key));
    }

    @Override
    public Optional<T> get(Key key) {
        Objects.requireNonNull(key);
        return Optional.ofNullable(data.get(key));
    }

    @Override
    public boolean contains(Key key) {
        Objects.requireNonNull(key);
        return data.containsKey(key);
    }

    @Override
    public Set<Key> keys() {
        return Collections.unmodifiableSet(data.keySet());
    }

    @Override
    public Collection<T> values() {
        return Collections.unmodifiableCollection(data.values());
    }

    @Override
    public int size() {
        return data.size();
    }

    @Override
    public void freeze() {
        frozen = true;
    }

    @Override
    public boolean isFrozen() {
        return frozen;
    }

}
