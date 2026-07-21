package np_mods.snr_engineering.client.gui.pattern_edit.widget.grid;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.Widget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreen;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreenState;
import org.joml.Matrix4f;
import org.joml.Vector2i;
import org.joml.Vector4f;

import java.util.function.Consumer;

public class RuneGridWidget implements Widget, Drawable {

    private static final Identifier gridBackground = new Identifier(SnREngineering.MOD_ID, "textures/gui/grid_back.png");
    private static final int GRID_SIZE = 188, RUNE_OFFSET = 14, RUNE_SIZE = 16, RUNE_GAP = 2;

    private final GridTileWidget[][] gridButtons;

    private final int x, y, size;
    private final float scaleFactor;

    public RuneGridWidget(PatternEditScreen screen, PatternEditScreenState state, int x, int y, int pixelCoeff, float scaleFactor, int rowSize) {
        this.x = x;
        this.y = y;
        size = GRID_SIZE * pixelCoeff;
        gridButtons = new GridTileWidget[rowSize][rowSize];

        this.scaleFactor = scaleFactor;

        for (int i = 0; i < rowSize; i++) {
            for (int j = 0; j < rowSize; j++) {
                gridButtons[i][j] = new GridTileWidget(
                        screen,
                        state,
                        x + ((RUNE_SIZE + RUNE_GAP) * i + RUNE_OFFSET) * pixelCoeff,
                        y + ((RUNE_SIZE + RUNE_GAP) * j + RUNE_OFFSET) * pixelCoeff,
                        RUNE_SIZE * pixelCoeff,
                        scaleFactor,
                        new Vector2i(i, j)
                );
            }
        }
    }

    public GridTileWidget[][] getGridButtons() {
        return gridButtons;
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
        context.drawTexture(gridBackground, x, y, 0, 0, size, size, size, size);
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
        return size;
    }
    @Override
    public int getHeight() {
        return size;
    }
    @Override
    public void forEachChild(Consumer<ClickableWidget> consumer) {}
}
