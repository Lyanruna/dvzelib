package io.github.lyanruna.dvzelib.platform.paper.task;

import io.github.lyanruna.dvzelib.api.task.Scheduler;
import io.github.lyanruna.dvzelib.api.task.TaskHandle;
import io.github.lyanruna.dvzelib.common.validation.Checks;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitScheduler;

import java.util.Objects;

public final class PaperScheduler implements Scheduler {

    private final Plugin plugin;
    private final BukkitScheduler bukkitScheduler;

    public PaperScheduler(Plugin plugin) {
        this.plugin = plugin;
        this.bukkitScheduler = plugin.getServer().getScheduler();
    }

    @Override
    public TaskHandle run(Runnable task) {
        Objects.requireNonNull(task);
        return new PaperTaskHandle(bukkitScheduler.runTask(plugin, task));
    }

    @Override
    public TaskHandle delay(long delayTicks, Runnable task) {
        Objects.requireNonNull(task);
        Checks.argument(delayTicks >= 0, "Delay ticks shouldn't be negative");
        return new PaperTaskHandle(bukkitScheduler.runTaskLater(plugin, task, delayTicks));
    }

    @Override
    public TaskHandle repeat(long delayTicks, long intervalTicks, Runnable task) {
        Objects.requireNonNull(task);
        Checks.argument(delayTicks >= 0, "Delay ticks shouldn't be negative");
        Checks.argument(intervalTicks > 0, "Interval ticks should be positive");
        return new PaperTaskHandle(bukkitScheduler.runTaskTimer(plugin, task, delayTicks, intervalTicks));
    }

    @Override
    public TaskHandle async(Runnable task) {
        Objects.requireNonNull(task);
        return new PaperTaskHandle(bukkitScheduler.runTaskAsynchronously(plugin, task));
    }

    @Override
    public TaskHandle delayAsync(long delayTicks, Runnable task) {
        Objects.requireNonNull(task);
        Checks.argument(delayTicks >= 0, "Delay ticks shouldn't be negative");
        return new PaperTaskHandle(bukkitScheduler.runTaskLaterAsynchronously(plugin, task, delayTicks));
    }

    @Override
    public TaskHandle repeatAsync(long delayTicks, long intervalTicks, Runnable task) {
        Objects.requireNonNull(task);
        Checks.argument(delayTicks >= 0, "Delay ticks shouldn't be negative");
        Checks.argument(intervalTicks > 0, "Interval ticks should be positive");
        return new PaperTaskHandle(bukkitScheduler.runTaskTimerAsynchronously(plugin, task, delayTicks, intervalTicks));
    }

}
