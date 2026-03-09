package np_mods.snr_engineering.spell.component.parameter.cases;

import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;

public class NumberParameter extends SpellParameter<Double> implements Cloneable{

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

    public void setValue(double value) {
        double downStep = value - value % step;
        double upStep = downStep + step;

        if (upStep - value > value - downStep)
            value = downStep;
        else
            value = upStep;

        if (value > maxValue) value = maxValue;
        if (value < minValue) value = minValue;
        this.value = value;
    }

    @Override
    public byte[] getByteArrayValue() {
        byte[] bytes = new byte[8];
        long bits = Double.doubleToLongBits(value);
        for (int i = 0, shift = 0; i < 8; i++, shift += 8) {
            bytes[i] = ((byte) ((bits >> shift) & 0xFF));
        }
        return bytes;
    }
    @Override
    public int getByteArrayValueSize() {
        return 8;
    }
    @Override
    public void setByteArrayValue(byte[] bytes) {
        long result = 0;
        for (int i = 0, shift = 0; i < 8; i++, shift += 8) {
            result += ((((long) bytes[i]) & 0xFF) << shift);
        }
        value = Double.longBitsToDouble(result);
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
}
