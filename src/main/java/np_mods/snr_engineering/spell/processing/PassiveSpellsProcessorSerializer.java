package np_mods.snr_engineering.spell.processing;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.owner.SpellOwnerSerializer;
import np_mods.snr_engineering.util.NbtSerializer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PassiveSpellsProcessorSerializer implements NbtSerializer<PassiveSpellsProcessor> {
    private static final AppliedPassiveSpellSerializer appliedPassiveSpellSerializer = new AppliedPassiveSpellSerializer();
    private static final SpellOwnerSerializer spellOwnerSerializer = new SpellOwnerSerializer();

    @Override
    public NbtCompound makeCompound(PassiveSpellsProcessor object) {
        NbtCompound compound = new NbtCompound();
        Map<SpellOwner, List<PassiveSpellsProcessor.AppliedPassiveSpell>> ownersTasks = object.getOwnersTasks();

        NbtList ownerTasksList = new NbtList();
        for (SpellOwner owner : ownersTasks.keySet()) {
            NbtCompound elementComponent = new NbtCompound();

            List<PassiveSpellsProcessor.AppliedPassiveSpell> tasks = ownersTasks.get(owner);
            NbtList tasksList = new NbtList();
            for (PassiveSpellsProcessor.AppliedPassiveSpell task : tasks) {
                tasksList.add(appliedPassiveSpellSerializer.makeCompound(task));
            }

            elementComponent.put("owner", spellOwnerSerializer.makeCompound(owner));
            elementComponent.put("tasks", tasksList);
            ownerTasksList.add(elementComponent);
        }

        compound.put("owner_tasks", ownerTasksList);

        return compound;
    }

    @Override
    public PassiveSpellsProcessor makeObject(NbtCompound compound) {
        Map<SpellOwner, List<PassiveSpellsProcessor.AppliedPassiveSpell>> ownerTasks = new HashMap<>();
        NbtList ownerTasksList = compound.getList("owner_tasks", NbtElement.COMPOUND_TYPE);
        for (NbtElement elem : ownerTasksList) {
            NbtCompound elementComponent = (NbtCompound) elem;

            List<PassiveSpellsProcessor.AppliedPassiveSpell> tasks = new ArrayList<>();
            NbtList tasksList = elementComponent.getList("tasks", NbtElement.COMPOUND_TYPE);
            for (NbtElement elem2 : tasksList) {
                tasks.add(appliedPassiveSpellSerializer.makeObject((NbtCompound) elem2));
            }

            ownerTasks.put(spellOwnerSerializer.makeObject(elementComponent.getCompound("owner")), tasks);
        }

        return new PassiveSpellsProcessor(ownerTasks);
    }
}
