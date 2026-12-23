package np_mods.snr_engineering.client.gui.pattern_edit.widget;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.client.gui.pattern_edit.MacroPatternEditScreen;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreenState;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.registry.internal.RuneTypes;
import np_mods.snr_engineering.spell.pattern.rune.misc.MacroRune;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class RuneListWidget extends ClickableWidget {

    private static final Identifier SELECTION = new Identifier(SnREngineering.MOD_ID, "textures/gui/runelist/selection.png");
    private static final Identifier MAIN = new Identifier(SnREngineering.MOD_ID, "textures/gui/runelist/rune_list.png");
    private static final Identifier SLIDER_TOP = new Identifier(SnREngineering.MOD_ID, "textures/gui/runelist/slider_top.png");
    private static final Identifier SLIDER_MIDDLE = new Identifier(SnREngineering.MOD_ID, "textures/gui/runelist/slider_middle.png");
    private static final Identifier SLIDER_BOTTOM = new Identifier(SnREngineering.MOD_ID, "textures/gui/runelist/slider_bottom.png");
    private static final int
            LIST_WIDTH = 121, LIST_HEIGHT = 196,
            RUNE_X = 34, RUNE_Y = 24, RUNE_SIZE = 16, RUNE_GAP = 13,
            SELECTION_X = 27, SELECTION_Y = 19, SELECTION_WIDTH = 84, SELECTION_HEIGHT = 26, SELECTION_GAP = 3,
            TEXT_X = 58, TEXT_Y = 28, TEXT_WIDTH = 49, TEXT_HEIGHT = 8, TEXT_GAP = 21,
            EDGE_HEIGHT = 17, ELEMENT_HEIGHT = 29,
            LINES_AMOUNT = 6,
            SLIDER_X = 19, SLIDER_Y = 26, MAX_SLIDER_HEIGHT = 156, MIN_SLIDER_HEIGHT = 6, SLIDER_SEGMENT_HEIGHT = 3, SLIDER_WIDTH = 8;

    private final TextRenderer textRenderer;
    private final PatternEditScreenState state;
    private final Screen screen;

    private final int pixelCoeff;
    private final float scaleFactor;
    private final int x, y, width, height;

    private int scroll = 0;

    public RuneListWidget(Screen screen, PatternEditScreenState state, int x, int y, int pixelCoeff, float scaleFactor, TextRenderer textRenderer) {
        super((int) (x * scaleFactor), (int) (y * scaleFactor), (int) (LIST_WIDTH * pixelCoeff * scaleFactor), (int) (LIST_HEIGHT * pixelCoeff * scaleFactor), Text.empty());
        this.x = x;
        this.y = y;
        this.width = LIST_WIDTH * pixelCoeff;
        this.height = LIST_HEIGHT * pixelCoeff;
        this.pixelCoeff = pixelCoeff;
        this.state = state;
        this.screen = screen;
        this.textRenderer = textRenderer;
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

        context.drawTexture(MAIN, x, y, 0, 0, width, height, width, height);

        clampScroll();
        for (int line = 0; line < LINES_AMOUNT; line++) {
            List<Identifier> runes = state.getRunesInSelectedTab();
            if ((line + scroll) >= runes.size() || line + scroll < 0)
                break;
            Identifier rune = runes.get(line + scroll);

            if (rune.equals(state.getSelectedRune())) {
                context.drawTexture(
                        SELECTION,
                        x + SELECTION_X * pixelCoeff,
                        y + (SELECTION_Y + line * (SELECTION_HEIGHT + SELECTION_GAP)) * pixelCoeff,
                        0,
                        0,
                        SELECTION_WIDTH * pixelCoeff,
                        SELECTION_HEIGHT * pixelCoeff,
                        SELECTION_WIDTH * pixelCoeff,
                        SELECTION_HEIGHT * pixelCoeff
                );
            }
            GuiUtils.drawRune(
                    rune,
                    context,
                    x + RUNE_X * pixelCoeff,
                    y + (RUNE_Y + line * (RUNE_SIZE + RUNE_GAP)) * pixelCoeff,
                    RUNE_SIZE * pixelCoeff
            );

            RuneData runeData = RuneTypes.getRuneData(rune);
            GuiUtils.drawTextInBox(
                    context,
                    textRenderer,
                    runeData.getName(),
                    x + TEXT_X * pixelCoeff,
                    y + (TEXT_Y + line * (TEXT_HEIGHT + TEXT_GAP)) * pixelCoeff,
                    TEXT_WIDTH * pixelCoeff,
                    TEXT_HEIGHT * pixelCoeff,
                    0xCF8933,
                    new GuiUtils.TextSettings()
            );
        }

        int sliderHeight = Math.min(
                MAX_SLIDER_HEIGHT,
                Math.max(
                        MAX_SLIDER_HEIGHT * LINES_AMOUNT / state.getRunesInSelectedTab().size() / SLIDER_SEGMENT_HEIGHT * SLIDER_SEGMENT_HEIGHT,
                        MIN_SLIDER_HEIGHT
                )
        );
        int sliderShift = (int) Math.round(((double) scroll / Math.max(state.getRunesInSelectedTab().size() - LINES_AMOUNT, 0)) * (MAX_SLIDER_HEIGHT - sliderHeight));
        for (int i = sliderShift; i < sliderShift + sliderHeight; i += SLIDER_SEGMENT_HEIGHT) {
            Identifier identifier = SLIDER_MIDDLE;
            if (i == sliderShift) identifier = SLIDER_TOP;
            if (i == sliderShift + sliderHeight - SLIDER_SEGMENT_HEIGHT) identifier = SLIDER_BOTTOM;

            context.drawTexture(
                    identifier,
                    x + SLIDER_X * pixelCoeff,
                    y + (SLIDER_Y + i) * pixelCoeff,
                    0,
                    0,
                    SLIDER_WIDTH * pixelCoeff,
                    SLIDER_SEGMENT_HEIGHT * pixelCoeff,
                    SLIDER_WIDTH * pixelCoeff,
                    SLIDER_SEGMENT_HEIGHT * pixelCoeff
            );
        }
        stack.pop();
    }

    private void clampScroll() {
        int maxScroll = Math.max(state.getRunesInSelectedTab().size() - LINES_AMOUNT, 0);
        if (scroll > maxScroll)
            scroll = maxScroll;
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
        int clickedOnIndex = (int) ((mouseY / scaleFactor - y - EDGE_HEIGHT * pixelCoeff) / (ELEMENT_HEIGHT * pixelCoeff));
        if (clickedOnIndex < 0 || clickedOnIndex >= LINES_AMOUNT)
            return;

        List<Identifier> runesIdentifiers = state.getRunesInSelectedTab();
        if (clickedOnIndex + scroll >= runesIdentifiers.size() || clickedOnIndex + scroll < 0) return;
        Identifier identifier = runesIdentifiers.get(clickedOnIndex + scroll);

        if (button == GLFW.GLFW_MOUSE_BUTTON_1)
            state.setSelectedRune(identifier);
        else if (button == GLFW.GLFW_MOUSE_BUTTON_2)
            ; //rune desc in future
        else if (button == GLFW.GLFW_MOUSE_BUTTON_3 && RuneTypes.getRuneData(identifier).getRune() instanceof MacroRune) {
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
