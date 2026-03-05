package np_mods.snr_engineering.spell.pattern.rune;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import org.joml.Vector2i;

import java.util.HashMap;

public class AreaRune extends Rune implements Cloneable{

    private final HashMap<Vector2i, CompiledSpell> savedStates = new HashMap<>();

    public AreaRune (SpellArea area) {
        super(area.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        SpellArea area = ((SpellArea) component).clone();
        area.setTargetType(state.targetType);
        area.setDirectionModifiers(state.directionModifiers);
        area.setPriorities(state.targetPriorities);
        area.setMaxTargets(state.maxTargets, state.maxTargetsPerTick);
        state.setArea(area);

        if (savedStates.containsKey(direction)) {
            if (!state.isStatic()) {
                state.addChildSpell(savedStates.get(direction).spell);
                state.removeUnfinishedChildren();
            }
            return;
        }

        CompiledSpell savedState = new CompiledSpell();
        state.addChildSpell(savedState.spell);
        savedStates.put(direction, savedState);

        pattern.proceedTile(savedState, currentCell, direction);
        savedStates.remove(direction);

       state.removeUnfinishedChildren();
    }


    @Override
    public AreaRune clone() {
        return (AreaRune) super.clone();
    }
}
