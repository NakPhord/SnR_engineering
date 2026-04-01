package np_mods.snr_engineering.event;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;

import java.util.ArrayList;
import java.util.List;

public class SpellTaskHandler implements ServerTickEvents.StartTick{
    List<SpellTask> spellTasks = new ArrayList<>();

    @Override
    public void onStartTick(MinecraftServer server) {
        List<Integer> executedIndexes = new ArrayList<>();
        for (int i = spellTasks.size() - 1; i >= 0; i--) {
            SpellTask spellTask = spellTasks.get(i);
            spellTask.tickDelay--;
            if (spellTask.tickDelay <= 0)
                executedIndexes.add(i);
        }
        for (Integer executedIndex : executedIndexes) {
            SpellTask spellTask = spellTasks.get(executedIndex);
            handledRun(spellTask.runnable);
            spellTasks.remove(spellTask);
        }
    }

    public void addTask(Runnable runnable, int tickDelay) {
        if (tickDelay <= 0)
            handledRun(runnable);
        else
            spellTasks.add(new SpellTask(runnable, tickDelay));
    }

    private void handledRun(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException ignored) {}
    }

    private static class SpellTask {
        protected Runnable runnable;
        protected int tickDelay;

        protected SpellTask(Runnable runnable, int tickDelay) {
            this.runnable = runnable;
            this.tickDelay = tickDelay;
        }
    }
}
