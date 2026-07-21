package np_mods.snr_engineering.spell;

import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.exception.OutOfManaException;
import np_mods.snr_engineering.spell.component.area.NoArea;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.condition.SpellCondition;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;
import np_mods.snr_engineering.spell.component.mana.ManaConsumable;
import np_mods.snr_engineering.spell.component.mana.ManaConsumptionType;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.*;

public class Spell implements ManaConsumable {
    private static final int MAX_CAST_COUNT = 10000;
    private int castCount = 0;

    List<SpellAction> actions = new ArrayList<>();
    List<Spell> childSpells = new ArrayList<>();
    SpellArea area = new NoArea();

    boolean isPassive = false;

    List<SpellCondition> conditions = new ArrayList<>();

    Element element = Elements.NO_ELEMENT;
    ManaConsumptionType manaConsumptionType = ManaConsumptionType.DYNAMIC;

    int tickDelay = 0;

    boolean isComplete() {
        return !(area instanceof NoArea);
    }

    public boolean isConditionsMet(CastData castData, SpellTarget source) {
        for (SpellCondition condition : conditions) {
            if (!condition.isMet(castData, source)) return false;
        }
        return true;
    }
    public List<SpellCondition> getConditions() {
        return new ArrayList<>(conditions);
    }

    public void preCast(CastData castData, Set<SpellTarget> sourceTargets) {
        castCount++;
        if (castCount >= MAX_CAST_COUNT) return;

        for (SpellTarget source : sourceTargets) {
            if (!source.isExist()) return;

            if (isConditionsMet(castData, source)) {
                try { spendPreCastMana(castData); } catch (OutOfManaException ignored) { return; }
                midCast(castData, source);
            } else {
                if (!isPassive) return;
                try { spendPreCastMana(castData); } catch (OutOfManaException ignored) { return; }
                SnREngineering.PASSIVE_SPELL_HANDLER.addTask(this, castData, source);
                return;
            }
        }
    }
    public void midCast(CastData castData, SpellTarget source) {
        SpellArea area = this.area.clone();
        area.applyToSource(source);

        Set<SpellTarget> usedTargets = new HashSet<>();
        for (int tick = 0; tick <= area.getDuration(); tick++) {
            final int finalTick = tick;
            SnREngineering.SPELL_HANDLER.addTask(
                    () -> {
                        try {
                            midCastTick(castData, source, area, usedTargets, finalTick);
                        } catch (OutOfManaException ignored) {
                        }
                    },
                    finalTick
            );
        }
    }
    private void midCastTick(CastData castData, SpellTarget source, SpellArea area, Set<SpellTarget> usedTargets, int tick) {
        Set<SpellTarget> targets = new HashSet<>(area.getTargets(source, tick));

        targets.removeAll(usedTargets);
        usedTargets.addAll(targets);

        targets.forEach(t -> t.setDirection(area.getDirection()));

        for (SpellAction action : actions) {
            castData.incrementComponentUses(action.getClass());
            spendMidCastMana(castData, targets, action);

            SnREngineering.SPELL_HANDLER.addTask(
                    () -> action.execute(castData, element, area.getDirection(), targets),
                    tickDelay
            );
        }
        for (Spell spell : childSpells) {
            SnREngineering.SPELL_HANDLER.addTask(
                    () -> spell.preCast(castData, targets),
                    tickDelay
            );
        }
    }

    private void spendPreCastMana(CastData castData) {
        if (manaConsumptionType == ManaConsumptionType.STATIC)
            this.spentMana(element, castData);
        if (manaConsumptionType == ManaConsumptionType.DYNAMIC)
            area.spentMana(element, castData);
    }
    private void spendMidCastMana(CastData castData, Set<SpellTarget> targets, SpellAction action) {
        if (manaConsumptionType == ManaConsumptionType.DYNAMIC) {
            for (SpellTarget target : targets) {
                CastData cloneData = castData.clone();
                cloneData.setTarget(target);
                action.spentMana(element, cloneData);
            }
        }
    }

    @Override
    public double getManaCost(CastData castData) {
        double actionsManaCost = 0;
        for (SpellAction action : actions) {
            actionsManaCost += action.getStaticManaCost(castData);
        }
        for (Spell spell : childSpells) {
            actionsManaCost += spell.getManaCost(castData);
        }
        return (area.getManaCost(castData) + (double) ((area.getMaxTargets() + 1) / 2) * actionsManaCost);
    }

    public void printSpell() {
        System.out.println(this);
        System.out.println("Actions: {");
        actions.forEach(d -> System.out.println("    " + d.getClass().getSimpleName()));
        System.out.println("}");
        System.out.println("ChildSpells: {");
        childSpells.forEach(Spell::printSpell);
        System.out.println("}");
        System.out.println("Area: " + area);
        area.printParams();
        System.out.println("Element: " + element);
        System.out.println("ManaConsumption: " + manaConsumptionType);
        System.out.println("Delay: " + tickDelay);
    }
}