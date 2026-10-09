package np_mods.snr_engineering.client.gui.macro;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.macro.widget.ColorPickWidget;
import np_mods.snr_engineering.client.gui.macro.widget.ImageCreationWidget;
import np_mods.snr_engineering.client.gui.macro.widget.NameInputWidget;
import np_mods.snr_engineering.client.gui.macro.widget.SaveButtonWidget;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class MacroEditScreen extends Screen {
    private static final Identifier BACKGROUND = new Identifier(SnREngineering.MOD_ID, "textures/gui/macro/back.png");

    private final MacroState state;
    private final Screen parentScreen;

    private static final int
            WIDTH = 106, HEIGHT = 97,
            IMAGE_X = 16, IMAGE_Y = 37, IMAGE_SIZE = 48,
            COLOR_PICK_X = 73, COLOR_PICK_Y_1 = 37, COLOR_PICK_Y_2 = 54, COLOR_PICK_Y_3 = 71,
            NAME_X = 10, NAME_Y = 11, NAME_WIDTH = 77, NAME_HEIGHT = 13,
            SAVE_X = 101, SAVE_Y = 2;

    private int x, y, height, width;
    private float scaleFactor;

    public MacroEditScreen(Screen parentScreen, MacroState state) {
        super(Text.empty());
        this.parentScreen = parentScreen;
        this.state = state;
    }

    @Override
    protected void init() {
        assert client != null;
        int screenWidth = client.getWindow().getWidth();
        int screenHeight = client.getWindow().getHeight();

        scaleFactor = (float) (1 / client.getWindow().getScaleFactor());

        int pixelCoeff = Math.max(Math.min(screenWidth / WIDTH / 3, screenHeight / HEIGHT), 1);

        width = WIDTH * pixelCoeff;
        height = HEIGHT * pixelCoeff;
        x = (screenWidth - width) / 2;
        y = (screenHeight - height) / 2;

        int imageX = x + IMAGE_X * pixelCoeff;
        int imageY = y + IMAGE_Y * pixelCoeff;
        int imageSize = IMAGE_SIZE * pixelCoeff;
        addDrawableChild(new ImageCreationWidget(state, imageX, imageY, imageSize, scaleFactor));

        int colorPickX = x + COLOR_PICK_X * pixelCoeff;
        int colorPickY1 = y + COLOR_PICK_Y_1 * pixelCoeff;
        int colorPickY2 = y + COLOR_PICK_Y_2 * pixelCoeff;
        int colorPickY3 = y + COLOR_PICK_Y_3 * pixelCoeff;

        addDrawableChild(new ColorPickWidget(state, colorPickX, colorPickY1, pixelCoeff, scaleFactor, MacroState.Color.BACKGROUND));
        addDrawableChild(new ColorPickWidget(state, colorPickX, colorPickY2, pixelCoeff, scaleFactor, MacroState.Color.ACTIVE_1));
        addDrawableChild(new ColorPickWidget(state, colorPickX, colorPickY3, pixelCoeff, scaleFactor, MacroState.Color.ACTIVE_2));

        int nameX = x + NAME_X * pixelCoeff;
        int nameY = y + NAME_Y * pixelCoeff;
        int nameWidth = NAME_WIDTH * pixelCoeff;
        int nameHeight = NAME_HEIGHT * pixelCoeff;

        addDrawableChild(new NameInputWidget(state, textRenderer, nameX, nameY, nameWidth, nameHeight, scaleFactor));

        int saveX = x + SAVE_X * pixelCoeff;
        int saveY = y + SAVE_Y * pixelCoeff;
        addDrawableChild(new SaveButtonWidget(this, saveX, saveY, pixelCoeff, scaleFactor));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);
        Matrix4f mul_matrix = new Matrix4f(
                new Vector4f(scaleFactor, 0, 0, 0),
                new Vector4f(0, scaleFactor, 0, 0),
                new Vector4f(0, 0, 1F, 0),
                new Vector4f(0, 0, 0, 1F)
        );
        MatrixStack stack = context.getMatrices();
        stack.push();
        stack.peek().getPositionMatrix().mul(mul_matrix);

        context.drawTexture(BACKGROUND, x, y, 0, 0, width, height, width, height);

        stack.pop();
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        state.saveMacroRune();
        if (parentScreen != null) {
            assert client != null;
            client.setScreen(parentScreen);
        } else {
            super.close();
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
