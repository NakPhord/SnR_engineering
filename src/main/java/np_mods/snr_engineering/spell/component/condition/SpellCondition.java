package np_mods.snr_engineering.spell.component.condition;

import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

public abstract class SpellCondition extends RuneRepresentable implements Cloneable{

    public abstract boolean isMet(CastData castData, SpellTarget target);

    @Override
    public SpellCondition clone() {
        return (SpellCondition) super.clone();
    }
}
