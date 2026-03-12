package np_mods.snr_engineering.client.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.data.EntityDataSaver;
import np_mods.snr_engineering.data.ManaData;

public class ManaBarHud {

    private static final Identifier MANA_BAR = new Identifier(SnREngineering.MOD_ID, "textures/hud/mana_bar.png");
    private static final Identifier MANA_LINE = new Identifier(SnREngineering.MOD_ID, "textures/hud/mana_line.png");

    public void onHudRender(DrawContext drawContext, TextRenderer renderer) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null)
            return;

        int offset = (int) (MinecraftClient.getInstance().getWindow().getHeight() * 0.04);


        int barHeight = (offset / 20 + 1) * 20;
        int barWidth = barHeight / 20 * 83;

        int rectX = offset + barWidth / 83 * 22;
        int rectY = offset + barHeight / 20;

        int rectHeight = barHeight / 20 * 11;
        int maxRectWidth = barWidth / 83 * 58;

        int rectWidth = (int) Math.round(maxRectWidth * ManaData.manaPercent((EntityDataSaver) client.player));

        drawContext.drawTexture(MANA_LINE, rectX, rectY, 0, 0, rectWidth, rectHeight, maxRectWidth, rectHeight);
        drawContext.drawTexture(MANA_BAR, offset, offset, 0, 0, barWidth, barHeight, barWidth, barHeight / 20 * 32);
    }
}
