package np_mods.snr_engineering.spell.component.target.cases;

import net.minecraft.entity.player.PlayerEntity;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

public class PlayerTarget extends LivingEntityTarget {

    public PlayerTarget(PlayerEntity player) {
        super(player);
    }

    @Override
    public SpellTargetType getType() {
        return new SpellTargetType(SpellTargetType.PLAYER);
    }
}
