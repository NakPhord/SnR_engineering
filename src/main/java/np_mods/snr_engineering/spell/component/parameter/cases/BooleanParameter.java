package np_mods.snr_engineering.spell.component.parameter.cases;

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
    public byte[] getByteArrayValue() {
        return new byte[]{(byte) (value ? 1 : 0)};
    }
    @Override
    public int getByteArrayValueSize() {
        return 1;
    }
    @Override
    public void setByteArrayValue(byte[] bytes) {
        value = (bytes[0] == 1);
    }

    @Override
    public BooleanParameter clone() {
        BooleanParameter clone = (BooleanParameter) super.clone();
        clone.value = value;
        return clone;
    }
}
