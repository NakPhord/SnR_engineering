package np_mods.snr_engineering.client.gui.pattern_edit.widget;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.client.gui.pattern_edit.MacroPatternEditScreen;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreenState;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.spell.pattern.rune.Runes;
import np_mods.snr_engineering.spell.pattern.rune.misc.MacroRune;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class RuneListWidget extends ClickableWidget {

    private static final Identifier top = new Identifier(SnREngineering.MOD_ID, "textures/gui/runelist/top.png");
    private static final Identifier middle = new Identifier(SnREngineering.MOD_ID, "textures/gui/runelist/middle.png");
    private static final Identifier bottom = new Identifier(SnREngineering.MOD_ID, "textures/gui/runelist/bottom.png");
    private static final Identifier element = new Identifier(SnREngineering.MOD_ID, "textures/gui/runelist/element.png");
    private static final Identifier selection = new Identifier(SnREngineering.MOD_ID, "textures/gui/runelist/selection.png");
    private static final int
            LIST_WIDTH = 122, EDGE_HEIGHT = 8,
            MIDDLE_HEIGHT = 1,
            ELEMENT_WIDTH = 110, ELEMENT_HEIGHT = 26,
            SELECTION_WIDTH = 112, SELECTION_HEIGHT = 28,
            INTERSECTION = 2, GAP = 2;

    private final TextRenderer textRenderer;
    private final PatternEditScreenState state;
    private final Screen screen;

    private int scroll = 0, linesAmount;

    private double pixelCoeff;

    public RuneListWidget(Screen screen, PatternEditScreenState state, int x, int y, int width, int height, TextRenderer textRenderer) {
        super(x, y, width, height, Text.empty());
        this.state = state;
        this.screen = screen;
        this.textRenderer = textRenderer;
    }

    @Override
    protected void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        int minHeight = (int) ((double) height / width * LIST_WIDTH);
        int edgesHeight = (EDGE_HEIGHT - INTERSECTION) * 2;
        linesAmount = (minHeight - edgesHeight) / (ELEMENT_HEIGHT + GAP) + 1;

        pixelCoeff = (double) height / (edgesHeight + linesAmount * (ELEMENT_HEIGHT + GAP) - GAP);
        int x = getX();
        int y = getY();

        int trueListWidth = (int) (LIST_WIDTH * pixelCoeff);
        x += (int) Math.round((width - trueListWidth) / 2.0);
        int trueEdgeHeight = (int) (EDGE_HEIGHT * pixelCoeff);
        context.drawTexture(top, x, y, 0, 0, trueListWidth, trueEdgeHeight, trueListWidth, trueEdgeHeight);
        context.drawTexture(middle, x, y + trueEdgeHeight, 0, 0, trueListWidth, height - 2 * trueEdgeHeight, trueListWidth, height - 2 * trueEdgeHeight);
        context.drawTexture(bottom, x, y + height - trueEdgeHeight, 0, 0, trueListWidth, trueEdgeHeight, trueListWidth, trueEdgeHeight);

        clampScroll();
        int xOffset = (LIST_WIDTH - ELEMENT_WIDTH) / 2;
        for (int i = 0; i < linesAmount; i++) {
            List<Identifier> runesIdentifiers = state.getRunesInSelectedTab();
            if ((i + scroll) >= runesIdentifiers.size() || i + scroll < 0)
                break;
            Identifier runeIdentifier = runesIdentifiers.get(i + scroll);

            int yOffset = EDGE_HEIGHT - INTERSECTION + (GAP + ELEMENT_HEIGHT) * i;
            context.drawTexture(
                    element,
                    (int) Math.round(x + xOffset * pixelCoeff),
                    (int) Math.round(y + yOffset * pixelCoeff),
                    0,
                    0,
                    (int) Math.round(ELEMENT_WIDTH * pixelCoeff),
                    (int) Math.round(ELEMENT_HEIGHT * pixelCoeff),
                    (int) Math.round(ELEMENT_WIDTH * pixelCoeff),
                    (int) Math.round(ELEMENT_HEIGHT * pixelCoeff)
            );

            if (runeIdentifier.equals(state.getSelectedRune())) {
                context.drawTexture(
                        selection,
                        (int) Math.round(x + (xOffset - 1) * pixelCoeff),
                        (int) Math.round(y + (yOffset - 1) * pixelCoeff),
                        0,
                        0,
                        (int) Math.round(SELECTION_WIDTH * pixelCoeff),
                        (int) Math.round(SELECTION_HEIGHT * pixelCoeff),
                        (int) Math.round(SELECTION_WIDTH * pixelCoeff),
                        (int) Math.round(SELECTION_HEIGHT * pixelCoeff)
                );
            }
            GuiUtils.drawRune(runeIdentifier, context,
                    (int) Math.round(x + (xOffset + 5) * pixelCoeff),
                    (int) Math.round(y + (yOffset + 5) * pixelCoeff),
                    (int) Math.round(pixelCoeff * 16)
            );

            RuneData runeData = Runes.getRuneData(runeIdentifier);
            GuiUtils.drawTextInBox(
                    context,
                    textRenderer,
                    runeData.getName(),
                    (int) Math.round(x + (xOffset + 29) * pixelCoeff),
                    (int) Math.round(y + (yOffset + 9) * pixelCoeff),
                    (int) Math.round(pixelCoeff * 75),
                    (int) Math.round(pixelCoeff * 8),
                    0x591800,
                    new GuiUtils.TextSettings()
            );
        }
    }

    private void clampScroll() {
        List<Identifier> runesIdentifiers = state.getRunesInSelectedTab();
        if (scroll > runesIdentifiers.size() - linesAmount)
            scroll = runesIdentifiers.size() - linesAmount;
        if (scroll < 0)
            scroll = 0;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (this.active && this.visible && this.isValidClickButton(button) && this.clicked(mouseX, mouseY)) {
            this.playDownSound(MinecraftClient.getInstance().getSoundManager());
            this.onClick(mouseX, mouseY, button);
            return true;
        }
        return false;
    }

    @Override
    protected boolean isValidClickButton(int button) {
        return button == GLFW.GLFW_MOUSE_BUTTON_1 || button == GLFW.GLFW_MOUSE_BUTTON_2 || button == GLFW.GLFW_MOUSE_BUTTON_3;
    }

    public void onClick(double mouseX, double mouseY, int button) {
        super.onClick(mouseX, mouseY);
        int clickedOnIndex = (int) ((mouseY - getY() - (EDGE_HEIGHT - 1.5 * INTERSECTION) * pixelCoeff) / ((ELEMENT_HEIGHT + GAP) * pixelCoeff));
        if (clickedOnIndex < 0 || clickedOnIndex >= linesAmount)
            return;

        List<Identifier> runesIdentifiers = state.getRunesInSelectedTab();
        if (clickedOnIndex + scroll >= runesIdentifiers.size() || clickedOnIndex + scroll < 0) return;
        Identifier identifier = runesIdentifiers.get(clickedOnIndex + scroll);

        if (button == GLFW.GLFW_MOUSE_BUTTON_1)
            state.setSelectedRune(identifier);
        else if (button == GLFW.GLFW_MOUSE_BUTTON_2)
            ; //rune desc in future
        else if (button == GLFW.GLFW_MOUSE_BUTTON_3 && Runes.getRuneData(identifier).getRune() instanceof MacroRune) {
            MinecraftClient.getInstance().setScreen(new MacroPatternEditScreen(screen, MinecraftClient.getInstance().player, Long.parseLong(identifier.getPath())));
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        scroll -= (int) amount;
        return super.mouseScrolled(mouseX, mouseY, amount);
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {}
}
