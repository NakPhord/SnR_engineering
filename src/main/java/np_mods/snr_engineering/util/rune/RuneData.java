package np_mods.snr_engineering.util.rune;

import np_mods.snr_engineering.server.spell.grid.rune.Rune;

public class RuneData {

    private Rune rune;
    private int xImageOffset, yImageOffset;

    public RuneData (Rune rune, int xImageOffset, int yImageOffset) {
        this.rune = rune;
        this.xImageOffset = xImageOffset;
        this.yImageOffset = yImageOffset;
    }

    public Rune getRune() {
        return rune;
    }

    public int getxImageOffset() {
        return xImageOffset;
    }

    public int getyImageOffset() {
        return yImageOffset;
    }
}
