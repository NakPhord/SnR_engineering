package np_mods.snr_engineering.client.gui.macro.widget;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import np_mods.snr_engineering.client.gui.macro.MacroState;

public class ColorPickWidget extends ClickableWidget {
    private final static int FRAME_COLOR = 0xFF350000;

    private final MacroState state;
    private final MacroState.Color color;
    private final int activeSize, passiveSize;

    public ColorPickWidget(MacroState state, int x, int y, int passiveSize, int activeSize, MacroState.Color color) {
        super(x, y, activeSize, activeSize, Text.empty());

        this.state = state;
        this.color = color;
        this.activeSize = activeSize;
        this.passiveSize = passiveSize;
    }

    @Override
    protected void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        double offset = isActive() ? 0 : (activeSize - passiveSize) / 2.0;
        int size = isActive() ? activeSize : passiveSize;
        int frameThickness = (size + 9) / 10;

        int x1 = (int) (getX() + offset);
        int y1 = (int) (getY() + offset);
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
