package np_mods.snr_engineering.event;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;

import java.util.ArrayList;
import java.util.List;

public class SpellTaskHandler implements ServerTickEvents.StartTick{
    List<SpellTask> spellTasks = new ArrayList<>();
    List<SpellOwner> deleteFrom = new ArrayList<>();

    @Override
    public void onStartTick(MinecraftServer server) {
        List<Integer> deletedIndexes = new ArrayList<>();
        List<Integer> executedIndexes = new ArrayList<>();
        for (int i = spellTasks.size() - 1; i >= 0; i--) {
            SpellTask spellTask = spellTasks.get(i);
            if (deleteFrom.contains(spellTask.owner)) {
                deletedIndexes.add(i);
                continue;
            }
            spellTask.tickDelay--;
            if (spellTask.tickDelay <= 0)
                executedIndexes.add(i);
        }
        for (Integer executedIndex : deletedIndexes) {
            SpellTask spellTask = spellTasks.get(executedIndex);
            spellTasks.remove(spellTask);
        }
        for (Integer executedIndex : executedIndexes) {
            SpellTask spellTask = spellTasks.get(executedIndex);
            handledRun(spellTask.runnable);
            spellTasks.remove(spellTask);
        }
        deleteFrom.clear();
    }

    public void addTask(SpellOwner owner, Runnable runnable, int tickDelay) {
        if (tickDelay <= 0)
            handledRun(runnable);
        else
            spellTasks.add(new SpellTask(owner, runnable, tickDelay));
    }

    public void deleteOwnerTasks(SpellOwner owner) {
        deleteFrom.add(owner);
    }

    private void handledRun(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException ignored) {}
    }
}

class SpellTask {
    protected SpellOwner owner;
    protected Runnable runnable;
    protected int tickDelay;

    protected SpellTask(SpellOwner owner, Runnable runnable, int tickDelay) {
        this.owner = owner;
        this.runnable = runnable;
        this.tickDelay = tickDelay;
    }
}