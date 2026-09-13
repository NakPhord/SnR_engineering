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

    private static final Identifier
            EDGE_BOTTOM_DOUBLE_BIG = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/edge_bottom_double_big.png"),
            EDGE_BOTTOM_DOUBLE_SMALL = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/edge_bottom_double_small.png"),
            EDGE_BOTTOM_SOLO_BIG = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/edge_bottom_solo_big.png"),
            EDGE_BOTTOM_SOLO_SMALL = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/edge_bottom_solo_small.png"),
            EDGE_TOP_DOUBLE_BIG = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/edge_top_double_big.png"),
            EDGE_TOP_DOUBLE_SMALL = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/edge_top_double_small.png"),
            EDGE_TOP_SOLO_BIG = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/edge_top_solo_big.png"),
            EDGE_TOP_SOLO_SMALL = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/edge_top_solo_small.png"),
            OUTLINE = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/outline_left.png"),
            OUTLINE_REVERSE = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/outline_right.png");

    private static final int
            EDGE_WIDTH = 90, EDGE_HEIGHT = 33,
            OUTLINE_LEFT_X = 7, OUTLINE_RIGHT_X = 63, OUTLINE_Y_OFFSET = 28, OUTLINE_WIDTH = 20, OUTLINE_HEIGHT = 18,
            TAB_SOLO_X = 27, TAB_DOUBLE_X1 = 10, TAB_DOUBLE_X2 = 44, TAB_SIZE = 36,
            TAB_OVERLAP = 18, EDGE_OVERLAP = 23;

    private final TabWidget[] tabs;
    private final Identifier topEdge, bottomEdge;

    private final float scaleFactor;
    private final int
            x, y, width, height,
            edgeHeight, bottomEdgeY,
            outlineLeftX, outlineRightX, outlineYOffset, outlineWidth, outlineHeight, outlineAmount;
    private final Row firstRow;

    public TabListWidget(PatternEditScreenState state, int x, int screenHeight, int pixelCoeff, float scaleFactor) {
        this.scaleFactor = scaleFactor;
        int tabsAmount = state.getTabsAmount();

        switch (tabsAmount) {
            case 1:
                topEdge = EDGE_TOP_SOLO_SMALL;
                firstRow = Row.SOLO;
                bottomEdge = EDGE_BOTTOM_SOLO_SMALL;
                break;
            case 2:
                topEdge = EDGE_TOP_DOUBLE_SMALL;
                firstRow = Row.DOUBLE;
                bottomEdge = EDGE_BOTTOM_DOUBLE_SMALL;
                break;
            default:
                topEdge = (tabsAmount % 3 == 1) ? EDGE_TOP_SOLO_BIG : EDGE_TOP_DOUBLE_BIG;
                firstRow = (tabsAmount % 3 == 1) ? Row.SOLO : Row.DOUBLE;
                bottomEdge = (tabsAmount % 3 == 2) ? EDGE_BOTTOM_DOUBLE_BIG : EDGE_BOTTOM_SOLO_BIG;
        }

        int rowsAmount = tabsAmount / 3 * 2 + ((tabsAmount % 3 > 0) ? 1 : 0);

        this.width = EDGE_WIDTH * pixelCoeff;
        this.height = ((EDGE_HEIGHT - EDGE_OVERLAP) * 2 + rowsAmount * TAB_SIZE - (rowsAmount - 1) * TAB_OVERLAP) * pixelCoeff;
        this.x = x;
        this.y = (screenHeight - height) / 2;

        edgeHeight = EDGE_HEIGHT * pixelCoeff;
        bottomEdgeY = y + height - edgeHeight;
        outlineLeftX = OUTLINE_LEFT_X * pixelCoeff;
        outlineRightX = OUTLINE_RIGHT_X * pixelCoeff;
        outlineYOffset = OUTLINE_Y_OFFSET * pixelCoeff;
        outlineWidth = OUTLINE_WIDTH * pixelCoeff;
        outlineHeight = OUTLINE_HEIGHT * pixelCoeff;
        outlineAmount = rowsAmount - 1;

        int edgeHeightWithoutOverlap = (EDGE_HEIGHT - EDGE_OVERLAP) * pixelCoeff;
        int tabSize = TAB_SIZE * pixelCoeff;
        int tabHeightWithoutOverlap = (TAB_SIZE - TAB_OVERLAP) * pixelCoeff;

        tabs = new TabWidget[tabsAmount];
        int tabIndex = 0;
        Row curRow = firstRow;
        for (int row = 0; row < rowsAmount; row++) {
            int y = this.y + edgeHeightWithoutOverlap + row * tabHeightWithoutOverlap;
            if (curRow == Row.SOLO) {
                tabs[tabIndex] = new TabWidget(state, tabIndex, this.x + TAB_SOLO_X * pixelCoeff, y, pixelCoeff, scaleFactor);
                tabIndex++;
                curRow = Row.DOUBLE;
            } else {
                tabs[tabIndex] = new TabWidget(state, tabIndex, this.x + TAB_DOUBLE_X1 * pixelCoeff, y, pixelCoeff, scaleFactor);
                tabs[tabIndex + 1] = new TabWidget(state, tabIndex + 1, this.x + TAB_DOUBLE_X2 * pixelCoeff, y, pixelCoeff, scaleFactor);
                tabIndex += 2;
                curRow = Row.SOLO;
            }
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

        Row curRow = firstRow;
        for (int row = 0; row < outlineAmount; row++) {
            Identifier left, right;
            if (curRow == Row.SOLO) {
                left = OUTLINE_REVERSE;
                right = OUTLINE;
                curRow = Row.DOUBLE;
            } else {
                left = OUTLINE;
                right = OUTLINE_REVERSE;
                curRow = Row.SOLO;
            }
            context.drawTexture(left, x + outlineLeftX, y + outlineYOffset + row * outlineHeight, 0, 0, outlineWidth, outlineHeight, outlineWidth, outlineHeight);
            context.drawTexture(right, x + outlineRightX, y + outlineYOffset + row * outlineHeight, 0, 0, outlineWidth, outlineHeight, outlineWidth, outlineHeight);
        }
        context.drawTexture(topEdge, x, y, 0, 0, width, edgeHeight, width, edgeHeight);
        context.drawTexture(bottomEdge, x, bottomEdgeY, 0, 0, width, edgeHeight, width, edgeHeight);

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

    private enum Row {
        SOLO, DOUBLE
    }
}
