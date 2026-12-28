package np_mods.snr_engineering.spell.pattern;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.spell.pattern.rune.RuneDataSerializer;
import np_mods.snr_engineering.util.NbtSerializer;
import org.joml.Vector2i;

public class PatternSerializer implements NbtSerializer<SpellPattern> {
    private static final RuneDataSerializer runeDataSerializer = new RuneDataSerializer();

    @Override
    public NbtCompound makeCompound(SpellPattern pattern) {
        NbtCompound patternStruct = new NbtCompound();
        patternStruct.putInt("length", pattern.getLength());
        patternStruct.putInt("width", pattern.getWidth());

        patternStruct.putInt("start_x", pattern.getStart().x);
        patternStruct.putInt("start_y", pattern.getStart().y);

        NbtList grid = new NbtList();
        for (int i = 0; i < pattern.getLength(); i++) {
            for (int j = 0; j < pattern.getWidth(); j++) {
                RuneData data = pattern.getRuneGrid()[i][j];
                grid.add(runeDataSerializer.makeCompound(data));
            }
        }
        patternStruct.put("grid", grid);
        return patternStruct;
    }

    @Override
    public SpellPattern makeObject(NbtCompound compound) {
        short length = compound.getShort("length");
        short width = compound.getShort("width");

        RuneData[][] runeGrid = new RuneData[length][width];

        int startX = compound.getInt("start_x");
        int startY = compound.getInt("start_y");

        NbtList grid = compound.getList("grid", NbtElement.COMPOUND_TYPE);
        int index = 0;
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < width; j++) {
                runeGrid[i][j] = runeDataSerializer.makeObject((NbtCompound) grid.get(index++));
            }
        }

        SpellPattern pattern = new SpellPattern(runeGrid);
        pattern.setStart(new Vector2i(startX, startY));

        return pattern;
    }
}
