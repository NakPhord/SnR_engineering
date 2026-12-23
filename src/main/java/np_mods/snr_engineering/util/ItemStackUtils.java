package np_mods.snr_engineering.util;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import np_mods.snr_engineering.item.SpellCastable;
import np_mods.snr_engineering.spell.serializer.PatternSerializer;
import np_mods.snr_engineering.spell.pattern.SpellPattern;

public class ItemStackUtils {
    private static final PatternSerializer patternSerializer = new PatternSerializer();

    public static SpellPattern getSpellPatternFromNBT(ItemStack itemStack) {
        if (itemStack == null)
            return new SpellPattern();
        if (!(itemStack.getItem() instanceof SpellCastable))
            return new SpellPattern();
        if (!itemStack.hasNbt())
            return new SpellPattern();

        NbtCompound compound = itemStack.getNbt();
        assert compound != null;
        if (!compound.contains("pattern"))
            return new SpellPattern();
        return patternSerializer.makeObject(compound.getCompound("pattern"));
    }
}
