package np_mods.snr_engineering.spell.processing;

import np_mods.snr_engineering.data.persistent_state.PassiveSpellsProcessorPersistentState;
import np_mods.snr_engineering.exception.OutOfManaException;
import np_mods.snr_engineering.handler.TickingTask;
import np_mods.snr_engineering.spell.Spell;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.component.area.AreaContext;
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
    }
    SpellProcessor(Map<Integer, List<AppliedSpell>> processedSpells, CastData castData, int tick, int castCount) {
        this.processedSpells.putAll(processedSpells);
        this.castData = castData;
        this.tick = tick;
        this.castCount = castCount;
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
            if (source.notExist()) continue;

            if (spell.isConditionsMet(castData, source)) {
                try { spell.spendPreCastMana(castData); } catch (OutOfManaException ignored) { return; }
                midCast(spell, source);
            } else if (spell.isPassive()) {
                try { spell.spendPreCastMana(castData); } catch (OutOfManaException ignored) { return; }
                PassiveSpellsProcessorPersistentState.getProcessor().addTask(spell, castData, source);
            }
        }
    }

    private void midCast(Spell spell, SpellTarget source) {
        SpellArea area = spell.getArea();
        AreaContext areaContext = new AreaContext(area, source);

        Set<SpellTarget> usedTargets = new HashSet<>();
        for (int areaTick = 0; areaTick <= area.getDuration(); areaTick++) {
            addAppliedSpellToList(
                    new AppliedSpell(spell, source, areaContext, usedTargets, areaTick),
                    areaTick + tick + spell.getTickDelay()
            );
        }
    }

    private void addAppliedSpellToList(AppliedSpell appliedSpell, int tick) {
        if (!processedSpells.containsKey(tick)) {
            List<AppliedSpell> list = new ArrayList<>();
            processedSpells.put(tick, list);
        }
        processedSpells.get(tick).add(appliedSpell);
    }

    private void midCastTick(AppliedSpell appliedSpell) {
        if (appliedSpell.source.notExist()) {
            return;
        }

        Spell spell = appliedSpell.spell;
        AreaContext areaContext = appliedSpell.areaContext;
        Set<SpellTarget> targets = appliedSpell.getNewTargets();

        targets.forEach(t -> t.setDirection(areaContext.getDirection()));

        List<AppliedAction> valid = new ArrayList<>();
        for (SpellAction action : spell.getActions()) {
            castData.incrementComponentUses(action.getIdentifier());
            spell.spendMidCastMana(castData, targets, action);

            valid.add(new AppliedAction(action, action.getSuccessTargets(castData.getOwner(), targets)));
        }
        for (AppliedAction appliedAction : valid) {
            appliedAction.action.applyEffect(castData, spell.getElement(), areaContext.getDirection(), appliedAction.targets);
            Spell sucessSpell = appliedAction.action.getSuccessSpell();
            if (sucessSpell != null) {
                preCast(sucessSpell, appliedAction.targets);
            }
        }
        for (Spell childSpell : spell.getChildSpells()) {
            preCast(childSpell, targets);
        }
    }

    int getCastCount() {
        return castCount;
    }
    CastData getCastData() {
        return castData;
    }
    Map<Integer, List<AppliedSpell>> getProcessedSpells() {
        return processedSpells;
    }
    int getTick() {
        return tick;
    }

    public record AppliedSpell(Spell spell, SpellTarget source, AreaContext areaContext, Set<SpellTarget> mutableUsedTargets, int tick) {
        private Set<SpellTarget> getNewTargets() {
            Set<SpellTarget> targets = new HashSet<>(spell.getArea().getTargets(source, tick, areaContext));

            targets.removeAll(mutableUsedTargets);
            mutableUsedTargets.addAll(targets);

            return targets;
        }
    }
    private record AppliedAction(SpellAction action, Set<SpellTarget> targets) {}
}
