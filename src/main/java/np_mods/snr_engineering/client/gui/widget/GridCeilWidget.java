package np_mods.snr_engineering.client.gui.widget;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.client.gui.GridScreen;
import np_mods.snr_engineering.server.SnREngineering;

public class GridCeilWidget extends ClickableWidget {

    private static final Identifier identifier = new Identifier(SnREngineering.MOD_ID, "textures/gui/runes.png");

    private GridScreen parentScreen;

    private int x, y, gridX, gridY;

    private float imageX, imageY;

    public GridCeilWidget(GridScreen screen, int x, int y, int width, int height, int gridX, int gridY) {
        super(x, y, width, height, Text.empty());
        parentScreen = screen;
        this.x = x;
        this.y = y;
        this.gridX = gridX;
        this.gridY = gridY;
        imageX = 0;
        imageY = 0;
    }

    @Override
    protected void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        context.drawTexture(identifier, x, y, imageX * width, imageY * height, width, height, width * GridScreen.RUNE_IMAGE_SIZE, height * GridScreen.RUNE_IMAGE_SIZE);
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        super.onClick(mouseX, mouseY);
        parentScreen.changeGridCeil(gridX, gridY);
    }

    public void changeIcon(float imageX, float imageY) {
        this.imageX = imageX;
        this.imageY = imageY;
    }
}
