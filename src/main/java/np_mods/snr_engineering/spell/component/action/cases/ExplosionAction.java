package np_mods.snr_engineering.spell.component.action.cases;

import net.minecraft.entity.damage.DamageSource;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.cases.EntityTarget;

import java.util.Set;

public class ExplosionAction extends SpellAction {

    private final NumberParameter power = new NumberParameter(Text.translatable("rune.parameter.power"), 2, 1, 10, 1);

    @Override
    protected void applyEffect(SpellOwner owner, Element element, Vec3d direction, Set<SpellTarget> targets) {
        for (SpellTarget target : targets) {
            World world = target.getWorld();
            Vec3d pos = target.getRealPos();

            DamageSource damageSource = new DamageSource(
                    world.getRegistryManager()
                            .get(RegistryKeys.DAMAGE_TYPE)
                            .entryOf(element.getDamageType()),
                    owner.getTarget() instanceof EntityTarget entityTarget ? entityTarget.getEntity() : null
            );

            world.createExplosion(
                    null,
                    damageSource,
                    null,
                    pos,
                    power.getValue().floatValue(),
                    element == Elements.FIRE,
                    (element == Elements.WATER) ? World.ExplosionSourceType.NONE : World.ExplosionSourceType.TNT);
        }
    }

    @Override
    public Set<SpellTarget> getSuccessTargets(SpellOwner owner, Set<SpellTarget> targets) {
        return targets;
    }

    @Override
    public double getManaCost(CastData data) {
        return 3 * Math.pow(power.getValue(), 1.5) * data.getComponentUses(getIdentifier());
    }
}
