package np_mods.snr_engineering.spell.component.parameter;

import net.minecraft.text.Text;
import np_mods.snr_engineering.util.NbtStateSerializable;

public abstract class SpellParameter<T> implements Cloneable, NbtStateSerializable {
    protected Text name;

    public SpellParameter(Text name) {
        this.name = name;
    }

    public Text getName() {
        return name;
    }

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
