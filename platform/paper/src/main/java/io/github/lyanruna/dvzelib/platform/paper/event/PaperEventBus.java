package io.github.lyanruna.dvzelib.platform.paper.event;

import io.github.lyanruna.dvzelib.api.event.Subscription;
import org.bukkit.event.Event;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;
import org.bukkit.plugin.Plugin;

import java.util.Objects;
import java.util.function.Consumer;

public class PaperEventBus {

    private final Plugin plugin;

    public PaperEventBus(Plugin plugin) {
        this.plugin = Objects.requireNonNull(plugin);
    }

    public <E extends Event> Subscription subscribe(Class<E> eventType, EventPriority priority, boolean ignoreCancellation, Consumer<? super E> listener) {
        Objects.requireNonNull(eventType);
        Objects.requireNonNull(priority);
        Objects.requireNonNull(listener);

        PaperSubscription subscription = new PaperSubscription();

        EventExecutor executor = (ignored, event) -> {
            if (!subscription.isActive()) return;
            if (!eventType.isInstance(event)) return;

            listener.accept(eventType.cast(event));
        };

        plugin.getServer().getPluginManager().registerEvent(
                eventType,
                subscription,
                priority,
                executor,
                plugin,
                !ignoreCancellation
        );

        return subscription;
    }

    public void publish(Event event) {
        Objects.requireNonNull(event);
        plugin.getServer().getPluginManager().callEvent(event);
    }

    private static final class PaperSubscription implements Subscription, Listener {

        private volatile boolean active = true;

        @Override
        public void unsubscribe() {
            if (!active) return;

            active = false;
            HandlerList.unregisterAll(this);
        }

        @Override
        public boolean isActive() {
            return active;
        }
    }

}
