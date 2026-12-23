package np_mods.snr_engineering.spell.component.priority.cases;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.priority.TargetPriority;
import np_mods.snr_engineering.spell.component.target.cases.LivingEntityTarget;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

public class LessHpPriority extends TargetPriority {

    @Override
    public int compare(SpellTarget o1, SpellTarget o2, Vec3d sourcePosition) {
        if(!o1.getType().is(SpellTargetType.LIVING_ENTITY_CONSEQUENCES) || !o2.getType().is(SpellTargetType.LIVING_ENTITY_CONSEQUENCES)) {
            if (o1.getType().is(SpellTargetType.LIVING_ENTITY_CONSEQUENCES))
                return -1;
            if (o2.getType().is(SpellTargetType.LIVING_ENTITY_CONSEQUENCES))
                return 1;
            return 0;
        }

        double o1Hp = ((LivingEntity) ((LivingEntityTarget) o1).getEntity()).getHealth();
        double o2Hp = ((LivingEntity) ((LivingEntityTarget) o2).getEntity()).getHealth();
        return Double.compare(o1Hp, o2Hp);
    }

    @Override
    public double getManaCost(CastData data) {
        return 2;
    }
}
