package np_mods.snr_engineering.client.gui.macro.widget;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.macro.MacroEditScreen;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class SaveButtonWidget extends ClickableWidget {
    private static final Identifier save = new Identifier(SnREngineering.MOD_ID, "textures/gui/macro/save.png");
    private static final int WIDTH = 16, HEIGHT = 17;

    private final MacroEditScreen parentScreen;
    private final int x, y, width, height;
    private final float scaleFactor;

    public SaveButtonWidget(MacroEditScreen parentScreen, int x, int y, int pixelCoeff, float scaleFactor) {
        super((int) (x * scaleFactor), (int) (y * scaleFactor), (int) (WIDTH * pixelCoeff * scaleFactor), (int) (HEIGHT * pixelCoeff * scaleFactor), Text.empty());
        this.parentScreen = parentScreen;
        this.x = x;
        this.y = y;
        this.width = WIDTH * pixelCoeff;
        this.height = HEIGHT * pixelCoeff;
        this.scaleFactor = scaleFactor;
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

        context.drawTexture(save, x, y, 0, 0, width, height, width, height);

        stack.pop();
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        parentScreen.close();
        super.onClick(mouseX, mouseY);
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {}
}
