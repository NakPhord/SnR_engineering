package np_mods.snr_engineering.spell.pattern.rune;

import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class RuneData implements Cloneable{

    private final Identifier identifier, image;
    private final Identifier tab;
    private Rune rune;
    private final Text name;

    public RuneData (Identifier identifier, Identifier tab, Rune rune, Text name, Identifier image) {
        this.identifier = identifier;
        this.tab = tab;
        this.rune = rune;
        this.name = name;
        this.image = image;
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

    public Identifier getImage() {
        return image;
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
