package np_mods.snr_engineering.client.gui;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.spell.pattern.rune.Runes;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class GuiUtils {

    public static void drawTextInBox(DrawContext context, TextRenderer textRenderer, Text text, int x, int y, int width, int height, int color, boolean shadow){
        drawTextInBox(context, textRenderer, text, x, y, width, height, color, shadow, 0);
    }
    public static void drawTextInBox(DrawContext context, TextRenderer textRenderer, Text text, int x, int y, int width, int height, int color, boolean shadow, int addToTextWidth){
        int textWidth = textRenderer.getWidth(text.asOrderedText()) - 1 + addToTextWidth;
        int textHeight = 7;

        float scale = Math.min(((float) width) / textWidth, ((float) height) / textHeight);
        Matrix4f mul_matrix = new Matrix4f(
                new Vector4f(scale, 0, 0, 0),
                new Vector4f(0, scale, 0, 0),
                new Vector4f(0, 0, 1F, 0),
                new Vector4f(0, 0, 0, 1F)
        );
        MatrixStack stack = context.getMatrices();
        stack.push();
        stack.peek().getPositionMatrix().mul(mul_matrix);

        float xOffset = (width - scale * textWidth) / 2;
        float yOffset = (height - scale * textHeight) / 2;

        context.drawText(textRenderer, text, Math.round((x + xOffset) / scale), Math.round((y + yOffset) / scale), color, shadow);
        stack.pop();
    }

    public static void drawRune(Identifier runeId, DrawContext context, int x, int y, int size) {
        drawRune(Runes.getRuneData(runeId), context, x, y, size);
    }
    public static void drawRune(RuneData data, DrawContext context, int x, int y, int size) {
        try {
            context.drawTexture(data.getImage(), x, y, 0, 0, size, size, size, size);
        } catch (RuntimeException ignored) {}
    }
}
