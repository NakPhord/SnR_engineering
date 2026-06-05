package np_mods.snr_engineering.client.gui.pattern_edit.widget.grid;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreen;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.spell.pattern.rune.Runes;
import org.joml.Vector2i;
import org.lwjgl.glfw.GLFW;

public class GridTileWidget extends ClickableWidget {

    private static final Identifier identifier = new Identifier(SnREngineering.MOD_ID, "textures/gui/runes.png");

    private final PatternEditScreen parentScreen;
    private RuneData storedData;

    private final int x, y;
    private final Vector2i coordinates;

    public GridTileWidget(PatternEditScreen screen, int x, int y, int width, int height, Vector2i coordinates) {
        super(x, y, width, height, Text.empty());
        parentScreen = screen;
        this.x = x;
        this.y = y;
        this.coordinates = coordinates;
        setData(Runes.EMPTY_DATA);
    }

    public void setData(RuneData newData) {
        storedData = newData;
    }

    @Override
    protected void renderButton(DrawContext context, int mouseX, int mouseY, float delta) {
        GuiUtils.drawRune(storedData, context, x, y, width);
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
        if (button == GLFW.GLFW_MOUSE_BUTTON_1)
            setData(parentScreen.changeGridTile(coordinates, false));
        else if (button == GLFW.GLFW_MOUSE_BUTTON_2)
            setData(parentScreen.changeGridTile(coordinates, true));
        else if (button == GLFW.GLFW_MOUSE_BUTTON_3)
            parentScreen.openEditScreen(storedData);
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {}
}
