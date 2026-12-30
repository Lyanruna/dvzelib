package io.github.lyanruna.dvzelib.core.registry;

import io.github.lyanruna.dvzelib.api.registry.Registry;
import io.github.lyanruna.dvzelib.common.key.Key;
import io.github.lyanruna.dvzelib.common.validation.Checks;

import java.util.*;

public class DvzelibRegistry<T> implements Registry<T> {

    private boolean frozen = false;
    private Map<Key, T> data = new HashMap<>();

    @Override
    public void register(Key key, T value) {
        Objects.requireNonNull(key);
        Objects.requireNonNull(value);
        Checks.state(!frozen, "The registry is frozen");
        data.put(key, value);
    }

    @Override
    public Optional<T> unregister(Key key) {
        Objects.requireNonNull(key);
        Checks.state(!frozen, "The registry is frozen");
        Checks.state(data.containsKey(key), "The key doesn't exist in the data");
        return Optional.empty();
    }

    @Override
    public Optional<T> get(Key key) {
        Objects.requireNonNull(key);
        if (data.containsKey(key)) return Optional.of(data.get(key));
        return Optional.empty();
    }

    @Override
    public boolean contains(Key key) {
        Objects.requireNonNull(key);
        return data.containsKey(key);
    }

    @Override
    public Set<Key> keys() {
        return data.keySet();
    }

    @Override
    public Collection<T> values() {
        return data.values();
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
