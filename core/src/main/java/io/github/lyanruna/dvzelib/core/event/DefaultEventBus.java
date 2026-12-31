package io.github.lyanruna.dvzelib.core.event;

import io.github.lyanruna.dvzelib.api.event.*;

import java.util.*;
import java.util.function.Consumer;

public final class DefaultEventBus implements EventBus {

    private final Map<Class<? extends Event>, List<DefaultSubscription>> subscriptions = new HashMap<>();

    @Override
    public <E extends Event> Subscription subscribe(Class<E> eventType, EventPriority priority, boolean ignoreCancellation, Consumer<? super E> listener) {
        Objects.requireNonNull(eventType);
        Objects.requireNonNull(priority);
        Objects.requireNonNull(listener);

        DefaultSubscription subscription = new DefaultSubscription(eventType, priority, ignoreCancellation, event -> listener.accept(eventType.cast(event)));
        List<DefaultSubscription> listeners = subscriptions.computeIfAbsent(eventType, key -> new ArrayList<>());

        int index = 0;
        while (index < listeners.size()) {
            if (priority.compareTo(listeners.get(index).priority) < 0) {
                break;
            }
            ++index;
        }

        listeners.add(index, subscription);
        return subscription;
    }

    @Override
    public void publish(Event event) {
        Objects.requireNonNull(event);

        List<DefaultSubscription> listeners = subscriptions.get(event.getClass());
        if (listeners == null) return;

        for (DefaultSubscription subscription : List.copyOf(listeners)) {
            if (!subscription.active) continue;

            if (event instanceof Cancellable cancellable) {
                if (cancellable.isCancelled() && !subscription.ignoreCancellation) continue;
            }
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

    private final class DefaultSubscription implements Subscription {

        private final Class<? extends Event> eventType;
        private final EventPriority priority;
        private final Consumer<Event> listener;
        private final boolean ignoreCancellation;

        private boolean active = true;

        private DefaultSubscription(Class<? extends Event> eventType, EventPriority priority, boolean ignoreCancellation, Consumer<Event> listener) {
            this.eventType = eventType;
            this.priority = priority;
            this.listener = listener;
            this.ignoreCancellation = ignoreCancellation;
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
