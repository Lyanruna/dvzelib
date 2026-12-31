package io.github.lyanruna.dvzelib.api.event;

public interface Cancellable {

    void cancel();
    boolean isCancelled();

}
