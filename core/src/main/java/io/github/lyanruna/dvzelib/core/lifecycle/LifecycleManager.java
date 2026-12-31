package io.github.lyanruna.dvzelib.core.lifecycle;

import io.github.lyanruna.dvzelib.api.lifecycle.Lifecycle;
import io.github.lyanruna.dvzelib.common.resource.ResourceScope;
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
    private final ResourceScope scope = new ResourceScope();

    private State state = State.NEW;

    public void register(Lifecycle lifecycle) {
        Objects.requireNonNull(lifecycle);
        Checks.state(state == State.NEW, "Lifecycle registration is only allowed in the NEW state");
        lifecycles.add(lifecycle);
    }

    public void enable() {
        Checks.state(state == State.NEW, "Lifecycle enabling is only allowed in the NEW state");
        state = State.ENABLING;

        try {
            for (Lifecycle lifecycle : lifecycles) {
                scope.own(lifecycle);
                lifecycle.enable();
            }

            state = State.ENABLED;
        } catch (RuntimeException exception) {
            try {
                cleanup();
            } catch (RuntimeException cleanupFailure) {
                exception.addSuppressed(cleanupFailure);
            }

            throw exception;
        }
    }

    public boolean isEnabled() {
        return state == State.ENABLED;
    }

    private void cleanup() {
        state = State.CLOSING;

        try {
            scope.close();
        } finally {
            state = State.CLOSED;
        }
    }

    @Override
    public void close() {
        Checks.state(state != State.ENABLING, "Cannot close lifecycle manager when it is trying to enable itself");
        if (state == State.CLOSING || state == State.CLOSED) return;
        cleanup();
    }

}
