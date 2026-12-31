package io.github.lyanruna.dvzelib.api.event;

import java.util.function.Consumer;

public interface EventBus {

    <E extends Event> Subscription subscribe(Class<E> eventType, EventPriority priority, boolean ignoreCancellation, Consumer<? super E> listener);
    void publish(Event event);

}
