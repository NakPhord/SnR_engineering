package np_mods.snr_engineering.server.spell.grid.rune;

import np_mods.snr_engineering.server.spell.area.SpellArea;

public class AreaRune implements Rune{

    private SpellArea area;

    public AreaRune (SpellArea area) {
        this.area = area;
    }

    public SpellArea getArea() {
        return area;
    }

    @Override
    public RuneType getType() {
        return RuneType.AREA;
    }

}
