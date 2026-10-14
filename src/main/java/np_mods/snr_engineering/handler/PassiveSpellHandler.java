package np_mods.snr_engineering.handler;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import np_mods.snr_engineering.spell.CastData;
import np_mods.snr_engineering.spell.Spell;
import np_mods.snr_engineering.spell.SpellProcessor;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;

public class PassiveSpellHandler implements ServerTickEvents.StartTick {
    private static final Map<SpellOwner, List<PassiveSpellTask>> ownersTasks = new ConcurrentHashMap<>();
    private static final ReentrantLock lock = new ReentrantLock();

    @Override
    public void onStartTick(MinecraftServer server) {
        lock.lock();
        List<PassiveSpellTask> tasksToRemove = new ArrayList<>();

        for (List<PassiveSpellTask> ownerTasks : ownersTasks.values()) {
            for (PassiveSpellTask task : ownerTasks) {
                if (task.spell.isConditionsMet(task.data, task.source)) {
                    new SpellProcessor(task.spell, task.data, new HashSet<>(List.of(task.source)));
                    tasksToRemove.add(task);
                }
            }
        }
        tasksToRemove.forEach(this::removeTask);
        lock.unlock();
    }

    public void addTask(Spell spell, CastData data, SpellTarget source) {
        lock.lock();
        PassiveSpellTask task = new PassiveSpellTask(spell, source, data);

        if (ownersTasks.containsKey(data.getOwner())) {
            List<PassiveSpellTask> ownerTasks = ownersTasks.get(data.getOwner());
            if (ownerTasks.size() == data.getOwner().getMaxPassiveSpells()) {
                removeTask(ownerTasks.get(ownerTasks.size() - 1));
            }
            ownerTasks.add(0, task);
        } else {
            if (data.getOwner().getMaxPassiveSpells() > 0) {
                ownersTasks.put(data.getOwner(), new CopyOnWriteArrayList<>(List.of(task)));
            }
        }
        lock.unlock();
    }
    private void removeTask(PassiveSpellTask task) {
        if (ownersTasks.containsKey(task.data.getOwner())) {
            ownersTasks.get(task.data.getOwner()).remove(task);
            if (ownersTasks.get(task.data.getOwner()).isEmpty()) {
                ownersTasks.remove(task.data.getOwner());
            }
        }
    }

    public int getTaskAmount(SpellOwner owner) {
        return ownersTasks.getOrDefault(owner, new ArrayList<>()).size();
    }

    public void removeOwner(SpellOwner owner) {
        lock.lock();
        List<PassiveSpellTask> tasks = ownersTasks.remove(owner);
        if (tasks != null) {
            for (PassiveSpellTask task : tasks) {
                removeTask(task);
            }
        }
        lock.unlock();
    }

    private record PassiveSpellTask(Spell spell, SpellTarget source, CastData data) {}
}
