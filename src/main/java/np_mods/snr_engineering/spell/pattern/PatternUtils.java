package np_mods.snr_engineering.spell.pattern;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import np_mods.snr_engineering.item.SpellCastable;
import np_mods.snr_engineering.network.C2SPackets;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.spell.pattern.rune.Runes;
import np_mods.snr_engineering.util.Utils;
import np_mods.snr_engineering.util.nbt.NbtHelper;
import org.joml.Vector2i;

public class PatternUtils {
    public static NbtCompound getNbtFromPattern(SpellPattern pattern) {
        NbtCompound nbtCompound = new NbtCompound();
        addSpellPatternToNBT(nbtCompound, pattern);
        return nbtCompound;
    }
    public static void saveSpellPatternAsNBT(ItemStack itemStack, SpellPattern pattern) {
        if (itemStack == null)
            return;
        if (!(itemStack.getItem() instanceof SpellCastable))
            return;

        NbtCompound nbt = new NbtCompound();
        if (itemStack.hasNbt())
            nbt = itemStack.getNbt();

        addSpellPatternToNBT(nbt, pattern);
        itemStack.setNbt(nbt);

        C2SPackets.syncItem(itemStack);
    }
    public static void addSpellPatternToNBT(NbtCompound nbt, SpellPattern pattern) {
        NbtHelper helper = new NbtHelper(nbt, "spell", NbtHelper.Mode.WRITE);

        helper.writeShort(pattern.getLength());
        helper.writeShort(pattern.getWidth());

        helper.writeShort((short) pattern.getStart().x);
        helper.writeShort((short) pattern.getStart().y);

        for (int i = 0; i < pattern.getLength(); i++) {
            for (int j = 0; j < pattern.getWidth(); j++) {
                RuneData data = pattern.getRuneGrid()[i][j];
                Rune rune = data.getRune();
                helper.writeLong(Utils.longFromIdentifier(data.getIdentifier()));

                if (rune.getComponent() == null)
                    continue;

                for (SpellParameter parameter : rune.getComponent().getParameters()) {
                    helper.writeByteArray(parameter.getByteArrayValue());
                }
            }
        }

        helper.save();
    }
    public static SpellPattern getSpellPatternFromNBT(ItemStack itemStack) {
        if (itemStack == null)
            return new SpellPattern();
        if (!(itemStack.getItem() instanceof SpellCastable))
            return new SpellPattern();
        if (!itemStack.hasNbt())
            return new SpellPattern();

        return getSpellPatternFromNBT(itemStack.getNbt());
    }
    public static SpellPattern getSpellPatternFromNBT(NbtCompound nbt) {

        NbtHelper helper = new NbtHelper(nbt, "spell", NbtHelper.Mode.READ);

        if (helper.hasntKey())
            return new SpellPattern();

        short length = helper.readShort();
        short width = helper.readShort();

        RuneData[][] runeGrid = new RuneData[length][width];

        short startX = helper.readShort();
        short startY = helper.readShort();

        for (int i = 0; i < length; i++) {
            for (int j = 0; j < width; j++) {
                RuneData data = Runes.getRuneData(helper.readLong()).clone();
                runeGrid[i][j] = data;
                Rune rune = data.getRune();

                if (rune.getComponent() == null)
                    continue;

                for (SpellParameter parameter : rune.getComponent().getParameters()) {
                    parameter.setByteArrayValue(helper.readByteArray());
                }
            }
        }

        SpellPattern pattern = new SpellPattern(runeGrid);
        pattern.setStart(new Vector2i(startX, startY));

        return pattern;
    }
}
