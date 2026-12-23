package np_mods.snr_engineering.client.gui.pattern_edit;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.client.gui.pattern_edit.widget.*;
import np_mods.snr_engineering.client.gui.pattern_edit.widget.grid.GridTileWidget;
import np_mods.snr_engineering.client.gui.pattern_edit.widget.grid.RuneGridWidget;
import np_mods.snr_engineering.client.gui.pattern_edit.widget.tab.TabListWidget;
import np_mods.snr_engineering.client.gui.pattern_edit.widget.tab.TabWidget;
import np_mods.snr_engineering.client.gui.rune_edit.RuneEditScreen;
import np_mods.snr_engineering.item.SpellCastable;
import np_mods.snr_engineering.network.C2SPackets;
import np_mods.snr_engineering.registry.CardinalComponents;
import np_mods.snr_engineering.spell.serializer.PatternSerializer;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.system.StartRune;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.registry.internal.RuneTypes;
import org.joml.Vector2i;

import java.util.HashSet;
import java.util.Set;

@Environment(EnvType.CLIENT)
public class PatternEditScreen extends Screen {
    private static final PatternSerializer patternSerializer = new PatternSerializer();

    private static final short ROW_SIZE = 9;
    private static final int
            WIDTH = 416, HEIGHT = 232,
            GRID_X = 4, GRID_Y = 23,
            RUNE_LIST_X = 197, RUNE_LIST_Y = 13,
            TAB_SECTION_X = 321;

    private final PatternEditScreenState state;

    protected final SpellPattern pattern;

    public PatternEditScreen(ClientPlayerEntity player, SpellPattern pattern) {
        super(Text.empty());
        state = new PatternEditScreenState(getAvailableRunes(player));

        this.pattern = pattern;
        pattern.resizeRuneGrid(ROW_SIZE, ROW_SIZE);
    }

    protected Set<Identifier> getAvailableRunes(ClientPlayerEntity player) {
        Set<Identifier> identifiers = CardinalComponents.OPENED_RUNES.get(player).getOpenedRunes();
        Set<Identifier> availableIdentifiers = new HashSet<>();
        identifiers.stream().filter(i -> RuneTypes.getRuneData(i) != RuneTypes.EXIT_DATA).forEach(availableIdentifiers::add);
        return availableIdentifiers;
    }

    public Vector2i getPatternStart() {
        return pattern.getStart();
    }

    @Override
    protected void init() {
        assert client != null;
        int screenWidth = client.getWindow().getWidth();
        int screenHeight = client.getWindow().getHeight();

        float scaleFactor = (float) (1 / client.getWindow().getScaleFactor());

        int pixelCoeff = (int) Math.floor(
                Math.min(Math.max(screenWidth / WIDTH, 1), Math.max(screenHeight / HEIGHT, 1)) *
                Math.min(client.getWindow().getScaleFactor() / client.getWindow().calculateScaleFactor(Integer.MAX_VALUE, false), 1)
        );

        int trueWidth = pixelCoeff * WIDTH;
        int trueHeight = pixelCoeff * HEIGHT;
        int trueXStart = (screenWidth - trueWidth) / 2;
        int trueYStart = (screenHeight - trueHeight) / 2;

        RuneGridWidget grid = new RuneGridWidget(
                this,
                state,
                trueXStart + pixelCoeff * GRID_X,
                trueYStart + pixelCoeff * GRID_Y,
                pixelCoeff,
                scaleFactor,
                ROW_SIZE
        );
        addDrawable(grid);
        for (int i = 0; i < ROW_SIZE; i++) {
            for (int j = 0; j < ROW_SIZE; j++) {
                GridTileWidget widget = grid.getGridButtons()[i][j];
                widget.setData(pattern.getRuneData(new Vector2i(i, j)));
                addDrawableChild(widget);
            }
        }

        RuneListWidget runeList = new RuneListWidget(
                this,
                state,
                trueXStart + pixelCoeff * RUNE_LIST_X,
                trueYStart + pixelCoeff * RUNE_LIST_Y,
                pixelCoeff,
                scaleFactor,
                textRenderer
        );
        addDrawableChild(runeList);

        TabListWidget tabList = new TabListWidget(
                state,
                trueXStart + pixelCoeff * TAB_SECTION_X,
                screenHeight,
                pixelCoeff,
                scaleFactor
        );
        addDrawable(tabList);
        for (TabWidget widget : tabList.getTabs())
            addDrawableChild(widget);
    }

    public RuneData changeGridTile(Vector2i coordinates, boolean clear) {
        RuneData data = RuneTypes.getRuneData(state.getSelectedRune()).clone();
        if (clear)
            data = RuneTypes.EMPTY_DATA.clone();

        if (data.getRune() instanceof StartRune) {
            pattern.setStart(coordinates);
            state.unselectRune();
            return pattern.getRuneData(coordinates);
        }

        pattern.setTile(coordinates, data);
        return data;
    }

    public void openEditScreen(RuneData editedRune) {
        if (editedRune.getRune().getComponent().getParameters().isEmpty())
            return;
        RuneEditScreen runeEditScreen = new RuneEditScreen(this, editedRune);
        assert client != null;
        client.setScreen(runeEditScreen);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        assert client != null;
        assert client.player != null;
        saveSpellPatternAsNBT(client.player.getMainHandStack(), pattern);
        client.setScreen(null);
    }

    private void saveSpellPatternAsNBT(ItemStack itemStack, SpellPattern pattern) {
        if (itemStack == null)
            return;
        if (!(itemStack.getItem() instanceof SpellCastable))
            return;

        NbtCompound nbt = new NbtCompound();
        if (itemStack.hasNbt())
            nbt = itemStack.getNbt();

        assert nbt != null;
        nbt.put("pattern", patternSerializer.makeCompound(pattern));
        itemStack.setNbt(nbt);

        C2SPackets.syncItem(itemStack);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
