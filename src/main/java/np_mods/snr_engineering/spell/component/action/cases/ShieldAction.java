package np_mods.snr_engineering.spell.component.action.cases;

import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.registry.CardinalComponents;
import np_mods.snr_engineering.spell.processing.CastData;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.owner.cases.PlayerOwner;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import np_mods.snr_engineering.spell.component.target.SpellTarget;
import np_mods.snr_engineering.spell.component.target.cases.PlayerTarget;

import java.util.Set;

public class ShieldAction extends SpellAction {

    private final NumberParameter shield = new NumberParameter(Text.translatable("rune.parameter.shield"), 10, 0, 20, 1);

    @Override
    protected void applyEffect(SpellOwner owner, Element element, Vec3d direction, Set<SpellTarget> targets) {
        for (SpellTarget target : targets) {
            Entity player = ((PlayerTarget) target).getEntity();
            CardinalComponents.MANA_SHIELD.get(player).addShield(shield.getValue(), element, player);
        }
    }

    @Override
    public Set<SpellTarget> getSuccessTargets(SpellOwner owner, Set<SpellTarget> targets) {
        if (owner instanceof PlayerOwner)
            return Set.of(owner.getTarget());
        else
            return Set.of();
    }

    @Override
    public double getManaCost(CastData data) {
        return shield.getValue();
    }
}
