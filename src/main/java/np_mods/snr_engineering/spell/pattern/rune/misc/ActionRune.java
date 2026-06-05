package np_mods.snr_engineering.spell.pattern.rune.misc;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.action.SpellAction;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import org.joml.Vector2i;

public class ActionRune extends Rune<SpellAction> {

    public ActionRune(SpellAction action) {
        super(action.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        CompiledSpell newState = new CompiledSpell();
        state.addAction(component.clone(), newState);

        pattern.proceedTile(newState, currentCell, direction);

        state.removeUnfinishedChildren();
    }

}
