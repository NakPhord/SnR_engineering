package np_mods.snr_engineering.spell.component.target.cases;

import net.minecraft.entity.Entity;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

public class ItemTarget extends EntityTarget {
    public ItemTarget(Entity entity) {
        super(entity);
    }

    @Override
    public SpellTargetType getType() {
        return new SpellTargetType(SpellTargetType.ITEM);
    }
}
