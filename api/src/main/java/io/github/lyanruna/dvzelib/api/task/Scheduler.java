package io.github.lyanruna.dvzelib.api.task;

public interface Scheduler {

    TaskHandle run(Runnable task);
    TaskHandle delay(long delayTicks, Runnable task);
    TaskHandle repeat(long delayTicks, long intervalTicks, Runnable task);

    TaskHandle async(Runnable task);
    TaskHandle delayAsync(long delayTicks, Runnable task);
    TaskHandle repeatAsync(long delayTicks, long intervalTicks, Runnable task);

}
