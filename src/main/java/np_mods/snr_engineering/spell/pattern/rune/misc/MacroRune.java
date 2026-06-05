package np_mods.snr_engineering.spell.pattern.rune.misc;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import org.joml.Vector2i;

public class MacroRune extends Rune<SpellPattern> {

    public MacroRune(SpellPattern pattern) {
        super(pattern.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        SpellPattern.CallbackState callbackState = new SpellPattern.CallbackState(pattern, currentCell, direction);
        System.out.println("Set callback to: " + callbackState.currentCell() + " " + callbackState.direction());
        component.setCallbackState(callbackState);
        component.proceedStartTile(state);
    }
}
