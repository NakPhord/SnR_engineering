package np_mods.snr_engineering.spell.component.condition.cases;

import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import np_mods.snr_engineering.data.ManaData;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.condition.SpellCondition;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;
import np_mods.snr_engineering.spell.component.target.cases.EntityTarget;

public class ManaPercentCondition extends SpellCondition {
    private final NumberParameter percent = new NumberParameter(Text.translatable("rune.parameter.percent"), 50, 0, 100, 1);
    private final BooleanParameter isGreater = new BooleanParameter(Text.translatable("rune.parameter.greater"), false);

    @Override
    public boolean isMet(CastData castData, SpellTarget target) {
        if (!target.getType().is(SpellTargetType.ENTITY_CONSEQUENCES)) return true;
        Entity entity = ((EntityTarget) target).getEntity();

        double manaPercent = new ManaData(entity).getAllManaPercentage();
        double conditionPercent = percent.getValue() / 100;
        if (isGreater.getValue()) {
            return manaPercent >= conditionPercent;
        } else {
            return manaPercent < conditionPercent;
        }
    }
}
