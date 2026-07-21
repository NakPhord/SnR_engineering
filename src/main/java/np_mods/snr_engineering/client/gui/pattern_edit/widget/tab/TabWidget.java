package np_mods.snr_engineering.client.gui.pattern_edit.widget.tab;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreenState;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class TabWidget extends ClickableWidget {
    private static final Identifier section = new Identifier(SnREngineering.MOD_ID, "textures/gui/tabsections/section.png");
    private static final int WIDTH = 38, HEIGHT = 18, X_OFFSET = 11, Y_OFFSET = 1, RUNE_SIZE = 16;

    private final PatternEditScreenState state;
    private final int tabIndex;
    private final Identifier runeToIcon;
    private final int x, y, width, height, runeX, runeY, runeSize;
    private final float scaleFactor;

    public TabWidget(PatternEditScreenState state, int tabIndex, int x, int y, int pixelCoeff, float scaleFactor) {
        super((int) (x * scaleFactor), (int) (y * scaleFactor), (int) (WIDTH * pixelCoeff * scaleFactor), (int) (HEIGHT * pixelCoeff * scaleFactor), Text.empty());
        this.state = state;
        this.tabIndex = tabIndex;
        this.scaleFactor = scaleFactor;
        runeToIcon = state.getFirstRuneInTab(tabIndex);
        this.x = x;
        this.y = y;
        width = WIDTH * pixelCoeff;
        height = HEIGHT * pixelCoeff;
        runeX = x + X_OFFSET * pixelCoeff;
        runeY = y + Y_OFFSET * pixelCoeff;
        runeSize = RUNE_SIZE * pixelCoeff;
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

        context.drawTexture(section, x, y, 0, 0, width, height, width, height);
        GuiUtils.drawRune(runeToIcon, context, runeX, runeY, runeSize);

        stack.pop();
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        state.setSelectedTab(tabIndex);
        super.onClick(mouseX, mouseY);
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {}
}
