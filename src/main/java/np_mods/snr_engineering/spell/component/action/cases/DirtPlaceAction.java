package np_mods.snr_engineering.spell.component.action.cases;


import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import np_mods.snr_engineering.spell.CastData;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.cases.BlockTarget;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

import java.util.HashSet;
import java.util.Set;

public class DirtPlaceAction extends SpellAction {

    private static final int DIRT_ID = 10;

    @Override
    public void applyEffect(SpellOwner owner, Set<SpellTarget> targets) {
        for (SpellTarget target : targets) {
            BlockTarget blockTarget = (BlockTarget) target;

            World world = blockTarget.getWorld();
            BlockPos blockPos = blockTarget.getBlockPos();
            BlockState state = world.getBlockState(blockPos);

            world.setBlockState(blockPos, Block.getStateFromRawId(DIRT_ID));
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
        return 5;
    }

    @Override
    public void spentMana(Element element, CastData castData) {
        super.spentMana(Elements.EARTH, castData);
    }
}
