package np_mods.snr_engineering.spell.component.condition.cases;

import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.condition.SpellCondition;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;
import np_mods.snr_engineering.spell.component.target.cases.LivingEntityTarget;

public class HealthPercentCondition extends SpellCondition {
    private final NumberParameter percent = new NumberParameter(Text.translatable("rune.parameter.percent"), 50, 0, 100, 1);
    private final BooleanParameter isGreater = new BooleanParameter(Text.translatable("rune.parameter.greater"), false);

    @Override
    public boolean isMet(CastData castData, SpellTarget target) {
        if (!target.getType().is(SpellTargetType.LIVING_ENTITY_CONSEQUENCES)) return true;
        LivingEntity livingEntity = (LivingEntity) ((LivingEntityTarget) target).getEntity();

        double healthPercent = livingEntity.getHealth() / livingEntity.getMaxHealth();
        double conditionPercent = percent.getValue() / 100;
        if (isGreater.getValue()) {
            return healthPercent >= conditionPercent;
        } else {
            return healthPercent < conditionPercent;
        }
    }
}
