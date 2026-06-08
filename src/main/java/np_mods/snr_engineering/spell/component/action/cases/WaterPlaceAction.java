package np_mods.snr_engineering.spell.component.action.cases;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import np_mods.snr_engineering.spell.CastData;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;
import np_mods.snr_engineering.spell.component.target.cases.BlockTarget;

import java.util.HashSet;
import java.util.Set;

public class WaterPlaceAction extends SpellAction {
    @Override
    public void applyEffect(SpellOwner owner, Element element, Vec3d direction, Set<SpellTarget> targets) {
        for (SpellTarget target : targets) {
            BlockTarget blockTarget = (BlockTarget) target;

            World world = blockTarget.getWorld();
            BlockPos blockPos = blockTarget.getBlockPos();
            BlockState state = world.getBlockState(blockPos);

            world.setBlockState(blockPos, Blocks.WATER.getDefaultState());
        }
    }

    @Override
    protected Set<SpellTarget> getSuccessTargets(SpellOwner owner, Set<SpellTarget> targets) {
        Set<SpellTarget> successTargets = new HashSet<>();
        for (SpellTarget target : targets) {
            if (!target.getType().is(SpellTargetType.BLOCK_CONSEQUENCES))
                continue;

            BlockTarget blockTarget = (BlockTarget) target;

            World world = blockTarget.getWorld();
            BlockPos blockPos = blockTarget.getBlockPos();
            BlockState state = world.getBlockState(blockPos);
            if (!state.isReplaceable())
                continue;

            successTargets.add(target);
        }
        return successTargets;
    }

    @Override
    public double getManaCost(CastData castData) {
        return 0.2;
    }

    @Override
    public void spentMana(Element element, CastData castData) {
        super.spentMana(Elements.WATER, castData);
    }
}
