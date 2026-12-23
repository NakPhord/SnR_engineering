package np_mods.snr_engineering.spell.processing;

import np_mods.snr_engineering.handler.TickingTask;
import np_mods.snr_engineering.handler.TickingTaskHandler;
import np_mods.snr_engineering.spell.Spell;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;

public class PassiveSpellsProcessor implements TickingTask {
    private final Map<SpellOwner, List<AppliedPassiveSpell>> ownersTasks = new ConcurrentHashMap<>();
    private final ReentrantLock lock = new ReentrantLock();

    public PassiveSpellsProcessor() {}

    public PassiveSpellsProcessor(Map<SpellOwner, List<AppliedPassiveSpell>> ownersTasks) {
        this.ownersTasks.putAll(ownersTasks);
    }

    @Override
    public boolean tick() {
        lock.lock();
        List<AppliedPassiveSpell> tasksToRemove = new ArrayList<>();

        for (List<AppliedPassiveSpell> ownerTasks : ownersTasks.values()) {
            for (AppliedPassiveSpell task : ownerTasks) {
                if (task.source.notExist())
                    continue;
                if (task.spell.isConditionsMet(task.data, task.source)) {
                    TickingTaskHandler.addTask(new SpellProcessor(task.spell, task.data, new HashSet<>(List.of(task.source))));
                    tasksToRemove.add(task);
                }
            }
        }
        tasksToRemove.forEach(this::removeTask);
        lock.unlock();

        return false;
    }

    public void addTask(Spell spell, CastData data, SpellTarget source) {
        lock.lock();
        AppliedPassiveSpell task = new AppliedPassiveSpell(spell, source, data);

        if (ownersTasks.containsKey(data.getOwner())) {
            List<AppliedPassiveSpell> ownerTasks = ownersTasks.get(data.getOwner());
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
    private void removeTask(AppliedPassiveSpell task) {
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
        List<AppliedPassiveSpell> tasks = ownersTasks.remove(owner);
        if (tasks != null) {
            for (AppliedPassiveSpell task : tasks) {
                removeTask(task);
            }
        }
        lock.unlock();
    }

    public Map<SpellOwner, List<AppliedPassiveSpell>> getOwnersTasks() {
        return ownersTasks;
    }

    public record AppliedPassiveSpell(Spell spell, SpellTarget source, CastData data) {}
}
