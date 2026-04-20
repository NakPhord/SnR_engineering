package np_mods.snr_engineering.handler;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import np_mods.snr_engineering.spell.CastData;
import np_mods.snr_engineering.spell.Spell;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.*;

public class PassiveSpellHandler implements ServerTickEvents.StartTick{
    private static final Map<SpellOwner, List<PassiveSpellTask>> ownersTasks = new HashMap<>();

    @Override
    public void onStartTick(MinecraftServer server) {
        List<PassiveSpellTask> tasksToRemove = new ArrayList<>();

        for (List<PassiveSpellTask> ownerTasks : ownersTasks.values()) {
            for (PassiveSpellTask task : ownerTasks) {
                if (task.spell.isConditionsMet(task.data, task.source)) {
                    task.spell.massiveCast(task.data, Set.of(task.source));
                    tasksToRemove.add(task);
                }
            }
        }
        tasksToRemove.forEach(this::removeTask);
    }

    public void addTask(Spell spell, CastData data, SpellTarget source) {
        PassiveSpellTask task = new PassiveSpellTask(spell, source, data);

        if (ownersTasks.containsKey(data.getOwner())) {
            List<PassiveSpellTask> ownerTasks = ownersTasks.get(data.getOwner());
            if (ownerTasks.size() == data.getOwner().getMaxPassiveSpells()) {
                removeTask(ownerTasks.get(ownerTasks.size() - 1));
            }
            ownerTasks.add(0, task);
        } else {
            if (data.getOwner().getMaxPassiveSpells() > 0) {
                ownersTasks.put(data.getOwner(), new ArrayList<>(List.of(task)));
            }
        }
    }
    private void removeTask(PassiveSpellTask task) {
        if (ownersTasks.containsKey(task.data.getOwner())) {
            ownersTasks.get(task.data.getOwner()).remove(task);
            if (ownersTasks.get(task.data.getOwner()).isEmpty()) {
                ownersTasks.remove(task.data.getOwner());
            }
        }
    }

    public void removeOwner(SpellOwner owner) {
        List<PassiveSpellTask> tasks = ownersTasks.remove(owner);
        if (tasks != null) {
            for (PassiveSpellTask task : tasks) {
                removeTask(task);
            }
        }
    }

    private record PassiveSpellTask(Spell spell, SpellTarget source, CastData data) {}
}
