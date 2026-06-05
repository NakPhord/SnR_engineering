package np_mods.snr_engineering.client.gui.pattern_edit.widget.grid;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.Widget;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreen;
import org.joml.Vector2i;

import java.util.function.Consumer;

public class RuneGridWidget implements Widget, Drawable {

    private static final Identifier gridBackground = new Identifier(SnREngineering.MOD_ID, "textures/gui/grid_back.png");

    private final GridTileWidget[][] gridButtons;

    private final int x, y, size;

    public RuneGridWidget(PatternEditScreen screen, int x, int y, int size, int rowSize) {
        this.x = x;
        this.y = y;
        this.size = size;
        gridButtons = new GridTileWidget[rowSize][rowSize];

        double gridIconRadius = size * 8 / 10.0 / rowSize;
        double gridOffset = size / 10.0 / (rowSize - 1);
        double gridEdge = size / 10.0 / 2;

        for (int i = 0; i < rowSize; i++) {
            for (int j = 0; j < rowSize; j++) {
                gridButtons[i][j] = new GridTileWidget(
                        screen,
                        (int) Math.round(x + (gridIconRadius + gridOffset) * i + gridEdge),
                        (int) Math.round(y + (gridIconRadius + gridOffset) * j + gridEdge),
                        (int) Math.round(gridIconRadius),
                        (int) Math.round(gridIconRadius),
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
        context.drawTexture(gridBackground, x, y, 0, 0, size, size, size, size);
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
