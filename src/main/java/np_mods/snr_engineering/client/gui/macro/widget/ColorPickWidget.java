package np_mods.snr_engineering.client.gui.macro.widget;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import np_mods.snr_engineering.client.gui.macro.MacroState;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class ColorPickWidget extends ClickableWidget {
    private final static int FRAME_COLOR = 0xFF302C4B;

    private final static int ACTIVE_SIZE = 15, PASSIVE_SIZE = 13;

    private final MacroState state;
    private final MacroState.Color color;

    private final int x, y;
    private final int pixelCoeff;
    private final float scaleFactor;

    public ColorPickWidget(MacroState state, int x, int y, int pixelCoeff, float scaleFactor, MacroState.Color color) {
        super((int) (x * scaleFactor), (int) (y * scaleFactor), (int) (ACTIVE_SIZE * pixelCoeff * scaleFactor), (int) (ACTIVE_SIZE * pixelCoeff * scaleFactor), Text.empty());

        this.x = x;
        this.y = y;
        this.pixelCoeff = pixelCoeff;
        this.scaleFactor = scaleFactor;
        this.state = state;
        this.color = color;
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

        int offset = (isActive() ? 0 : (ACTIVE_SIZE - PASSIVE_SIZE) / 2) * pixelCoeff;
        int size = (isActive() ? ACTIVE_SIZE : PASSIVE_SIZE) * pixelCoeff;
        int frameThickness = pixelCoeff;

        int x1 = x + offset;
        int y1 = y + offset;
        int x2 = x1 + frameThickness;
        int y2 = y1 + frameThickness;

        int x4 = x1 + size;
        int y4 = y1 + size;
        int x3 = x4 - frameThickness;
        int y3 = y4 - frameThickness;

        context.fill(x1, y1, x4, y4, color.valueARGB);

        context.fill(x1, y1, x2, y4, FRAME_COLOR);
        context.fill(x1, y1, x4, y2, FRAME_COLOR);
        context.fill(x3, y1, x4, y4, FRAME_COLOR);
        context.fill(x1, y3, x4, y4, FRAME_COLOR);

        stack.pop();
    }

    private boolean isActive() {
        return state.getSelectedColor() == color;
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        state.setSelectedColor(color);
        super.onClick(mouseX, mouseY);
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {}
}
