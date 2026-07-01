package np_mods.snr_engineering.client.gui.pattern_edit;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.client.gui.pattern_edit.widget.*;
import np_mods.snr_engineering.client.gui.pattern_edit.widget.grid.GridTileWidget;
import np_mods.snr_engineering.client.gui.pattern_edit.widget.grid.RuneGridWidget;
import np_mods.snr_engineering.client.gui.pattern_edit.widget.tab.TabListWidget;
import np_mods.snr_engineering.client.gui.pattern_edit.widget.tab.TabWidget;
import np_mods.snr_engineering.client.gui.rune_edit.RuneEditScreen;
import np_mods.snr_engineering.registry.CardinalComponents;
import np_mods.snr_engineering.spell.pattern.PatternUtils;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.system.StartRune;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.spell.pattern.rune.Runes;
import org.joml.Vector2i;

import java.util.HashSet;
import java.util.Set;

@Environment(EnvType.CLIENT)
public class PatternEditScreen extends Screen {

    private static final short ROW_SIZE = 9;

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
        identifiers.stream().filter(i -> Runes.getRuneData(i) != Runes.EXIT_DATA).forEach(availableIdentifiers::add);
        return availableIdentifiers;
    }

    public Vector2i getPatternStart() {
        return pattern.getStart();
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
                GridTileWidget widget = grid.getGridButtons()[i][j];
                widget.setData(pattern.getRuneData(new Vector2i(i, j)));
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
                this,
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

    public RuneData changeGridTile(Vector2i coordinates, boolean clear) {
        RuneData data = Runes.getRuneData(state.getSelectedRune()).clone();
        if (clear)
            data = Runes.EMPTY_DATA.clone();

        if (data.getRune() instanceof StartRune) {
            pattern.setStart(coordinates);
            return pattern.getRuneData(coordinates);
        }

        pattern.setTile(coordinates, data);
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
            PatternUtils.saveSpellPatternAsNBT(client.player.getMainHandStack(), pattern);
            client.setScreen(null);
        }
    }
}
