package io.github.lyanruna.dvzelib.platform.paper.task;

import io.github.lyanruna.dvzelib.api.task.TaskHandle;
import org.bukkit.scheduler.BukkitTask;

public final class PaperTaskHandle implements TaskHandle {

    private BukkitTask bukkitTask;

    public PaperTaskHandle(BukkitTask bukkitTask) {
        this.bukkitTask = bukkitTask;
    }

    @Override
    public void cancel() {
        bukkitTask.cancel();
    }

    @Override
    public boolean isCancelled() {
        return bukkitTask.isCancelled();
    }

}
