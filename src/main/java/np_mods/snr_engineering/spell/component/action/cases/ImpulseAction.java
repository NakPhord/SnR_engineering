package np_mods.snr_engineering.spell.component.action.cases;

import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;
import np_mods.snr_engineering.spell.component.target.cases.EntityTarget;

import java.util.HashSet;
import java.util.Set;

public class ImpulseAction extends SpellAction {

    private final NumberParameter power = new NumberParameter(Text.translatable("rune.parameter.power"), 2, 1, 10, 1);

    @Override
    protected void applyEffect(SpellOwner owner, Element element, Vec3d direction, Set<SpellTarget> targets) {
        for (SpellTarget target : targets) {
            ((EntityTarget) target).getEntity().addVelocity(direction.normalize().multiply(power.getValue() / 2));
            ((EntityTarget) target).getEntity().velocityModified = true;
        }
    }

    @Override
    public Set<SpellTarget> getSuccessTargets(SpellOwner owner, Set<SpellTarget> targets) {
        Set<SpellTarget> successTargets = new HashSet<>();
        for (SpellTarget target : targets) {
            if (!target.getType().is(SpellTargetType.ENTITY_CONSEQUENCES))
                continue;
            successTargets.add(target);
        }
        return successTargets;
    }

    @Override
    public double getManaCost(CastData data) {
        return 0.5 * Math.pow(power.getValue(), 2);
    }

    @Override
    public void spentMana(Element element, CastData castData) {
        super.spentMana(Elements.AIR, castData);
    }}
