package np_mods.snr_engineering.server.spell;

import net.minecraft.util.math.Vec3d;
import np_mods.snr_engineering.server.spell.area.SelfArea;
import np_mods.snr_engineering.server.spell.area.SpellArea;
import np_mods.snr_engineering.server.spell.action.SpellAction;
import np_mods.snr_engineering.server.spell.target.SpellTarget;
import np_mods.snr_engineering.server.spell.target.SpellTargetType;

import java.util.List;
import java.util.Set;

public class Spell implements SpellAction {

    private SpellArea area;
    private List<SpellAction> actions;
    private SpellTargetType targetType;

    public Spell() {
        area = new SelfArea();
        actions = List.of();
        targetType = SpellTargetType.PLAYER;
    }

    public Spell(Spell another) {
        this.area = another.area;
        this.actions = another.actions;
        this.targetType = another.targetType;
    }

    public void addAction(SpellAction action) {
        actions.add(action);
    }

    public void setActions(List<SpellAction> actions) {
        this.actions = actions;
    }

    public void setArea(SpellArea area) {
        this.area = area;
    }

    public void setTargetType(SpellTargetType targetType) {
        this.targetType = targetType;
    }

    public void cast(SpellTarget origin, Vec3d direction) {
        Set<SpellTarget> targets = area.getTargets(origin, direction, targetType);
        for (SpellAction action : actions)
            for (SpellTarget target : targets)
                action.applyEffect(target, direction);
    }

    @Override
    public void applyEffect(SpellTarget origin, Vec3d direction) {
        cast(origin, direction);
    }
}
