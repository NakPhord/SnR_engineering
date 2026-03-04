package np_mods.snr_engineering.util.rune;

import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.spell.pattern.rune.Rune;

public class RuneData implements Cloneable{

    private final Identifier identifier;
    private final Identifier tab;
    private Rune rune;
    private final Text name;
    private final int xImageOffset, yImageOffset;

    public RuneData (Identifier identifier, Identifier tab, Rune rune, Text name, int xImageOffset, int yImageOffset) {
        this.identifier = identifier;
        this.tab = tab;
        this.rune = rune;
        this.name = name;
        this.xImageOffset = xImageOffset;
        this.yImageOffset = yImageOffset;
    }

    public Identifier getIdentifier() {
        return identifier;
    }

    public Identifier getTab() {
        return tab;
    }

    public Rune getRune() {
        return rune;
    }

    public Text getName() {
        return name;
    }

    public int getXImageOffset() {
        return xImageOffset;
    }

    public int getYImageOffset() {
        return yImageOffset;
    }

    @Override
    public RuneData clone() {
        try {
            RuneData clone = (RuneData) super.clone();
            clone.rune = rune.clone();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
