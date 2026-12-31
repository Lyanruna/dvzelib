package io.github.lyanruna.dvzelib.common.resource;

import io.github.lyanruna.dvzelib.common.validation.Checks;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

public final class ResourceScope implements AutoCloseable {

    private final Deque<AutoCloseable> resources = new ArrayDeque<>();
    private boolean closed;

    public <T extends AutoCloseable> T own(T resource) {
        Objects.requireNonNull(resource);
        Checks.state(!closed, "The resource scope is closed");
        resources.push(resource);
        return resource;
    }

    public boolean isClosed() {
        return closed;
    }

    @Override
    public void close() {
        if (closed) return;
        closed = true;

        RuntimeException failure = null;

        while (!resources.isEmpty()) {
            try {
                resources.pop().close();
            } catch (Exception exception) {
                if (failure == null) {
                    failure = new RuntimeException("Failed to close resources", exception);
                } else {
                    failure.addSuppressed(exception);
                }
            }
        }

        if (failure != null) throw failure;
    }

}
