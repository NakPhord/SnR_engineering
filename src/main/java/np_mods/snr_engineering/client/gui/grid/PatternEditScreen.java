package np_mods.snr_engineering.client.gui.grid;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;
import np_mods.snr_engineering.client.gui.grid.widget.*;
import np_mods.snr_engineering.client.gui.grid.widget.grid.GridCeilWidget;
import np_mods.snr_engineering.client.gui.grid.widget.grid.RuneGridWidget;
import np_mods.snr_engineering.client.gui.grid.widget.tab.TabListWidget;
import np_mods.snr_engineering.client.gui.grid.widget.tab.TabWidget;
import np_mods.snr_engineering.client.gui.rune_edit.RuneEditScreen;
import np_mods.snr_engineering.data.EntityDataSaver;
import np_mods.snr_engineering.data.OpenedRunesData;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.system.StartRune;
import np_mods.snr_engineering.util.rune.RuneData;
import np_mods.snr_engineering.util.rune.Runes;
import org.joml.Vector2i;

@Environment(EnvType.CLIENT)
public class PatternEditScreen extends Screen {

    private static final short ROW_SIZE = 9;

    private final PatternEditScreenState state;

    private final SpellPattern pattern;

    public PatternEditScreen(ClientPlayerEntity player, SpellPattern pattern) {
        super(Text.empty());
        state = new PatternEditScreenState(OpenedRunesData.getOpenedRunes((EntityDataSaver) player));

        this.pattern = pattern;
        pattern.resizeRuneGrid(ROW_SIZE, ROW_SIZE);
    }

    @Override
    protected void init() {
        int trueWidth = Math.min(width, height * 18 / 9);
        int trueHeight = Math.min(height, width * 9 / 14);
        double trueXStart = (width - trueWidth) / 2.0;
        double trueYStart = (height - trueHeight) / 2.0;
        int trueXEnd = (width + trueWidth) / 2;
        int trueYEnd = (height + trueHeight) / 2;

        double offset = (double) trueHeight / 24;
        double mainHeight = trueHeight - 2 * offset;

        double gridSize = Math.min(mainHeight, (double) (trueWidth * 4) / 7);
        double gridY = offset + ((mainHeight - gridSize) / 2);

        RuneGridWidget grid = new RuneGridWidget(
                this,
                (int) Math.round(trueXStart + offset),
                (int) Math.round(trueYStart + gridY),
                (int) Math.round(gridSize),
                ROW_SIZE
        );
        addDrawable(grid);
        for (int i = 0; i < ROW_SIZE; i++) {
            for (int j = 0; j < ROW_SIZE; j++) {
                GridCeilWidget widget = grid.getGridButtons()[i][j];
                widget.changeData(pattern.getRuneData(new Vector2i(i, j)));
                addDrawableChild(widget);
            }
        }

        double tabSectionsX = trueXEnd - offset - (mainHeight / 160 * 28);
        TabListWidget tabList = new TabListWidget(
                state,
                (int) Math.round(tabSectionsX),
                (int) Math.round(trueYStart + offset),
                (int) Math.round(mainHeight / 160 * 28),
                (int) Math.round(mainHeight));
        addDrawable(tabList);
        for (TabWidget widget : tabList.getTabs())
            addDrawableChild(widget);

        double runeListWidth = tabSectionsX - gridSize - 3 * offset - trueXStart;
        double runeListX = tabSectionsX - offset - runeListWidth;

        RuneListWidget runeList = new RuneListWidget(
                state,
                (int) Math.round(runeListX),
                (int) Math.round(trueYStart + offset),
                (int) Math.round(runeListWidth),
                (int) Math.round(mainHeight),
                textRenderer
        );

        addDrawableChild(runeList);

        double gridIconRadius = gridSize * 8 / 10.0 / ROW_SIZE;
        SelectedRuneWidget selectedRuneImage = new SelectedRuneWidget(
                state,
                (int) Math.round(gridIconRadius),
                (int) Math.round(runeListX - gridIconRadius)
        );
        addDrawableChild(selectedRuneImage);
    }

    public RuneData changeGridCeil (int gridX, int gridY, boolean clear) {
        RuneData data = Runes.getRuneData(state.getSelectedRune());
        if (data == null || clear)
            data = Runes.EMPTY_DATA;

        if (data.getRune() instanceof StartRune) {
            pattern.setStart(new Vector2i(gridX, gridY));
            close();
            return Runes.EMPTY_DATA;
        }
        data = data.clone();

        pattern.getRuneGrid()[gridX][gridY] = data;
        return data;
    }

    public void openEditScreen (RuneData editedRune) {
        RuneEditScreen runeEditScreen = new RuneEditScreen(this, editedRune);
        if (client != null) {
            client.setScreen(runeEditScreen);
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        if (client != null) {
            assert client.player != null;
            SpellPattern.saveSpellPatternAsNBT(client.player.getMainHandStack(), pattern);
            client.setScreen(null);
        }
    }
}
