package np_mods.snr_engineering.spell.pattern.rune.technical;

import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.element.Element;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Rune;
import org.joml.Vector2i;

public class ElementRune extends Rune<Element> {

    public ElementRune(Element element) {
        super(element.clone());
    }

    @Override
    public void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        state.setElement(component);
        pattern.proceedTile(state, currentCell, direction);
    }
}
