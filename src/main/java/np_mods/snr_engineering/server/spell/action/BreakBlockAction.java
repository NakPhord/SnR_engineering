package np_mods.snr_engineering.server.spell.action;

import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.server.spell.target.BlockTarget;
import np_mods.snr_engineering.server.spell.target.SpellTarget;

public class BreakBlockAction implements SpellAction {

    private boolean isDropped;

    public BreakBlockAction() {
        this.isDropped = false;
    }

    @Override
    public void applyEffect(SpellTarget target, Vec3d direction) {
        if (!(target instanceof BlockTarget block))
            return;
        if (block.getWorld().getBlockState(block.getBlockPos()).getBlock().getHardness() < 0)
            return;
        block.getWorld().breakBlock(block.getBlockPos(), isDropped);
    }
}
