package np_mods.snr_engineering.spell.component.target.cases;

import net.minecraft.entity.Entity;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

public class PlayerTarget extends LivingEntityTarget {

    public PlayerTarget(Entity entity) {
        super(entity);
    }

    @Override
    public SpellTargetType getType() {
        return new SpellTargetType(SpellTargetType.PLAYER);
    }
}
