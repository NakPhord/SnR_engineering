package np_mods.snr_engineering.client.gui.macro.widget;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.macro.MacroState;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class ImageCreationWidget extends ClickableWidget {

    private static final int IMAGE_SIZE = 16, GRID_SIZE = 8, OFFSET = (IMAGE_SIZE - GRID_SIZE) / 2;
    private static final int LOW_EDGE = OFFSET, HIGH_EDGE = IMAGE_SIZE - OFFSET;

    private final MacroState state;
    private final Identifier identifier;
    private final NativeImage image;
    private final int[][] grid = new int[GRID_SIZE][GRID_SIZE];

    public ImageCreationWidget(MacroState state, int x, int y, int size) {
        super(x, y, size, size, Text.empty());

        this.state = state;
        identifier = new Identifier(SnREngineering.MOD_ID, state.getId() + "/icon");

        try {
            if (state.isNew()) {
                image = new NativeImage(NativeImage.Format.RGBA, 16, 16, true);
                InputStream inputStream = getClass().getClassLoader().getResourceAsStream("assets/" + SnREngineering.MOD_ID + "/textures/gui/rune/macro/base.png");
                assert inputStream != null;

                BufferedImage bufferedImage = ImageIO.read(inputStream);
                if (bufferedImage.getWidth() != IMAGE_SIZE || bufferedImage.getHeight() != IMAGE_SIZE) {
                    throw new RuntimeException("Texture of Macro Rune is not valid");
                }

                for (int imageX = 0; imageX < IMAGE_SIZE; imageX++) {
                    for (int imageY = 0; imageY < IMAGE_SIZE; imageY++) {
                        int color = bufferedImage.getRGB(imageX, imageY);
                        image.setColor(imageX, imageY, ARGBtoABGR(color));
                    }
                }

                for (int gridX = 0; gridX < GRID_SIZE; gridX++) {
                    for (int gridY = 0; gridY < GRID_SIZE; gridY++) {
                        grid[gridX][gridY] = MacroState.Color.BACKGROUND.valueARGB;
                    }
                }

                NativeImageBackedTexture dynamicTexture = new NativeImageBackedTexture(image);
                MinecraftClient.getInstance().getTextureManager().registerTexture(identifier, dynamicTexture);
            } else {
                NativeImageBackedTexture texture = (NativeImageBackedTexture) MinecraftClient.getInstance().getTextureManager().getTexture(identifier);
                image = texture.getImage();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        state.setIcon(image);
    }

    private int ARGBtoABGR(int colorARGB) {
        return colorARGB & 0xFF000000 | (colorARGB & 0xFF0000) >> 16 | colorARGB & 0xFF00 | (colorARGB & 0xFF) << 16;
    }

    @Override
    protected void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        context.drawTexture(identifier, getX(), getY(), 0, 0, getHeight(), getWidth(), getHeight(), getWidth());

        double pixelSize = ((double) getHeight()) / IMAGE_SIZE;
        double pixelOffset = pixelSize * OFFSET;
        for (int x = 0; x < IMAGE_SIZE; x++) {
            for (int y = 0; y < IMAGE_SIZE; y++) {
                if (x >= LOW_EDGE && x < HIGH_EDGE && y >= LOW_EDGE && y < HIGH_EDGE) {
                    int rectX1 = (int) (getX() + (x - OFFSET) * pixelSize + pixelOffset);
                    int rectX2 = (int) (getX() + (x - OFFSET + 1) * pixelSize + pixelOffset);
                    int rectY1 = (int) (getY() + (y - OFFSET) * pixelSize + pixelOffset);
                    int rectY2 = (int) (getY() + (y - OFFSET + 1) * pixelSize + pixelOffset);
                    context.fill(rectX1, rectY1, rectX2, rectY2, grid[x - OFFSET][y - OFFSET]);
                }
            }
        }
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        check(mouseX, mouseY);
        super.onClick(mouseX, mouseY);
    }

    @Override
    protected void onDrag(double mouseX, double mouseY, double deltaX, double deltaY) {
        check(mouseX, mouseY);
        super.onDrag(mouseX, mouseY, deltaX, deltaY);
    }

    private void check(double mouseX, double mouseY) {
        int x = (int) ((mouseX - getX()) / getWidth() * IMAGE_SIZE);
        int y = (int) ((mouseY - getY()) / getHeight() * IMAGE_SIZE);
        if (x >= LOW_EDGE && x < HIGH_EDGE && y >= LOW_EDGE && y < HIGH_EDGE) {
            grid[x - OFFSET][y - OFFSET] = state.getSelectedColor().valueARGB;
            image.setColor(x, y, state.getSelectedColor().valueABGR);
        }
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {}
}
