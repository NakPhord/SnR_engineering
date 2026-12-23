package np_mods.snr_engineering.spell.component.action.cases;

import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.cases.LivingEntityTarget;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

import java.util.HashSet;
import java.util.Set;

public class HealAction extends SpellAction {

    private final NumberParameter heal = new NumberParameter(Text.translatable("rune.parameter.heal"), 10, 0, 100, 1);

    @Override
    public void applyEffect(SpellOwner owner, Element element, Vec3d direction, Set<SpellTarget> targets) {
        for (SpellTarget target : targets) {
            LivingEntity livingEntity = (LivingEntity) ((LivingEntityTarget) target).getEntity();

            livingEntity.heal(heal.getValue().floatValue());
        }
    }

    @Override
    public Set<SpellTarget> getSuccessTargets(SpellOwner owner, Set<SpellTarget> targets) {
        Set<SpellTarget> successTargets = new HashSet<>();
        for (SpellTarget target : targets) {
            if (!target.getType().is(SpellTargetType.LIVING_ENTITY_CONSEQUENCES))
                continue;

            LivingEntity livingEntity = (LivingEntity) ((LivingEntityTarget) target).getEntity();
            if (livingEntity.getMaxHealth() == livingEntity.getHealth())
                continue;

            successTargets.add(target);
        }
        return successTargets;
    }

    @Override
    public double getManaCost(CastData castData) {
        return 0.7 * heal.getValue();
    }
}
