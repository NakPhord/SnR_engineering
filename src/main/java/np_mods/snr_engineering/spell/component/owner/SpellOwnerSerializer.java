package np_mods.snr_engineering.spell.component.owner;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.registry.internal.SpellOwnerTypes;
import np_mods.snr_engineering.spell.component.target.SpellTargetSerializer;
import np_mods.snr_engineering.util.NbtSerializer;

public class SpellOwnerSerializer implements NbtSerializer<SpellOwner> {
    private static final SpellTargetSerializer spellTargetSerializer = new SpellTargetSerializer();

    @Override
    public NbtCompound makeCompound(SpellOwner object) {
        NbtCompound compound = new NbtCompound();
        compound.putString("id", SpellOwnerTypes.getIdentifier(object.getClass()).toString());
        compound.put("target", spellTargetSerializer.makeCompound(object.getTarget()));
        return compound;
    }

    @Override
    public SpellOwner makeObject(NbtCompound compound) {
        SpellOwner spellOwner = SpellOwnerTypes.getSpellOwner(Identifier.tryParse(compound.getString("id")));
        spellOwner.setTarget(spellTargetSerializer.makeObject(compound.getCompound("target")));
        return spellOwner;
    }
}
