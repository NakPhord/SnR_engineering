package np_mods.snr_engineering.spell.component.action.cases;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.cases.LivingEntityTarget;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

import java.util.HashSet;
import java.util.Set;

public class TeleportAction extends SpellAction {

    @Override
    public void applyEffect(SpellOwner owner, Element element,Vec3d direction,  Set<SpellTarget> targets) {
        for (SpellTarget target : targets) {
            LivingEntity livingEntity = (LivingEntity) ((LivingEntityTarget) owner.getTarget()).getEntity();

            Vec3d pos = target.getCastPos();
            livingEntity.teleport(pos.x, pos.y, pos.z);
        }
    }

    @Override
    public Set<SpellTarget> getSuccessTargets(SpellOwner owner, Set<SpellTarget> targets) {
        Set<SpellTarget> successTargets = new HashSet<>();
        for (SpellTarget target : targets) {
            if (!owner.getTarget().getType().is(SpellTargetType.LIVING_ENTITY_CONSEQUENCES))
                continue;

            successTargets.add(target);
        }
        return successTargets;
    }

    @Override
    public double getManaCost(CastData castData) {
        if (castData.getTarget() != null) {
            return castData.getOwner().getTarget().getRealPos().subtract(castData.getTarget().getCastPos()).length();
        }
        return 0;
    }
}
