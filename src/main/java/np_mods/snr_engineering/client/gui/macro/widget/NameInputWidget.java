package np_mods.snr_engineering.client.gui.macro.widget;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.client.gui.macro.MacroState;


public class NameInputWidget extends ClickableWidget {

    private final static int MAX_NAME_LENGTH = 16;
    private final static int TEXT_COLOR = 0xFF591800;

    private final static int TICKS_PER_BLINK = 10;
    private boolean blink = true;
    private int tick = 0;

    private final MacroState state;
    private final TextRenderer textRenderer;
    private boolean clicked = false, valueInput = false;


    public NameInputWidget(MacroState state, TextRenderer textRenderer, int x, int y, int width, int height) {
        super(x, y, width, height, Text.empty());
        this.state = state;
        this.textRenderer = textRenderer;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        valueInput = false;
        if (this.active && this.visible && this.isValidClickButton(button) && this.clicked(mouseX, mouseY)) {
            if (mouseX >= getX() && mouseX <= getX() + getWidth() && mouseY >= getY() && mouseY <= getY() + getHeight()) {
                if (!clicked) state.setName("");
                valueInput = true;
                clicked = true;
            }
            return true;
        }
        return false;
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
        tick++;
        if (tick * 20 / MinecraftClient.getInstance().getCurrentFps() >= TICKS_PER_BLINK) {
            tick = 0;
            blink = !blink;
        }
        String shownText = state.getName() + ((blink && valueInput) ? "|" : "");
        int addToTextWidth = (blink && valueInput) ? 0 : 2;

        GuiUtils.drawTextInBox(context, textRenderer, Text.literal(shownText), getX(), getY() + getHeight() / 4, getWidth(), getHeight() - getHeight() / 2, TEXT_COLOR, new GuiUtils.TextSettings().addToWidth(addToTextWidth));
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
