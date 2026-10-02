package np_mods.snr_engineering.spell.component.target.cases;

import net.minecraft.entity.LivingEntity;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

public class LivingEntityTarget extends EntityTarget {

    public LivingEntityTarget(LivingEntity livingEntity) {
        super(livingEntity);
    }

    @Override
    public SpellTargetType getType() {
        return new SpellTargetType(SpellTargetType.LIVING_ENTITY);
    }
}
