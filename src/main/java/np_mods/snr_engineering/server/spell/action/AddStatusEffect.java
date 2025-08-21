package np_mods.snr_engineering.server.spell.action;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.server.spell.target.EntityTarget;
import np_mods.snr_engineering.server.spell.target.SpellTarget;
import np_mods.snr_engineering.server.spell.target.SpellTargetType;



public class AddStatusEffect implements SpellAction{

    private StatusEffectInstance effect;

    public AddStatusEffect(StatusEffectInstance effect) {
        this.effect = effect;
    }

    public void applyEffect(SpellTarget target, Vec3d direction) {
        if (target.getType() == SpellTargetType.BLOCK)
            return;
        Entity entity = ((EntityTarget) target).getEntity();
        if (!(entity instanceof LivingEntity))
            return;
        LivingEntity livingEntity = (LivingEntity) entity;
        livingEntity.addStatusEffect(effect);
    }
}
