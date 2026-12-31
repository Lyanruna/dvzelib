package io.github.lyanruna.dvzelib.api.lifecycle;

public interface Lifecycle extends AutoCloseable {

    //void initialize();
    void enable();
    void disable();
    //void dispose();

    @Override
    default void close() {
        disable();
    }

}
