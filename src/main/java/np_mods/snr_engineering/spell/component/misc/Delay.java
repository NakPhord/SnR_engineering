package np_mods.snr_engineering.spell.component.misc;

import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.parameter.ParameterIdentifier;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;

public class Delay extends RuneRepresentable{

    private final ParameterIdentifier<NumberParameter> delay = new ParameterIdentifier<>("Delay");

    public Delay() {
        addParameter(delay, new NumberParameter(Text.translatable("rune.parameter.delay"), 20, 1, 1000, 1));
    }

    public int getDelay() {
        return getParameterValue(delay).intValue();
    }
}
