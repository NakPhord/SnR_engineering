package np_mods.snr_engineering.spell.component.parameter.cases;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;

public class NumberParameter extends SpellParameter<Double> implements Cloneable {

    private double value, minValue, maxValue, step;

    public NumberParameter(Text name, double defaultValue, double minValue, double maxValue, double step) {
        super(name);
        value = defaultValue;
        this.maxValue = maxValue;
        this.minValue = minValue;
        this.step = step;
    }

    public double getMaxValue() {
        return maxValue;
    }
    public double getMinValue() {
        return minValue;
    }
    public double getStep() {
        return step;
    }
    public Double getValue() {
        return value;
    }

    @Override
    public void setValue(Double value) {
        this.value = Math.min(Math.max(value, minValue), maxValue);
        double offset = this.value % step;
        if (offset < step / 2)
            this.value -= offset;
        else
            this.value += (step - offset);
    }

    @Override
    public NumberParameter clone() {
        NumberParameter clone = (NumberParameter) super.clone();
        clone.step = step;
        clone.value = value;
        clone.minValue = minValue;
        clone.maxValue = maxValue;
        return clone;
    }

    @Override
    public NbtCompound makeStateCompound() {
        NbtCompound numberStruct = new NbtCompound();
        numberStruct.putDouble("value", value);
        return numberStruct;
    }

    @Override
    public void loadStateFrom(NbtCompound compound) {
        value = compound.getDouble("value");
    }
}
