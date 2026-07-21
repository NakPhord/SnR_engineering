package np_mods.snr_engineering.client.gui.pattern_edit.widget.tab;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.Widget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreenState;
import org.joml.Matrix4f;
import org.joml.Vector4f;

import java.util.function.Consumer;

public class TabListWidget implements Drawable, Widget {

    private static final Identifier top = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/top.png");
    private static final Identifier bottom = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/bottom.png");
    private static final int WIDTH = 38, EDGE_HEIGHT = 15, TAB_HEIGHT = 18, OVERLAP = 2;

    private final TabWidget[] tabs;

    private final float scaleFactor;
    private final int x, y, width, height, edgeHeight, bottomY;

    public TabListWidget(PatternEditScreenState state, int x, int screenHeight, int pixelCoeff, float scaleFactor) {
        this.scaleFactor = scaleFactor;
        int tabsAmount = state.getTabsAmount();
        this.width = WIDTH * pixelCoeff;
        this.height = (tabsAmount * TAB_HEIGHT + 2 * (EDGE_HEIGHT - OVERLAP)) * pixelCoeff;
        this.x = x;
        this.y = (screenHeight - height) / 2;

        edgeHeight = EDGE_HEIGHT * pixelCoeff;
        int edgeHeightWithoutOverlap = (EDGE_HEIGHT - OVERLAP) * pixelCoeff;
        int tabHeight = TAB_HEIGHT * pixelCoeff;

        bottomY = y + height - edgeHeight;

        tabs = new TabWidget[tabsAmount];
        for (int i = 0; i < tabsAmount; i++) {
            tabs[i] = new TabWidget(state, i, this.x, this.y + edgeHeightWithoutOverlap + i * tabHeight, pixelCoeff, scaleFactor);
        }
    }

    public TabWidget[] getTabs() {
        return tabs;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        Matrix4f mul_matrix = new Matrix4f(
                new Vector4f(scaleFactor, 0, 0, 0),
                new Vector4f(0, scaleFactor, 0, 0),
                new Vector4f(0, 0, 1F, 0),
                new Vector4f(0, 0, 0, 1F)
        );
        MatrixStack stack = context.getMatrices();
        stack.push();
        stack.peek().getPositionMatrix().mul(mul_matrix);

        context.drawTexture(top, x, y, 0, 0, width, edgeHeight, width, edgeHeight);
        context.drawTexture(bottom, x, bottomY, 0, 0, width, edgeHeight, width, edgeHeight);

        stack.pop();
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
        return width;
    }
    @Override
    public int getHeight() {
        return height;
    }
    @Override
    public void forEachChild(Consumer<ClickableWidget> consumer) {}
}
