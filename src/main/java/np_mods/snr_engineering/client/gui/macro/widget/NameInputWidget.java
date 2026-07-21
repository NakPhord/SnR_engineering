package np_mods.snr_engineering.client.gui.macro.widget;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.client.gui.macro.MacroState;
import org.joml.Matrix4f;
import org.joml.Vector4f;


public class NameInputWidget extends ClickableWidget {

    private final static int MAX_NAME_LENGTH = 16;

    private final static int TICKS_PER_BLINK = 10;
    private boolean blink = true;
    private int tick = 0;

    private final MacroState state;
    private final TextRenderer textRenderer;
    private boolean clicked = false, valueInput = false;

    private final int x, y, width, height;
    private final float scaleFactor;

    public NameInputWidget(MacroState state, TextRenderer textRenderer, int x, int y, int width, int height, float scaleFactor) {
        super((int) (x * scaleFactor), (int) (y * scaleFactor), (int) (width * scaleFactor), (int) (height * scaleFactor), Text.empty());
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.scaleFactor = scaleFactor;
        this.state = state;
        this.textRenderer = textRenderer;
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        if (!clicked) state.setName("");
        valueInput = true;
        clicked = true;
        super.onClick(mouseX, mouseY);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (valueInput) {
            if (state.getName().length() < MAX_NAME_LENGTH) state.setName(state.getName() + chr);
        }
        return super.charTyped(chr, modifiers);
    }

    @Override
    public void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        Matrix4f mul_matrix = new Matrix4f(
                new Vector4f(scaleFactor, 0, 0, 0),
                new Vector4f(0, scaleFactor, 0, 0),
                new Vector4f(0, 0, 1F, 0),
                new Vector4f(0, 0, 0, 1F)
        );
        MatrixStack stack = context.getMatrices();
        stack.push();
        stack.peek().getPositionMatrix().mul(mul_matrix);

        tick++;
        if (tick * 20 / MinecraftClient.getInstance().getCurrentFps() >= TICKS_PER_BLINK) {
            tick = 0;
            blink = !blink;
        }
        String shownText = state.getName() + ((blink && valueInput) ? "|" : "");
        int addToTextWidth = (blink && valueInput) ? 0 : 2;

        GuiUtils.drawTextInBox(context, textRenderer, Text.literal(shownText), x, y, width, height, 0xCF8933, new GuiUtils.TextSettings().addToWidth(addToTextWidth));

        stack.pop();
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (valueInput) {
            if (keyCode == 259) {
                if (!state.getName().isEmpty()) {
                    state.setName(state.getName().substring(0, state.getName().length() - 1));
                }
            }
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {}
}
