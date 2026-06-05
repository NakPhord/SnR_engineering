package np_mods.snr_engineering.spell.pattern;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import np_mods.snr_engineering.item.SpellCastable;
import np_mods.snr_engineering.network.C2SPackets;
import np_mods.snr_engineering.spell.Spell;
import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.RuneRepresentable;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;
import np_mods.snr_engineering.spell.pattern.rune.*;
import np_mods.snr_engineering.spell.pattern.rune.misc.ActionRune;
import np_mods.snr_engineering.spell.pattern.rune.move.DefaultMoveRune;
import np_mods.snr_engineering.spell.pattern.rune.system.ExitRune;
import np_mods.snr_engineering.util.Utils;
import np_mods.snr_engineering.util.nbt.NbtHelper;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.spell.pattern.rune.Runes;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector2i;

public class SpellPattern extends RuneRepresentable implements Cloneable {
    private static final int MAX_BRANCH_DEPTH = 200;
    private int branch_depth = 0;
    private CallbackState callbackState = null;

    private RuneData[][] runeGrid;

    private short length, width;
    private Vector2i start;

    public SpellPattern(RuneData[][] runeGrid) {
        length = (short) runeGrid.length;
        width = (short) runeGrid[0].length;

        start = new Vector2i(0, 0);

        this.runeGrid = runeGrid;
    }
    public SpellPattern() {
        length = 1;
        width = 1;
        start = new Vector2i(0, 0);
        runeGrid = new RuneData[][] {{Runes.EMPTY_DATA}};
    }

    public void setCallbackState(CallbackState callbackState) {
        this.callbackState = callbackState;
    }

    public void resizeRuneGrid(short newLength, short newWidth) {
        RuneData[][] newGrid = new RuneData[newLength][newWidth];

        for (int i = 0; i < newLength; i++) {
            for (int j = 0; j < newWidth; j++) {
                if (i >= length || j >= width)
                    newGrid[i][j] = Runes.EMPTY_DATA;
                else
                    newGrid[i][j] = runeGrid[i][j];
            }
        }

        runeGrid = newGrid;
        length = newLength;
        width = newWidth;
    }
    public void setTile(Vector2i tile, RuneData newData) {
        runeGrid[tile.x][tile.y] = newData;
    }

    public void setStart(Vector2i start) {
        this.start = start;
    }

    public Spell spellDerivation() {
        CompiledSpell state = new CompiledSpell();
        if (getRune(start) instanceof DefaultMoveRune || getRune(start) instanceof ActionRune) {
            proceedStartTile(state);

            state.removeUnfinishedChildren();
        }
        return state.getSpell();
    }

    public void proceedStartTile(CompiledSpell state) {
        proceedTile(state, start, new Vector2i(0, 0));
    }
    public void proceedTile(CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        currentCell = new Vector2i(currentCell);
        currentCell.add(direction);
        Rune rune = getRune(currentCell);

        if (branch_depth >= MAX_BRANCH_DEPTH)
            return;
        branch_depth++;
        if (callbackState != null && rune instanceof ExitRune) {
            System.out.println("Jump to: " + callbackState.currentCell() + " " + callbackState.direction());
            callbackState.pattern.proceedTile(state, callbackState.currentCell, callbackState.direction);
        } else {
            rune.proceedRune(this, state, currentCell, direction);
        }
        branch_depth--;
    }

    public Rune getRune(@NotNull Vector2i tile) {
        return getRuneData(tile).getRune();
    }
    public RuneData getRuneData(@NotNull Vector2i tile) {
        int x = tile.x;
        int y = tile.y;

        if (!(isInRange(x, length) && isInRange(y, width)))
            return Runes.EXIT_DATA;

        return runeGrid[x][y];
    }

    private boolean isInRange(int coordinate, int size) {
        return coordinate >= 0 && coordinate < size;
    }

    public static void saveSpellPatternAsNBT(ItemStack itemStack, SpellPattern pattern) {
        if (itemStack == null)
            return;
        if (!(itemStack.getItem() instanceof SpellCastable))
            return;

        NbtCompound nbt = new NbtCompound();
        if (itemStack.hasNbt())
            nbt = itemStack.getNbt();

        addSpellPatternToNBT(nbt, pattern);
        itemStack.setNbt(nbt);

        C2SPackets.syncItem(itemStack);
    }
    public static void addSpellPatternToNBT(NbtCompound nbt, SpellPattern pattern) {
        NbtHelper helper = new NbtHelper(nbt, "spell", NbtHelper.Mode.WRITE);

        helper.writeShort(pattern.length);
        helper.writeShort(pattern.width);

        helper.writeShort((short) pattern.start.x);
        helper.writeShort((short) pattern.start.y);

        for (int i = 0; i < pattern.length; i++) {
            for (int j = 0; j < pattern.width; j++) {
                RuneData data = pattern.runeGrid[i][j];
                Rune rune = data.getRune();
                helper.writeLong(Utils.longFromIdentifier(data.getIdentifier()));

                if (rune.getComponent() == null)
                    continue;

                for (SpellParameter parameter : rune.getComponent().getParameters()) {
                    helper.writeByteArray(parameter.getByteArrayValue());
                }
            }
        }

        helper.save();
    }
    public static SpellPattern getSpellPatternFromNBT(ItemStack itemStack) {
        if (itemStack == null)
            return new SpellPattern();
        if (!(itemStack.getItem() instanceof SpellCastable))
            return new SpellPattern();
        if (!itemStack.hasNbt())
            return new SpellPattern();

        return getSpellPatternFromNBT(itemStack.getNbt());
    }
    public static SpellPattern getSpellPatternFromNBT(NbtCompound nbt) {

        NbtHelper helper = new NbtHelper(nbt, "spell", NbtHelper.Mode.READ);

        if (helper.hasntKey())
            return new SpellPattern();

        short length = helper.readShort();
        short width = helper.readShort();

        RuneData[][] runeGrid = new RuneData[length][width];

        short startX = helper.readShort();
        short startY = helper.readShort();

        for (int i = 0; i < length; i++) {
            for (int j = 0; j < width; j++) {
                RuneData data = Runes.getRuneData(helper.readLong()).clone();
                runeGrid[i][j] = data;
                Rune rune = data.getRune();

                if (rune.getComponent() == null)
                    continue;

                for (SpellParameter parameter : rune.getComponent().getParameters()) {
                    parameter.setByteArrayValue(helper.readByteArray());
                }
            }
        }

        SpellPattern pattern = new SpellPattern(runeGrid);
        pattern.setStart(new Vector2i(startX, startY));

        return pattern;
    }

    @Override
    public SpellPattern clone() {
        SpellPattern clone = (SpellPattern) super.clone();
        clone.branch_depth = 0;
        clone.callbackState = null;

        clone.runeGrid = new RuneData[length][width];
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < width; j++) {
                clone.runeGrid[i][j] = runeGrid[i][j].clone();
            }
        }
        clone.length = length;
        clone.width = width;
        clone.start = start;

        return clone;
    }

    public record CallbackState(SpellPattern pattern, Vector2i currentCell, Vector2i direction) {}
}
