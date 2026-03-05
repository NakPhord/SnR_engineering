package np_mods.snr_engineering.spell.pattern.rune;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.direction.DirectionModifier;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import org.joml.Vector2i;

public class DirectionModifierRune extends Rune {

    public DirectionModifierRune(DirectionModifier modifier) {
        super(modifier.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        DirectionModifier modifierCopy = ((DirectionModifier) component).clone();
        modifierCopy.setType(state.targetType.clone());
        state.directionModifiers.add(modifierCopy);
        state.resetTargetType();
        pattern.proceedTile(state, currentCell, direction);
    }
}
