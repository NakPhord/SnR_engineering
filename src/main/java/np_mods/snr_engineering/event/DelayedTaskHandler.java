package np_mods.snr_engineering.event;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;

import java.util.ArrayList;
import java.util.List;

public class DelayedTaskHandler implements ServerTickEvents.StartTick{
    List<Task> tasks = new ArrayList<>();

    @Override
    public void onStartTick(MinecraftServer server) {
        List<Integer> executedIndexes = new ArrayList<>();
        for (int i = tasks.size() - 1; i >= 0; i--) {
            Task task = tasks.get(i);
            task.tickDelay--;
            if (task.tickDelay <= 0)
                executedIndexes.add(i);
        }
        for (Integer executedIndex : executedIndexes) {
            Task task = tasks.get(executedIndex);
            task.runnable.run();
            tasks.remove(task);
        }
    }

    public void addTask(Runnable runnable, int tickDelay) {
        if (tickDelay <= 0)
            runnable.run();
        else
            tasks.add(new Task(runnable, tickDelay));
    }
}

class Task {
    protected Runnable runnable;
    protected int tickDelay;

    protected Task(Runnable runnable, int tickDelay) {
        this.runnable = runnable;
        this.tickDelay = tickDelay;
    }
}