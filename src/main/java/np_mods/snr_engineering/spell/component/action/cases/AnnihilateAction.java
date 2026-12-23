package np_mods.snr_engineering.spell.component.action.cases;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;
import np_mods.snr_engineering.spell.component.target.cases.BlockTarget;

import java.util.HashSet;
import java.util.Set;

public class AnnihilateAction extends SpellAction {

    @Override
    protected void applyEffect(SpellOwner owner, Element element, Vec3d direction, Set<SpellTarget> targets) {
        for (SpellTarget target : targets) {
            BlockTarget block = (BlockTarget) target;

            World world = block.getWorld();
            BlockPos blockPos = block.getBlockPos();

            world.removeBlock(blockPos, false);
        }
    }

    @Override
    public Set<SpellTarget> getSuccessTargets(SpellOwner owner, Set<SpellTarget> targets) {
        Set<SpellTarget> successTargets = new HashSet<>();
        for (SpellTarget target : targets) {
            if (!target.getType().is(SpellTargetType.BLOCK_CONSEQUENCES))
                continue;

            BlockTarget block = (BlockTarget) target;

            World world = block.getWorld();
            BlockPos blockPos = block.getBlockPos();
            BlockState state = world.getBlockState(blockPos);
            if (state.getBlock().getHardness() < 0 || state.isAir() || state.isLiquid())
                continue;

            successTargets.add(target);
        }
        return successTargets;
    }

    @Override
    public double getManaCost(CastData data) {
        return 0.2;
    }
}
