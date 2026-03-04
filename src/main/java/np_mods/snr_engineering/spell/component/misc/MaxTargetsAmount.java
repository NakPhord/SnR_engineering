package np_mods.snr_engineering.spell.component.misc;

import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;

public class MaxTargetsAmount extends RuneRepresentable {

    public MaxTargetsAmount() {
        addParameter("Amount", new NumberParameter(Text.translatable("rune.parameter.amount"), 10, 1, 1000, 1));
        addParameter("Per Tick", new BooleanParameter(Text.translatable("rune.parameter.per_tick"), false));
    }

    public int getMaxTargetsAmount() {
        return getParameterValue("Amount", Double.class).intValue();
    }

    public boolean isPerTick() {
        return getParameterValue("Per Tick", Boolean.class);
    }

}
