package np_mods.snr_engineering.spell;

import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.direction.DirectionModifier;
import np_mods.snr_engineering.spell.component.mana.ManaConsumptionType;
import np_mods.snr_engineering.spell.component.priority.TargetPriority;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;
import java.util.ArrayList;
import java.util.List;

public class CompiledSpell {
    private static final int INFINITE = -1;

    public final Spell spell;

    public SpellTargetType targetType;
    public List<DirectionModifier> directionModifiers;
    public List<TargetPriority> targetPriorities;
    public int maxTargets, maxTargetsPerTick;

    public CompiledSpell() {
        spell = new Spell(ManaConsumptionType.DYNAMIC, 0);

        targetType = SpellTargetType.ALL.clone();
        directionModifiers = new ArrayList<>();
        targetPriorities = new ArrayList<>();
        maxTargets = INFINITE;
        maxTargetsPerTick = INFINITE;
    }
    public CompiledSpell(CompiledSpell parentState) {
        spell = new Spell(parentState.spell.manaConsumptionType, parentState.spell.tickDelay);

        directionModifiers = new ArrayList<>(parentState.directionModifiers);
        targetPriorities = new ArrayList<>(parentState.targetPriorities);
        targetType = parentState.targetType.clone();
        maxTargets = parentState.maxTargets;
        maxTargetsPerTick = parentState.maxTargetsPerTick;
    }

    public void addAction(SpellAction action) {
        spell.actions.add(action);
    }
    public void addActions(List<SpellAction> actions) {
        spell.actions.addAll(actions);
    }

    public void addChildSpell(Spell childSpell) {
        spell.childSpells.add(childSpell);
    }
    public void addChildSpells(List<Spell> childSpells) {
        spell.childSpells.addAll(childSpells);
    }
    public void removeChildSpell(Spell childSpell) {
        spell.childSpells.remove(childSpell);
    }

    public void setArea(SpellArea area) {
        spell.area = area;
    }

    public void addDelay(int delay) {
        spell.tickDelay += delay;
    }
    public void changeToStatic() {
        spell.manaConsumptionType = ManaConsumptionType.STATIC;
    }

    public boolean isStatic() {
        ManaConsumptionType manaType = spell.manaConsumptionType;
        return manaType == ManaConsumptionType.STATIC || manaType == ManaConsumptionType.POST_STATIC;
    }

    public List<Spell> getChildSpells() {
        return new ArrayList<>(spell.childSpells);
    }

    public void resetTargetType() {
        targetType = SpellTargetType.ALL.clone();
    }

    public void removeUnfinishedChildren () {
        List<SpellAction> childActions = new ArrayList<>();
        List<Spell> childChildSpells = new ArrayList<>();

        for (Spell childSpell : getChildSpells()) {
            if (childSpell.isComplete())
                continue;

            childActions.addAll(childSpell.getActions());
            childChildSpells.addAll(childSpell.getChildSpells());
            removeChildSpell(childSpell);
        }

        addActions(childActions);
        addChildSpells(childChildSpells);
    }
}
