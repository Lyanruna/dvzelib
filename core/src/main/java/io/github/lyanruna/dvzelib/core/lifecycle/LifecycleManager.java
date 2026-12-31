package io.github.lyanruna.dvzelib.core.lifecycle;

import io.github.lyanruna.dvzelib.api.lifecycle.Lifecycle;
import io.github.lyanruna.dvzelib.common.resource.ResourceScope;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class LifecycleManager implements AutoCloseable {

    private final List<Lifecycle> lifecycles = new ArrayList<>();
    private final ResourceScope scope = new ResourceScope();
    private boolean enabled = false;

    public void register(Lifecycle lifecycle) {
        Objects.requireNonNull(lifecycle);
        lifecycles.add(lifecycle);
        scope.own(lifecycle);
    }

    public void enable() {
        enabled = true;
        for (Lifecycle lifecycle : lifecycles) {
            lifecycle.enable();
        }
    }

    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public void close() {
        enabled = false;
        scope.close();
    }

}
