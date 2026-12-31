package io.github.lyanruna.dvzelib.core.lifecycle;

import io.github.lyanruna.dvzelib.api.lifecycle.Lifecycle;
import io.github.lyanruna.dvzelib.common.validation.Checks;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class LifecycleManager implements AutoCloseable {

    private enum State {
        NEW,
        ENABLING,
        ENABLED,
        CLOSING,
        CLOSED,
    }

    private final List<Lifecycle> lifecycles = new ArrayList<>();
    private State state = State.NEW;

    public void register(Lifecycle lifecycle) {
        Objects.requireNonNull(lifecycle);
        Checks.state(state == State.NEW, "Cannot register a lifecycle to lifecycle manager after it has tried to enabling or closing itself");
        lifecycles.add(lifecycle);
    }

    public void enable() {
        Checks.state(state == State.NEW, "Cannot enable lifecycle manager after it has tried to enabling or closing itself");
        state = State.ENABLING;

        for (Lifecycle lifecycle : lifecycles) {
            lifecycle.enable();
        }

        state = State.ENABLED;
    }

    public boolean isEnabled() {
        return state == State.ENABLED;
    }

    @Override
    public void close() {
        Checks.state(state != State.ENABLING, "Cannot close lifecycle manager when it is trying to enable itself");
        if (state == State.CLOSING || state == State.CLOSED) return;

        for (Lifecycle lifecycle : lifecycles.reversed()) {
            lifecycle.disable();
        }
    }

}
