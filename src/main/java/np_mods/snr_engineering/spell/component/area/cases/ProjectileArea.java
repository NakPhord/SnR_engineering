package np_mods.snr_engineering.spell.component.area.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.area.AreaContext;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.util.Utils;

import java.util.HashSet;
import java.util.Set;

public class ProjectileArea extends SpellArea {

    private final NumberParameter
            speed = new NumberParameter(Text.translatable("rune.parameter.speed"), 0.5, 0, 5, 0.1),
            width = new NumberParameter(Text.translatable("rune.parameter.width"), 2, 1, 11, 1),
            duration = new NumberParameter(Text.translatable("rune.parameter.duration"), 50, 0, 1000, 1);
    private final BooleanParameter affectOnOrigin = new BooleanParameter(Text.translatable("rune.parameter.affect_on_origin"), false);

    @Override
    public int getDuration() {
        return duration.getValue().intValue();
    }

    @Override
    protected Set<SpellTarget> getRawTargets(SpellTarget origin, int tick, AreaContext context) {
        Vec3d offset = context.getDirection().normalize().multiply(speed.getValue()).multiply(tick);

        double width = Math.max(this.width.getValue() - 1, 0.1);
        Vec3d widthVec =  context.getDirection().normalize().multiply(width / 2);
        int segmentsAmount = (int) Math.ceil(speed.getValue() / width * 2);
        Set<SpellTarget> targetList = new HashSet<>();

        for (int i = 0; i < segmentsAmount; i++) {
            targetList.addAll(Utils.getTargetsInBox(targetType, Box.of(context.getStart().add(offset).add(widthVec.multiply(i)), width, width, width), context.getWorld()));
        }

        if (!affectOnOrigin.getValue())
            targetList.remove(origin);

        return targetList;
    }

    @Override
    protected double getSelfManaCost(CastData data) {
        return 0.01 * (Math.pow(width.getValue(), 2) * speed.getValue() * duration.getValue() + Math.pow(width.getValue(), 3));
    }
}
