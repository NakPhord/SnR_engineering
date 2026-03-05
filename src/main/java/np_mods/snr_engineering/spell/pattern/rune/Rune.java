package np_mods.snr_engineering.spell.pattern.rune;

import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.CompiledSpell;
import org.joml.Vector2i;

public abstract class Rune implements Cloneable{

    protected final static RuneRepresentable
            EMPTY_COMPONENT = new RuneRepresentable();

    protected RuneRepresentable component;

    protected Rune(RuneRepresentable component) {
        this.component = component;
    }
    public RuneRepresentable getComponent() {
        return component;
    }

    public abstract void proceedRune(SpellPattern pattern, CompiledSpell state, Vector2i currentCell, Vector2i direction);

    @Override
    public Rune clone() {
        try {
            Rune clone = (Rune) super.clone();
            clone.component = component.clone();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
