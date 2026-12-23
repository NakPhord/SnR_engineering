package np_mods.snr_engineering.client.gui.pattern_edit.widget.grid;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.client.gui.GuiUtils;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreen;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreenState;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.registry.internal.RuneTypes;
import org.joml.Matrix4f;
import org.joml.Vector2i;
import org.joml.Vector4f;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL11;

public class GridTileWidget extends ClickableWidget {

    private static final Identifier START_FRAME = new Identifier(SnREngineering.MOD_ID, "textures/gui/start_frame.png");

    private final PatternEditScreenState state;
    private final PatternEditScreen parentScreen;
    private RuneData storedData;

    private final int x, y, size;
    private final Vector2i coordinates;
    private final float scaleFactor;

    public GridTileWidget(PatternEditScreen screen, PatternEditScreenState state, int x, int y, int size, float scaleFactor, Vector2i coordinates) {
        super((int) (x * scaleFactor), (int) (y * scaleFactor), (int) (size * scaleFactor), (int) (size * scaleFactor), Text.empty());
        parentScreen = screen;
        this.state = state;
        this.x = x;
        this.y = y;
        this.size = size;
        this.coordinates = coordinates;
        setData(RuneTypes.EMPTY_DATA);

        this.scaleFactor = scaleFactor;
    }

    public void setData(RuneData newData) {
        storedData = newData;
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

        Identifier selected = state.getSelectedRune();
        GuiUtils.drawRune((isHovered() && selected != null) ? RuneTypes.getRuneData(selected) : storedData, context, x, y, size);

        if (coordinates.equals(parentScreen.getPatternStart())) {
            RenderSystem.depthFunc(GL11.GL_EQUAL);
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(GL11.GL_SRC_COLOR, GL11.GL_ONE);

            RenderSystem.setShaderTexture(0, new Identifier("textures/misc/enchanted_glint_item.png"));

            Tessellator tessellator = Tessellator.getInstance();
            BufferBuilder buffer = tessellator.getBuffer();
            buffer.begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE);

            float time = (float) (System.currentTimeMillis() % 3000) / 3000f;
            float uOffset = time * 0.2f;
            float vOffset = time * 0.1618f;

            buffer.vertex(x * scaleFactor, (y + size) * scaleFactor, 0).texture(uOffset, vOffset + 0.1f).next();
            buffer.vertex((x + size) * scaleFactor, (y + size) * scaleFactor, 0).texture(uOffset + 0.1f, vOffset + 0.1f).next();
            buffer.vertex((x + size) * scaleFactor, y * scaleFactor, 0).texture(uOffset + 0.1f, vOffset).next();
            buffer.vertex(x * scaleFactor, y * scaleFactor, 0).texture(uOffset, vOffset).next();

            tessellator.draw();

            RenderSystem.defaultBlendFunc();
            RenderSystem.depthFunc(GL11.GL_LEQUAL);
            context.drawTexture(START_FRAME, x, y, 0, 0, size, size, size, size);
        }
        stack.pop();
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
