package np_mods.snr_engineering.spell.pattern.rune;

import np_mods.snr_engineering.spell.SpellState;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import org.joml.Vector2i;

public class AreaRune extends Rune implements Cloneable{

    private SpellState savedState;

    public AreaRune (SpellArea area) {
        super(area.clone());
        savedState = null;
    }

    @Override
    public void proceedRune(SpellPattern pattern, SpellState state, Vector2i currentCell, Vector2i direction) {
        SpellArea area = ((SpellArea) component).clone();
        area.setTargetType(state.targetType);
        area.setDirectionModifiers(state.directionModifiers);
        area.setPriorities(state.targetPriorities);
        area.setMaxTargets(state.maxTargets, state.maxTargetsPerTick);
        state.setArea(area);

        if (savedState != null) {
            if (!state.isStatic())
                state.addChildSpell(savedState.spell);
            return;
        }

        savedState = new SpellState();
        state.addChildSpell(savedState.spell);

        pattern.proceedTile(savedState, currentCell, direction);
        savedState = null;

       state.removeUnfinishedChildren();
    }


    @Override
    public AreaRune clone() {
        AreaRune clone = (AreaRune) super.clone();
        clone.savedState = null;
        return clone;
    }
}
