package np_mods.snr_engineering.spell.component.condition.cases;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.condition.SpellCondition;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

public class CountCondition extends SpellCondition implements Cloneable{

    private final NumberParameter amount = new NumberParameter(Text.translatable("rune.parameter.amount"), 10, 1, 100, 1);
    private int counter = 0;

    @Override
    public boolean isMet(CastData castData, SpellTarget target) {
        counter++;
        return counter <= amount.getValue();
    }

    @Override
    public CountCondition clone() {
        CountCondition clone = (CountCondition) super.clone();
        clone.counter = 0;
        return clone;
    }

    @Override
    public NbtCompound makeStateCompound() {
        NbtCompound struct = super.makeStateCompound();
        struct.putInt("counter", counter);
        return struct;
    }

    @Override
    public void loadStateFrom(NbtCompound compound) {
        counter = compound.getInt("counter");
    }
}
