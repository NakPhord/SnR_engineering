package np_mods.snr_engineering.spell.processing;

import net.minecraft.nbt.NbtCompound;
import np_mods.snr_engineering.spell.SpellGraphSerializer;
import np_mods.snr_engineering.spell.component.target.SpellTargetSerializer;
import np_mods.snr_engineering.util.NbtSerializer;

public class AppliedPassiveSpellSerializer implements NbtSerializer<PassiveSpellsProcessor.AppliedPassiveSpell> {
    private static final SpellGraphSerializer spellSerializer = new SpellGraphSerializer();
    private static final SpellTargetSerializer spellTargetSerializer = new SpellTargetSerializer();
    private static final CastDataSerializer castDataSerializer = new CastDataSerializer();

    @Override
    public NbtCompound makeCompound(PassiveSpellsProcessor.AppliedPassiveSpell object) {
        NbtCompound compound = new NbtCompound();
        compound.put("spell", spellSerializer.makeCompound(object.spell()));
        compound.put("source", spellTargetSerializer.makeCompound(object.source()));
        compound.put("data", castDataSerializer.makeCompound(object.data()));
        return compound;
    }

    @Override
    public PassiveSpellsProcessor.AppliedPassiveSpell makeObject(NbtCompound compound) {
        return new PassiveSpellsProcessor.AppliedPassiveSpell(
                spellSerializer.makeObject(compound.getCompound("spell")),
                spellTargetSerializer.makeObject(compound.getCompound("source")),
                castDataSerializer.makeObject(compound.getCompound("data"))
        );
    }
}
