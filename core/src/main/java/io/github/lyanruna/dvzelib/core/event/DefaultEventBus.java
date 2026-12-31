package io.github.lyanruna.dvzelib.core.event;

import io.github.lyanruna.dvzelib.api.event.Event;
import io.github.lyanruna.dvzelib.api.event.EventBus;
import io.github.lyanruna.dvzelib.api.event.Subscription;

import java.util.*;
import java.util.function.Consumer;

public final class DefaultEventBus implements EventBus {

    private final Map<Class<? extends Event>, List<DefaultSubscription>> subscriptions = new HashMap<>();

    @Override
    public <E extends Event> Subscription subscribe(Class<E> eventType, Consumer<? super E> listener) {
        Objects.requireNonNull(eventType);
        Objects.requireNonNull(listener);

        DefaultSubscription subscription = new DefaultSubscription(eventType, event -> listener.accept(eventType.cast(event)));

        subscriptions
                .computeIfAbsent(eventType, key -> new ArrayList<>())
                .add(subscription);

        return subscription;
    }

    @Override
    public void publish(Event event) {
        Objects.requireNonNull(event);

        List<DefaultSubscription> listeners = subscriptions.get(event.getClass());
        if (listeners == null) return;

        for (var subscription : List.copyOf(listeners)) {
            subscription.listener.accept(event);
        }
    }

    private void unsubscribe(DefaultSubscription subscription) {
        List<DefaultSubscription> listeners = subscriptions.get(subscription.eventType);
        if (listeners == null) return;

        listeners.remove(subscription);
        if (listeners.isEmpty()) {
            subscriptions.remove(subscription.eventType);
        }
    }

    public final class DefaultSubscription implements Subscription {

        private final Class<? extends Event> eventType;
        private final Consumer<Event> listener;

        private boolean active = true;

        private DefaultSubscription(Class<? extends Event> eventType, Consumer<Event> listener) {
            this.eventType = eventType;
            this.listener = listener;
        }

        @Override
        public void unsubscribe() {
            if (!active) return;
            active = false;
            DefaultEventBus.this.unsubscribe(this);
        }

        @Override
        public boolean isActive() {
            return active;
        }

    }

}
