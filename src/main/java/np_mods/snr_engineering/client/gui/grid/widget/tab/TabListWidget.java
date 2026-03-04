package np_mods.snr_engineering.client.gui.grid.widget.tab;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.Widget;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.grid.PatternEditScreenState;

import java.util.function.Consumer;

public class TabListWidget implements Drawable, Widget {

    private static final Identifier top = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/top.png");
    private static final Identifier bottom = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/bottom.png");
    private static final int WIDTH = 28, EDGE_HEIGHT = 3, TAB_HEIGHT = 22;

    private final int tabsAmount;
    private final TabWidget[] tabs;

    int x, y, trueWidth, trueAbsoluteHeight, trueEdgeHeight, trueTabHeight;

    public TabListWidget(PatternEditScreenState state, int x, int y, int width, int height) {
        tabsAmount = state.getTabsAmount();

        int absoluteHeight = 2 * EDGE_HEIGHT + tabsAmount * TAB_HEIGHT;

        double pixelCoeff = Math.min((double) width / WIDTH, (double) height / absoluteHeight);

        trueWidth = (int) Math.round(pixelCoeff * WIDTH);
        trueAbsoluteHeight = (int) Math.round(pixelCoeff * absoluteHeight);

        this.x = x + (width - trueWidth) / 2;
        this.y = y + (height - trueAbsoluteHeight) / 2;

        trueEdgeHeight = (int) Math.round(pixelCoeff * EDGE_HEIGHT);
        trueTabHeight = (int) Math.round(pixelCoeff * TAB_HEIGHT);

        tabs = new TabWidget[tabsAmount];
        for (int i = 0; i < tabsAmount; i++) {
            tabs[i] = new TabWidget(state, i, this.x, this.y + trueEdgeHeight + i * trueTabHeight, pixelCoeff);
        }
    }

    public TabWidget[] getTabs() {
        return tabs;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.drawTexture(top, x, y, 0, 0, trueWidth, trueEdgeHeight, trueWidth, trueEdgeHeight);
        int bottomY = y + trueEdgeHeight + tabsAmount * trueTabHeight;
        context.drawTexture(bottom, x, bottomY, 0, 0, trueWidth, trueEdgeHeight, trueWidth, trueEdgeHeight);
    }

    @Override
    public void setX(int x) {}

    @Override
    public void setY(int y) {}

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public int getWidth() {
        return trueWidth;
    }

    @Override
    public int getHeight() {
        return trueAbsoluteHeight;
    }

    @Override
    public void forEachChild(Consumer<ClickableWidget> consumer) {}
}
