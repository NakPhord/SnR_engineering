package np_mods.snr_engineering.client.gui.macro.widget;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.macro.MacroState;
import org.joml.Matrix4f;
import org.joml.Vector4f;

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

    private final float scaleFactor;
    private final int x, y, size;

    public ImageCreationWidget(MacroState state, int x, int y, int size, float scaleFactor) {
        super((int) (x * scaleFactor), (int) (y * scaleFactor), (int) (size * scaleFactor), (int) (size * scaleFactor), Text.empty());
        this.scaleFactor = scaleFactor;
        this.x = x;
        this.y = y;
        this.size = size;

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
        Matrix4f mul_matrix = new Matrix4f(
                new Vector4f(scaleFactor, 0, 0, 0),
                new Vector4f(0, scaleFactor, 0, 0),
                new Vector4f(0, 0, 1F, 0),
                new Vector4f(0, 0, 0, 1F)
        );
        MatrixStack stack = context.getMatrices();
        stack.push();
        stack.peek().getPositionMatrix().mul(mul_matrix);

        context.drawTexture(identifier, x, y, 0, 0, size, size, size, size);

        int pixelSize = size / IMAGE_SIZE;
        int offset = pixelSize * OFFSET;
        for (int pixelX = 0; pixelX < IMAGE_SIZE; pixelX++) {
            for (int pixelY = 0; pixelY < IMAGE_SIZE; pixelY++) {
                if (pixelX >= LOW_EDGE && pixelX < HIGH_EDGE && pixelY >= LOW_EDGE && pixelY < HIGH_EDGE) {
                    int rectX1 = x + (pixelX - OFFSET) * pixelSize + offset;
                    int rectX2 = x + (pixelX - OFFSET + 1) * pixelSize + offset;
                    int rectY1 = y + (pixelY - OFFSET) * pixelSize + offset;
                    int rectY2 = y + (pixelY - OFFSET + 1) * pixelSize + offset;
                    context.fill(rectX1, rectY1, rectX2, rectY2, grid[pixelX - OFFSET][pixelY - OFFSET]);
                }
            }
        }

        stack.pop();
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
        mouseX /= scaleFactor;
        mouseY /= scaleFactor;

        int pixelX = (int) ((mouseX - x) / size * IMAGE_SIZE);
        int pixelY = (int) ((mouseY - y) / size * IMAGE_SIZE);
        if (pixelX >= LOW_EDGE && pixelX < HIGH_EDGE && pixelY >= LOW_EDGE && pixelY < HIGH_EDGE) {
            grid[pixelX - OFFSET][pixelY - OFFSET] = state.getSelectedColor().valueARGB;
            image.setColor(pixelX, pixelY, state.getSelectedColor().valueABGR);
        }
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {}
}
