package np_mods.snr_engineering.spell;

import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.area.NoArea;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.mana.ManaConsumptionType;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.*;

public class Spell {

    List<SpellAction> actions;
    List<Spell> childSpells;
    SpellArea area;

    private static final boolean NOT_ENOUGH_MANA = true;
    ManaConsumptionType manaConsumptionType;

    int tickDelay;

    private static final int MAX_CAST_COUNT = 100;
    private int castCount = 0;

    public Spell(ManaConsumptionType manaConsumptionType, int tickDelay) {
        area = new NoArea();
        actions = new ArrayList<>();
        childSpells = new ArrayList<>();

        this.manaConsumptionType = manaConsumptionType;
        this.tickDelay = tickDelay;
    }

    public List<SpellAction> getActions() {
        return Collections.unmodifiableList(actions);
    }
    public List<Spell> getChildSpells() {
        return Collections.unmodifiableList(childSpells);
    }

    public boolean isComplete() {
        return !(area instanceof NoArea);
    }

    public void massiveCast(SpellOwner owner, Set<SpellTarget> sourceTargets) {
        castCount++;
        if (castCount >= MAX_CAST_COUNT)
            return;
        for (SpellTarget target : sourceTargets) cast(owner, target);
    }
    public void cast(SpellOwner owner, SpellTarget source) {
        if (!source.isExist())
            return;

        if (spentPreCastMana(owner) == NOT_ENOUGH_MANA)
            return;

        SpellArea area = this.area.clone();
        area.applyToSource(source);

        Set<SpellTarget> usedTargets = new HashSet<>();
        for (int tick = 0; tick <= area.getDuration(); tick++) {
            final int finalTick = tick;
            SnREngineering.TASK_HANDLER.addTask(
                    () -> processCastTick(owner, source, area, usedTargets, finalTick),
                    finalTick
            );
        }
    }

    private void processCastTick(SpellOwner owner, SpellTarget source, SpellArea area, Set<SpellTarget> usedTargets, int tick) {
        Set<SpellTarget> targets = new HashSet<>(area.getTargets(source, tick));

        targets.removeAll(usedTargets);
        usedTargets.addAll(targets);

        targets.forEach(t -> t.addDirection(area.getDirection()));
        targets.forEach(SpellTarget::normalizeDirection);

        for (SpellAction action : actions) {
            if (spentMidCastMana(owner, targets, action) == NOT_ENOUGH_MANA)
                return;

            SnREngineering.TASK_HANDLER.addTask(
                    () -> action.execute(owner, targets),
                    tickDelay
            );
        }
        for (Spell spell : childSpells) {
            SnREngineering.TASK_HANDLER.addTask(
                    () -> spell.massiveCast(owner, targets),
                    tickDelay
            );
        }
    }

    private boolean spentPreCastMana(SpellOwner owner) {
        if (manaConsumptionType == ManaConsumptionType.STATIC)
            return owner.changeMana(-getManaCost());
        if (manaConsumptionType == ManaConsumptionType.DYNAMIC)
            return owner.changeMana(-area.getManaCost());
        return false;
    }
    private boolean spentMidCastMana(SpellOwner owner, Set<SpellTarget> targets, SpellAction action) {
        if (manaConsumptionType == ManaConsumptionType.DYNAMIC) {
            return owner.changeMana(targets.size() * -action.getManaCost());
        }
        return false;
    }

    public double getManaCost() {
        double actionsManaCost = 0;
        for (SpellAction action : actions)
            actionsManaCost += action.getManaCost();
        return (area.getManaCost() + Math.ceil(area.getMaxTargets() / 2.0) * actionsManaCost);
    }
}