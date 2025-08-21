package np_mods.snr_engineering.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import np_mods.snr_engineering.client.gui.widget.GridCeilWidget;
import np_mods.snr_engineering.client.gui.widget.RuneListElementWidget;
import np_mods.snr_engineering.client.gui.widget.RuneListWidget;
import np_mods.snr_engineering.client.gui.widget.TabSectionWidget;
import np_mods.snr_engineering.server.item.VenusDenua;
import np_mods.snr_engineering.server.spell.grid.rune.DirectionRune;
import np_mods.snr_engineering.server.spell.grid.rune.EmptyRune;
import np_mods.snr_engineering.server.spell.grid.rune.Rune;
import np_mods.snr_engineering.server.spell.grid.rune.StartRune;
import np_mods.snr_engineering.util.rune.RuneData;
import np_mods.snr_engineering.util.rune.RuneTable;
import org.joml.Vector2i;

@Environment(EnvType.CLIENT)
public class GridScreen extends Screen {

    private static final int GRID_SIZE = 9;
    private static final int TABS_AMOUNT = 4;
    public static final int RUNE_IMAGE_SIZE = 32;

    private Rune grid[][] = new Rune[GRID_SIZE][GRID_SIZE];

    private GridCeilWidget grid_buttons[][] = new GridCeilWidget[GRID_SIZE][GRID_SIZE];
    private TabSectionWidget tab_buttons[] = new TabSectionWidget[TABS_AMOUNT];
    private RuneListWidget runeList;

    public GridScreen() {
        super(Text.empty());
    }

    @Override
    protected void init() {
        int gridIconRadius = height / 3 / GRID_SIZE;
        int gridOffsetCoeff = height * 4 / 5 / GRID_SIZE;

        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                grid_buttons[i][j] = new GridCeilWidget(
                        this,
                        height / 2 + (i - (GRID_SIZE / 2)) * gridOffsetCoeff - gridIconRadius,
                        height / 2 + (j - (GRID_SIZE / 2)) * gridOffsetCoeff - gridIconRadius,
                        2 * gridIconRadius,
                        2 * gridIconRadius,
                        i, j
                );
                addDrawableChild(grid_buttons[i][j]);

                grid[i][j] = new EmptyRune();
            }
        }

        int tabIconSize = height / 12;
        int tabOffsetCoeff = 10;
        for (int i = 0; i < TABS_AMOUNT; i++) {
            tab_buttons[i] = new TabSectionWidget(
                    this,
                    i,
                    width - tabOffsetCoeff - tabIconSize,
                    tabOffsetCoeff + i * (tabOffsetCoeff + tabIconSize),
                    tabIconSize,
                    tabIconSize,
                    0,
                    i * tabIconSize
            );
            addDrawableChild(tab_buttons[i]);
        }

        int runeListHeight = height - 20;
        int runeListElementHeight = width / 18;
        int runeListLeft = width - 2 * tabOffsetCoeff - tabIconSize - runeListElementHeight * 6;
        int runeListWidth = ((runeListLeft - 10) - 124) * 2;

        runeList = new RuneListWidget(runeListWidth, runeListHeight, 10, height - 10, runeListElementHeight);
        runeList.setLeftPos(runeListLeft);
        runeList.setRenderBackground(false);
        runeList.setRenderHorizontalShadows(false);
        runeList.setRenderSelection(false);

        addDrawableChild(runeList);
    }

    public void changeTab(int tab) {
        runeList.clearRunes();
        runeList.setScrollAmount(0);
        for (String id : RuneTable.getTabIds(tab))
            runeList.addRune(id);
        runeList.setSelected(runeList.getFirst());
    }

    public void changeGridCeil (int gridX, int gridY) {
        if (runeList.getSelectedOrNull() == null || !(runeList.getSelectedOrNull() instanceof RuneListElementWidget))
            return;
        RuneData data = ((RuneListElementWidget) runeList.getSelectedOrNull()).getData();

        if (data.getRune() instanceof StartRune) {
            VenusDenua.createSpell(grid, new Vector2i(gridX, gridY));
            client.setScreen(null);
            return;
        }

        grid_buttons[gridX][gridY].changeIcon(data.getxImageOffset(), data.getyImageOffset());
        Rune rune = data.getRune();
        if (rune instanceof DirectionRune)
            grid[gridX][gridY] = ((DirectionRune) rune).clone((DirectionRune) rune);
        else
            grid[gridX][gridY] = data.getRune();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
    }

    public static int getTabsAmount() {
        return TABS_AMOUNT;
    }
}
