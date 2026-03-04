package np_mods.snr_engineering.spell.component.misc;

import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;

public class Delay extends RuneRepresentable{

    public Delay() {
        addParameter("Delay", new NumberParameter(Text.translatable("rune.parameter.delay"), 20, 1, 1000, 1));
    }

    public int getDelay() {
        return getParameterValue("Delay", Double.class).intValue();
    }
}
