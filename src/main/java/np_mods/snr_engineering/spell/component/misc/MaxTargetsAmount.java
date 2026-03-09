package np_mods.snr_engineering.spell.component.misc;

import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.parameter.ParameterIdentifier;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;

public class MaxTargetsAmount extends RuneRepresentable {

    private final ParameterIdentifier<NumberParameter> amount = new ParameterIdentifier<>("Amount");
    private final ParameterIdentifier<BooleanParameter> perTick = new ParameterIdentifier<>("Per Tick");

    public MaxTargetsAmount() {
        addParameter(amount, new NumberParameter(Text.translatable("rune.parameter.amount"), 10, 1, 1000, 1));
        addParameter(perTick, new BooleanParameter(Text.translatable("rune.parameter.per_tick"), false));
    }

    public int getMaxTargetsAmount() {
        return getParameterValue(amount).intValue();
    }

    public boolean isPerTick() {
        return getParameterValue(perTick);
    }

}
