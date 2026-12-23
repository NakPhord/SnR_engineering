package np_mods.snr_engineering.spell.component.parameter.cases;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;

public class BooleanParameter extends SpellParameter<Boolean> implements Cloneable{

    private boolean value;

    public BooleanParameter(Text name, boolean defaultValue) {
        super(name);
        value = defaultValue;
    }

    public Boolean getValue() {
        return value;
    }

    @Override
    public void setValue(Boolean value) {
        this.value = value;
    }

    @Override
    public BooleanParameter clone() {
        BooleanParameter clone = (BooleanParameter) super.clone();
        clone.value = value;
        return clone;
    }

    @Override
    public NbtCompound makeStateCompound() {
        NbtCompound boolStruct = new NbtCompound();
        boolStruct.putBoolean("value", value);
        return boolStruct;
    }

    @Override
    public void loadStateFrom(NbtCompound compound) {
        value = compound.getBoolean("value");
    }
}
