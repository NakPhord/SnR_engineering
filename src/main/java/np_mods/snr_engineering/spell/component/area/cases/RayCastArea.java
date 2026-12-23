package np_mods.snr_engineering.spell.component.area.cases;

import net.minecraft.text.Text;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.area.AreaContext;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.util.Utils;

import java.util.Set;

public class RayCastArea extends SpellArea{

    private final NumberParameter range = new NumberParameter(Text.translatable("rune.parameter.range"), 10, 1, 50, 1);
    private final BooleanParameter blockSide = new BooleanParameter(Text.translatable("rune.parameter.block_side"), false);

    @Override
    public int getDuration() {
        return INSTANT;
    }

    @Override
    protected Set<SpellTarget> getRawTargets(SpellTarget origin, int tick, AreaContext context) {
        SpellTarget target = Utils.raycastTarget(
                origin,
                targetType,
                context.getStart(),
                Utils.copyVec3d(context.getDirection()).multiply(range.getValue()),
                blockSide.getValue()
        );
        if (target != null)
            return Set.of(target);
        return Set.of();
    }

    @Override
    protected double getSelfManaCost(CastData data) {
        return 0.05 * range.getValue();
    }
}
