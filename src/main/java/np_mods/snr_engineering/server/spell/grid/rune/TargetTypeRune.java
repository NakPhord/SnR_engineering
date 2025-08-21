package np_mods.snr_engineering.server.spell.grid.rune;

import np_mods.snr_engineering.server.spell.target.SpellTargetType;

public class TargetTypeRune implements Rune{
    private SpellTargetType targetType;

    public TargetTypeRune (SpellTargetType targetType) {
        this.targetType = targetType;
    }

    public SpellTargetType getTargetType() {
        return targetType;
    }

    @Override
    public RuneType getType() {
        return RuneType.TARGET_TYPE;
    }
}
