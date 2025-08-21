package np_mods.snr_engineering.server.spell.action;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.server.SpellDamageTypes;
import np_mods.snr_engineering.server.spell.target.EntityTarget;
import np_mods.snr_engineering.server.spell.target.SpellTarget;
import np_mods.snr_engineering.server.spell.target.SpellTargetType;

public class DamageAction implements SpellAction{

    private float damage;

    public DamageAction () {
        this.damage = 10;
    }

    @Override
    public void applyEffect(SpellTarget target, Vec3d direction) {
        if (target.getType() == SpellTargetType.BLOCK)
            return;
        Entity entity = ((EntityTarget) target).getEntity();
        if (!(entity instanceof LivingEntity))
            return;
        LivingEntity livingEntity = (LivingEntity) entity;

        DamageSource damageSource = new DamageSource(
                target.getWorld().getRegistryManager()
                        .get(RegistryKeys.DAMAGE_TYPE)
                        .entryOf(SpellDamageTypes.BASIC_SPELL_DAMAGE)
        );

        livingEntity.damage(damageSource, damage);
    }
}
