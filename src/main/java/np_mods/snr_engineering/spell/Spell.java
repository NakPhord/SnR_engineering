package np_mods.snr_engineering.spell;

import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.component.area.NoArea;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.component.element.Elements;
import np_mods.snr_engineering.spell.component.mana.ManaConsumable;
import np_mods.snr_engineering.spell.component.mana.ManaConsumptionType;
import np_mods.snr_engineering.spell.component.owner.SpellOwner;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.*;

public class Spell implements ManaConsumable {
    private static final int MAX_CAST_COUNT = 100;
    private int castCount = 0;

    List<SpellAction> actions = new ArrayList<>();
    List<Spell> childSpells = new ArrayList<>();
    SpellArea area = new NoArea();

    Element element = Elements.NO_ELEMENT;
    ManaConsumptionType manaConsumptionType = ManaConsumptionType.DYNAMIC;

    int tickDelay = 0;

    public boolean isComplete() {
        return !(area instanceof NoArea);
    }

    public void massiveCast(SpellOwner owner, Set<SpellTarget> sourceTargets) {
        castCount++;
        if (castCount >= MAX_CAST_COUNT)
            return;
        for (SpellTarget target : sourceTargets) cast(owner, target);
    }
    public void cast(SpellOwner owner, SpellTarget source){
        printSpell();

        if (!source.isExist())
            return;

        spentPreCastMana(owner);

        SpellArea area = this.area.clone();
        area.applyToSource(source);

        Set<SpellTarget> usedTargets = new HashSet<>();
        for (int tick = 0; tick <= area.getDuration(); tick++) {
            final int finalTick = tick;
            SnREngineering.TASK_HANDLER.addTask(
                    owner,
                    () -> processCastTick(owner, source, area, usedTargets, finalTick),
                    finalTick
            );
        }
    }

    private void processCastTick(SpellOwner owner, SpellTarget source, SpellArea area, Set<SpellTarget> usedTargets, int tick){
        Set<SpellTarget> targets = new HashSet<>(area.getTargets(source, tick));

        targets.removeAll(usedTargets);
        usedTargets.addAll(targets);

        targets.forEach(t -> t.addDirection(area.getDirection()));
        targets.forEach(SpellTarget::normalizeDirection);

        for (SpellAction action : actions) {
            spentMidCastMana(owner, targets.size(), action);

            SnREngineering.TASK_HANDLER.addTask(
                    owner,
                    () -> action.execute(owner, targets),
                    tickDelay
            );
        }
        for (Spell spell : childSpells) {
            SnREngineering.TASK_HANDLER.addTask(
                    owner,
                    () -> spell.massiveCast(owner, targets),
                    tickDelay
            );
        }
    }

    private void spentPreCastMana(SpellOwner owner) {
        if (manaConsumptionType == ManaConsumptionType.STATIC)
            this.spentMana(element, owner);
        if (manaConsumptionType == ManaConsumptionType.DYNAMIC)
            area.spentMana(element, owner);
    }
    private void spentMidCastMana(SpellOwner owner, int amount, SpellAction action) {
        if (manaConsumptionType == ManaConsumptionType.DYNAMIC) {
            for (int i = 0; i < amount; i++) {
                action.spentMana(element, owner);
            }
        }
    }

    @Override
    public double getManaCost() {
        double actionsManaCost = 0;
        for (SpellAction action : actions) {
            actionsManaCost += action.getStaticManaCost();
        }
        for (Spell spell : childSpells) {
            actionsManaCost += spell.getManaCost();
        }
        return (area.getManaCost() + (double) ((area.getMaxTargets() + 1) / 2) * actionsManaCost);
    }

    public void printSpell() {
        System.out.println(this);
        System.out.println("Actions: {");
        actions.forEach(d -> System.out.println("    " + d.getClass().getSimpleName()));
        System.out.println("}");
        System.out.println("ChildSpells: {");
        childSpells.forEach(d -> System.out.println("    " + d));
        System.out.println("}");
        System.out.println("Area: " + area);
        area.printParams();
        System.out.println("Element: " + element);
        System.out.println("ManaConsumption: " + manaConsumptionType);
        System.out.println("Delay: " + tickDelay);
    }
}