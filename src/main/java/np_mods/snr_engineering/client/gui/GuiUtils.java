package np_mods.snr_engineering.client.gui;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.spell.pattern.rune.RuneData;
import np_mods.snr_engineering.registry.internal.RuneTypes;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class GuiUtils {

    public static void drawTextInBox(DrawContext context, TextRenderer textRenderer, Text text, int x, int y, int width, int height, int color, TextSettings settings){
        int textWidth = textRenderer.getWidth(text.asOrderedText()) - 1 + settings.addToWidth;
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

        float xOffset = settings.shiftToLeft ? 0 : (width - scale * textWidth) / 2;
        float yOffset = (height - scale * textHeight) / 2;

        if (settings.addOutline) {
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    context.drawText(textRenderer, text, Math.round((x + xOffset) / scale) + i, Math.round((y + yOffset) / scale) + j, settings.outlineColor, settings.shadow);
                }
            }
        }

        context.drawText(textRenderer, text, Math.round((x + xOffset) / scale), Math.round((y + yOffset) / scale), color, settings.shadow);

        stack.pop();
    }

    public static void drawRune(Identifier runeId, DrawContext context, int x, int y, int size) {
        drawRune(RuneTypes.getRuneData(runeId), context, x, y, size);
    }
    public static void drawRune(RuneData data, DrawContext context, int x, int y, int size) {
        try {
            context.drawTexture(data.getImage(), x, y, 0, 0, size, size, size, size);
        } catch (RuntimeException ignored) {}
    }

    public static class TextSettings {
        boolean shadow;
        int addToWidth;
        boolean shiftToLeft;
        boolean addOutline;
        int outlineColor;

        public TextSettings() {
            shadow = false;
            addToWidth = 0;
            shiftToLeft = false;
            addOutline = false;
            outlineColor = 0xFF000000;
        }

        public TextSettings addShadow() {
            shadow = true;
            return this;
        }

        public TextSettings addOutline(int color) {
            outlineColor = color;
            addOutline = true;
            return this;
        }

        public TextSettings addToWidth(int addToWidth) {
            this.addToWidth = addToWidth;
            return this;
        }

        public TextSettings shiftToLeft() {
            shiftToLeft = true;
            return this;
        }
    }
}
