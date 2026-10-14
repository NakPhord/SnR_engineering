package np_mods.snr_engineering.spell;

import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.exception.OutOfManaException;
import np_mods.snr_engineering.handler.TickingTask;
import np_mods.snr_engineering.handler.TickingTaskHandler;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.component.target.SpellTarget;

import java.util.*;

public class SpellProcessor implements TickingTask {
    private static final int MAX_CAST_COUNT = 100000;
    private int castCount = 0;

    private final Map<Integer, List<AppliedSpell>> processedSpells = new HashMap<>();
    private final CastData castData;
    private int tick = 0;

    public SpellProcessor(Spell spell, CastData castData, Set<SpellTarget> sources) {
        this.castData = castData;
        preCast(spell, sources);
        tick = 0;
        TickingTaskHandler.addTask(this);
    }

    @Override
    public boolean tick() {
        while (processedSpells.containsKey(tick)) {
            List<AppliedSpell> appliedSpells = processedSpells.get(tick);
            processedSpells.remove(tick);

            try { appliedSpells.forEach(this::midCastTick); } catch (OutOfManaException ignored) { return false; }
        }

        tick++;
        return processedSpells.isEmpty();
    }

    private void preCast(Spell spell, Set<SpellTarget> sources) {
        castCount++;
        if (castCount >= MAX_CAST_COUNT) return;

        for (SpellTarget source : sources) {
            if (!source.isExist()) continue;

            if (spell.isConditionsMet(castData, source)) {
                try { spell.spendPreCastMana(castData); } catch (OutOfManaException ignored) { return; }
                midCast(spell, source);
            } else {
                if (!spell.isPassive()) continue;
                try { spell.spendPreCastMana(castData); } catch (OutOfManaException ignored) { return; }
                SnREngineering.PASSIVE_SPELL_HANDLER.addTask(spell, castData, source);
            }
        }
    }
    public void midCast(Spell spell, SpellTarget source) {
        SpellArea area = spell.getArea();
        area.applyDirectionModifiers(source);

        Set<SpellTarget> usedTargets = new HashSet<>();
        for (int areaTick = 0; areaTick <= area.getDuration(); areaTick++) {
            addAppliedAreaToList(
                    new AppliedSpell(spell, source, area, usedTargets, areaTick),
                    areaTick + tick + spell.getTickDelay()
            );
        }
    }

    private void addAppliedAreaToList(AppliedSpell appliedSpell, int tick) {
        if (!processedSpells.containsKey(tick)) {
            List<AppliedSpell> list = new ArrayList<>();
            processedSpells.put(tick, list);
        }
        processedSpells.get(tick).add(appliedSpell);
    }


    private void midCastTick(AppliedSpell appliedSpell) {
        Spell spell = appliedSpell.spell;
        SpellArea area = appliedSpell.area;

        Set<SpellTarget> targets = new HashSet<>(area.getTargets(appliedSpell.source, appliedSpell.tick));

        targets.removeAll(appliedSpell.mutableUsedTargets);
        appliedSpell.mutableUsedTargets.addAll(targets);

        targets.forEach(t -> t.setDirection(area.getDirection()));

        List<AppliedAction> valid = new ArrayList<>();
        for (SpellAction action : spell.getActions()) {
            castData.incrementComponentUses(action.getClass());
            spell.spendMidCastMana(castData, targets, action);

            valid.add(new AppliedAction(action, action.getSuccessTargets(castData.getOwner(), targets)));
        }
        for (AppliedAction appliedAction : valid) {
            appliedAction.action.applyEffect(castData, spell.getElement(), area.getDirection(), appliedAction.targets);
            Spell sucessSpell = appliedAction.action.getSuccessSpell();
            if (sucessSpell != null) {
                preCast(sucessSpell, appliedAction.targets);
            }
        }
        for (Spell childSpell : spell.getChildSpells()) {
            preCast(childSpell, targets);
        }
    }

    private record AppliedSpell(Spell spell, SpellTarget source, SpellArea area, Set<SpellTarget> mutableUsedTargets, int tick) {}
    private record AppliedAction(SpellAction action, Set<SpellTarget> targets) {}
}
