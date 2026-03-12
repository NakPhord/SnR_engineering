package np_mods.snr_engineering.spell.component.parameter;

import net.minecraft.text.Text;

public abstract class SpellParameter<T> implements Cloneable{

    protected Text name;

    public SpellParameter(Text name) {
        this.name = name;
    }

    public Text getName() {
        return name;
    }

    public abstract byte[] getByteArrayValue();
    public abstract int getByteArrayValueSize();
    public abstract void setByteArrayValue(byte[] bytes);

    public abstract T getValue();
    public abstract void setValue(T value);

    @Override
    public SpellParameter clone() {
        try {
            SpellParameter clone = (SpellParameter) super.clone();
            clone.name = name.copy();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
