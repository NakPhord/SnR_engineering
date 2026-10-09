package np_mods.snr_engineering.spell.pattern.rune.misc;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.area.SpellArea;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import org.joml.Vector2i;

import java.util.HashMap;

public class AreaRune extends Rune<SpellArea> implements Cloneable{

    private HashMap<Vector2i, CompiledSpell> savedStates = new HashMap<>();

    public AreaRune (SpellArea area) {
        super(area.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        state.setArea(component.clone());

        if (savedStates.containsKey(direction)) {
            if (!state.isStatic()) {
                state.addChildSpell(savedStates.get(direction).getSpell());
                //state.removeUnfinishedChildren();
            }
            return;
        }

        CompiledSpell savedState = new CompiledSpell();
        state.addChildSpell(savedState.getSpell());
        savedStates.put(direction, savedState);

        pattern.proceedTile(savedState, currentCell, direction);
        savedStates.remove(direction);

        state.removeUnfinishedChildren();
    }

    @Override
    public AreaRune clone() {
        AreaRune clone = (AreaRune) super.clone();
        clone.savedStates = new HashMap<>();
        return clone;
    }
}
