package np_mods.snr_engineering.client.gui.macro;

import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.network.C2SPackets;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Runes;

import java.util.Random;

public class MacroState {

    private final static Random generator = new Random();
    private SpellPattern pattern;
    private Color selectedColor = Color.BACKGROUND;
    private NativeImage icon;
    private String name = "Name";
    private final long id;
    private final boolean isNew;

    public MacroState() {
        id = generator.nextLong();
        isNew = true;
    }
    public MacroState(long id) {
        this.id = id;
        isNew = false;
        name = Runes.getRuneData(new Identifier(SnREngineering.MOD_ID, String.valueOf(id))).getName().getString();
    }

    public Color getSelectedColor() {
        return selectedColor;
    }
    public void setSelectedColor(Color selectedColor) {
        this.selectedColor = selectedColor;
    }

    public void setIcon(NativeImage icon) {
        this.icon = icon;
    }

    public void setPattern(SpellPattern pattern) {
        this.pattern = pattern;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public boolean isNew() {
        return isNew;
    }

    public void saveMacroRune() {
        C2SPackets.saveMacroOnServer(id, name, pattern, icon);
        C2SPackets.registryMacro(id);
        C2SPackets.openMacro(id);
    }

    public enum Color {
        BACKGROUND(0xFFFFDCAC),
        ACTIVE_1(0xFF471400),
        ACTIVE_2(0xFFA66850);

        public final int valueARGB, valueABGR;

        Color(int codeARGB) {
            valueARGB = codeARGB;
            valueABGR = codeARGB & 0xFF000000 | (codeARGB & 0xFF0000) >> 16 | codeARGB & 0xFF00 | (codeARGB & 0xFF) << 16;
        }
    }
}
