package np_mods.snr_engineering.spell.pattern;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import np_mods.snr_engineering.item.SpellCastable;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.spell.Spell;
import np_mods.snr_engineering.spell.CompiledSpell;
import np_mods.snr_engineering.spell.component.parameter.SpellParameter;
import np_mods.snr_engineering.spell.pattern.rune.*;
import np_mods.snr_engineering.spell.pattern.rune.move.DefaultMoveRune;
import np_mods.snr_engineering.util.Utils;
import np_mods.snr_engineering.util.nbt.NbtHelper;
import np_mods.snr_engineering.util.rune.RuneData;
import np_mods.snr_engineering.util.rune.Runes;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector2i;

public class SpellPattern {
    private static final int MAX_BRANCH_DEPTH = 200;
    private int branch_depth = 0;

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
            proceedTile(state, start, new Vector2i(0, 0));

            state.removeUnfinishedChildren();
        }
        return state.getSpell();
    }

    public void proceedTile(CompiledSpell state, Vector2i currentCell, Vector2i direction) {
        currentCell = new Vector2i(currentCell);
        currentCell.add(direction);
        Rune rune = getRune(currentCell);

        if (branch_depth >= MAX_BRANCH_DEPTH)
            return;
        branch_depth++;
        rune.proceedRune(this, state, currentCell, direction);
        branch_depth--;
    }

    public Rune getRune(@NotNull Vector2i tile) {
        return getRuneData(tile).getRune();
    }
    public RuneData getRuneData(@NotNull Vector2i tile) {
        int x = tile.x;
        int y = tile.y;

        if (!(isInRange(x, length) && isInRange(y, width)))
            return Runes.BORDER_DATA;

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

        NbtHelper helper = new NbtHelper(nbt, "spell");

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

        helper.put();
        itemStack.setNbt(nbt);

        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeItemStack(itemStack);
        ClientPlayNetworking.send(ModPackets.ITEM_SYNC_ID, buf);
    }
    public static SpellPattern getSpellPatternFromNBT(ItemStack itemStack) {
        if (itemStack == null)
            return new SpellPattern();
        if (!(itemStack.getItem() instanceof SpellCastable))
            return new SpellPattern();
        if (!itemStack.hasNbt())
            return new SpellPattern();

        NbtHelper helper = new NbtHelper(itemStack.getNbt(), "spell");

        if (helper.hasntKey())
            return new SpellPattern();

        helper.get();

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
}
