package np_mods.snr_engineering.handler;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class SpellHandler implements ServerTickEvents.StartTick{
    private final List<SpellTask> spellTasks = new LinkedList<>();

    @Override
    public void onStartTick(MinecraftServer server) {
        List<SpellTask> tasksToExecute = new ArrayList<>();

        Iterator<SpellTask> iterator = spellTasks.iterator();
        while (iterator.hasNext()) {
            SpellTask spellTask = iterator.next();
            spellTask.tickDelay--;
            if (spellTask.tickDelay <= 0) {
                tasksToExecute.add(spellTask);
                iterator.remove();
            }
        }

        tasksToExecute.forEach(t -> t.runnable.run());
    }

    public void addTask(Runnable runnable, int tickDelay) {
        if (tickDelay <= 0)
            runnable.run();
        else
            spellTasks.add(new SpellTask(runnable, tickDelay));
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
