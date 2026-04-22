package np_mods.snr_engineering.spell;

import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.condition.SpellCondition;
import np_mods.snr_engineering.spell.component.direction.DirectionModifier;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.mana.ManaConsumptionType;
import np_mods.snr_engineering.spell.component.priority.TargetPriority;
import np_mods.snr_engineering.spell.component.target.SpellTargetType;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

public class CompiledSpell<T extends Spell> {
    protected final T spell;

    private final SpellTargetType targetType;
    private final List<DirectionModifier> directionModifiers;
    private final List<TargetPriority> targetPriorities;
    private int maxTargets, maxTargetsPerTick;

    public CompiledSpell() {
        spell = (T) new Spell();

        targetType = new SpellTargetType();
        directionModifiers = new ArrayList<>();
        targetPriorities = new ArrayList<>();
        maxTargets = SpellArea.INFINITE;
        maxTargetsPerTick = SpellArea.INFINITE;
    }
    public CompiledSpell(CompiledSpell parentState) {
        this(parentState, (Class<T>) Spell.class);
    }
    protected CompiledSpell(CompiledSpell parentState, Class<T> spellClass){
        try {
            spell = spellClass.getConstructor().newInstance();
        } catch (NoSuchMethodException | InvocationTargetException | InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        spell.manaConsumptionType = parentState.spell.manaConsumptionType;
        spell.tickDelay = parentState.spell.tickDelay;
        spell.conditions = new ArrayList<>(parentState.spell.conditions);
        directionModifiers = new ArrayList<>(parentState.directionModifiers);
        targetPriorities = new ArrayList<>(parentState.targetPriorities);
        targetType = parentState.targetType.clone();
        maxTargets = parentState.maxTargets;
        maxTargetsPerTick = parentState.maxTargetsPerTick;
    }

    public T getSpell() {
        return spell;
    }

    public void addAction(SpellAction action, CompiledSpell successSpell) {
        if(isStatic()) successSpell.getSpell().manaConsumptionType = ManaConsumptionType.POST_STATIC;
        action.setSuccessSpell(successSpell.getSpell());
        spell.actions.add(action);
    }
    private void addActions(List<SpellAction> actions) {
        spell.actions.addAll(actions);
    }

    public void addChildSpell(Spell childSpell) {
        if (isStatic()) childSpell.manaConsumptionType = ManaConsumptionType.POST_STATIC;
        spell.childSpells.add(childSpell);
    }
    public void removeUnfinishedChildren () {
        List<SpellAction> childActions = new ArrayList<>();
        List<Spell> childChildSpells = new ArrayList<>();

        for (Spell childSpell : new ArrayList<>(spell.childSpells)) {
            if (childSpell.isComplete())
                continue;

            childActions.addAll(childSpell.actions);
            childChildSpells.addAll(childSpell.childSpells);
            spell.childSpells.remove(childSpell);
        }

        addActions(childActions);
        spell.childSpells.addAll(childChildSpells);
    }

    public void setArea(SpellArea area) {
        area.setTargetType(targetType);
        area.setDirectionModifiers(directionModifiers);
        area.setPriorities(targetPriorities);
        area.setMaxTargets(maxTargets, maxTargetsPerTick);
        spell.area = area;
    }

    public void mergeTargetType(SpellTargetType type) {
        targetType.merge(type);
        updateTargetTypes();
    }

    public void addDirectionModifier(DirectionModifier modifier) {
        directionModifiers.add(modifier);
        updateTargetTypes();
    }
    private void updateTargetTypes() {
        directionModifiers.forEach(m -> m.setType(targetType));
    }

    public void addTargetPriority(TargetPriority priority) {
        targetPriorities.add(priority);
    }

    public void addCondition(SpellCondition condition) {
        spell.conditions.add(condition);
    }

    public void setElement(Element element) {
        spell.element = element;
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

    public void makePassive() {
        spell.isPassive = true;
    }

    public void setMaxTargets(int maxTargets, boolean isPerTick) {
        if (isPerTick)
            maxTargetsPerTick = maxTargets;
        else
            this.maxTargets = maxTargets;
    }
}
