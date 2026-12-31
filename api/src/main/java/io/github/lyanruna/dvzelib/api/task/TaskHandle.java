package io.github.lyanruna.dvzelib.api.task;

public interface TaskHandle extends AutoCloseable {

    void cancel();
    boolean isCancelled();

    @Override
    default void close() {
        cancel();
    }
}
