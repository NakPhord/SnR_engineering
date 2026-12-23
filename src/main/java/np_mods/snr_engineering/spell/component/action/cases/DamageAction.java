package np_mods.snr_engineering.spell.component.action.cases;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.*;
import np_mods.snr_engineering.spell.component.target.cases.EntityTarget;
import np_mods.snr_engineering.spell.component.target.cases.LivingEntityTarget;

import java.util.HashSet;
import java.util.Set;

public class DamageAction extends SpellAction {

    private final NumberParameter damage = new NumberParameter(Text.translatable("rune.parameter.damage"), 10, 1, 30, 1);

    @Override
    public void applyEffect(SpellOwner owner, Element element, Vec3d direction, Set<SpellTarget> targets) {
        for (SpellTarget target : targets) {
            LivingEntity livingEntity = (LivingEntity) ((LivingEntityTarget) target).getEntity();

            DamageSource damageSource = new DamageSource(
                    target.getWorld().getRegistryManager()
                            .get(RegistryKeys.DAMAGE_TYPE)
                            .entryOf(element.getDamageType()),
                    owner.getTarget() instanceof EntityTarget entityTarget ? entityTarget.getEntity() : null
            );

            livingEntity.damage(damageSource, damage.getValue().floatValue());
        }
    }

    @Override
    public Set<SpellTarget> getSuccessTargets(SpellOwner owner, Set<SpellTarget> targets) {
        Set<SpellTarget> successTargets = new HashSet<>();
        for (SpellTarget target : targets) {
            if (!target.getType().is(SpellTargetType.LIVING_ENTITY_CONSEQUENCES))
                continue;
            successTargets.add(target);
        }
        return successTargets;
    }

    @Override
    public double getManaCost(CastData castData) {
        return Math.pow(damage.getValue(), 1.2) * castData.getComponentUses(getIdentifier());
    }
}
