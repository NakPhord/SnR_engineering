package np_mods.snr_engineering.spell.processing;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import np_mods.snr_engineering.spell.SpellGraphSerializer;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.area.AreaContextSerializer;
import np_mods.snr_engineering.spell.component.target.SpellTargetSerializer;
import np_mods.snr_engineering.util.NbtSerializer;

import java.util.HashSet;
import java.util.Set;

public class AppliedSpellSerializer implements NbtSerializer<SpellProcessor.AppliedSpell> {
    private static final SpellGraphSerializer spellSerializer = new SpellGraphSerializer();
    private static final SpellTargetSerializer spellTargetSerializer = new SpellTargetSerializer();
    private static final AreaContextSerializer areaContextSerializer = new AreaContextSerializer();

    @Override
    public NbtCompound makeCompound(SpellProcessor.AppliedSpell object) {
        NbtCompound compound = new NbtCompound();
        compound.put("spell", spellSerializer.makeCompound(object.spell()));
        compound.put("source", spellTargetSerializer.makeCompound(object.source()));
        compound.put("area_context", areaContextSerializer.makeCompound(object.areaContext()));
        NbtList usedTargetsList = new NbtList();
        for (SpellTarget target : object.mutableUsedTargets()) {
            usedTargetsList.add(spellTargetSerializer.makeCompound(target));
        }
        compound.put("used_targets", usedTargetsList);
        compound.putInt("tick", object.tick());
        return compound;
    }

    @Override
    public SpellProcessor.AppliedSpell makeObject(NbtCompound compound) {
        Set<SpellTarget> usedTargets = new HashSet<>();
        NbtList usedTargetsList = compound.getList("used_targets", NbtElement.COMPOUND_TYPE);
        for (NbtElement elem : usedTargetsList) {
            usedTargets.add(spellTargetSerializer.makeObject((NbtCompound) elem));
        }
        return new SpellProcessor.AppliedSpell(
                spellSerializer.makeObject(compound.getCompound("spell")),
                spellTargetSerializer.makeObject(compound.getCompound("source")),
                areaContextSerializer.makeObject(compound.getCompound("area_context")),
                usedTargets,
                compound.getInt("tick")
        );
    }
}
