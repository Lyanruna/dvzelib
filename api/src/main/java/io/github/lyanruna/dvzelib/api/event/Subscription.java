package io.github.lyanruna.dvzelib.api.event;

public interface Subscription extends AutoCloseable {

    void unsubscribe();
    boolean isActive();

    @Override
    default void close() {
        unsubscribe();
    }

}
