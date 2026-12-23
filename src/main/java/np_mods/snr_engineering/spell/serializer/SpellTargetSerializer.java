package np_mods.snr_engineering.spell.serializer;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.registry.internal.SpellTargetTypes;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.util.NbtSerializer;

public class SpellTargetSerializer implements NbtSerializer<SpellTarget> {

    @Override
    public NbtCompound makeCompound(SpellTarget object) {
        NbtCompound compound = new NbtCompound();
        compound.putString("id", SpellTargetTypes.getIdentifier(object.getClass()).toString());
        compound.put("state", object.makeStateCompound());
        return compound;
    }

    @Override
    public SpellTarget makeObject(NbtCompound compound) {
        SpellTarget spellTarget = SpellTargetTypes.getSpellTarget(Identifier.tryParse(compound.getString("id")));
        spellTarget.loadStateFrom(compound.getCompound("state"));
        return spellTarget;
    }
}
