package np_mods.snr_engineering.spell.component.area.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.util.Utils;

import java.util.HashSet;
import java.util.Set;

public class ProjectileArea extends SpellArea {

    public ProjectileArea() {
        super(3);
        addParameter("Speed", new NumberParameter(Text.translatable("rune.parameter.speed"), 0.5, 0, 5, 0.1));
        addParameter("Width", new NumberParameter(Text.translatable("rune.parameter.width"), 3, 1, 11, 1));
        addParameter("Duration", new NumberParameter(Text.translatable("rune.parameter.duration"), 200, 0, 1000, 1));
        addParameter("Affect on origin", new BooleanParameter(Text.translatable("rune.parameter.affect_on_origin"), false));
    }

    @Override
    public int getDuration() {
        return getParameterValue("Duration", Double.class).intValue();
    }

    @Override
    protected Set<SpellTarget> getRawTargets(SpellTarget origin, int tick) {
        double speed = getParameterValue("Speed", Double.class);
        Vec3d offset = direction.normalize().multiply(speed).multiply(tick);

        double width = getParameterValue("Width", Double.class) - 1;
        Set<SpellTarget> targetList = new HashSet<>(Utils.getTargetsInBox(targetType, Box.of(start.add(offset), width, width, width), world));

        boolean affectOnOrigin = getParameterValue("Affect on origin", Boolean.class);
        if (!affectOnOrigin)
            targetList.remove(origin);

        return targetList;
    }
}
