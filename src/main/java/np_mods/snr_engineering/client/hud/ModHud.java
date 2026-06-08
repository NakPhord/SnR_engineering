package np_mods.snr_engineering.client.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.data.ManaData;
import np_mods.snr_engineering.spell.component.element.Element;

import java.util.HashMap;

public class ModHud {

    private static final Identifier MANA_BAR = new Identifier(SnREngineering.MOD_ID, "textures/hud/mana_bar.png");
    private static final Identifier MANA_LINE = new Identifier(SnREngineering.MOD_ID, "textures/hud/mana_line.png");

    private static final int BAR_PIXEL_WIDTH = 83, BAR_PIXEL_HEIGHT = 20;

    public void onHudRender(DrawContext drawContext, TextRenderer renderer) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null)
            return;

        int offset = (int) (MinecraftClient.getInstance().getWindow().getScaledHeight() * 0.04);

        int barHeight = (offset / 10 + 1) * BAR_PIXEL_HEIGHT;
        double pixelCoeff = (double) barHeight / BAR_PIXEL_HEIGHT;
        int barWidth = (int) (pixelCoeff * BAR_PIXEL_WIDTH);

        int rectX = offset + (int) (pixelCoeff * 22);
        int rectY = offset + (int) (pixelCoeff * 5);

        int maxRectWidth = (int) (pixelCoeff * 58);
        int rectHeight = (int) (pixelCoeff * 7);

        ManaData data = new ManaData(client.player);
        int rectWidth = (int) Math.round(maxRectWidth * data.getAllManaPercentage());

        drawContext.drawTexture(MANA_LINE, rectX, rectY, 0, 0, rectWidth, rectHeight, maxRectWidth, rectHeight);

        HashMap<Element, Double> elementalPercentages = data.getElementalManaPercentage();
        double percentageSum = 0;
        int startEdge = rectX;
        for (Element element : elementalPercentages.keySet()) {
            percentageSum += elementalPercentages.get(element);
            int endEdge = rectX + (int) Math.round(percentageSum * maxRectWidth);
            drawContext.fill(startEdge, rectY, endEdge, rectY + rectHeight, element.getColor());
            startEdge = endEdge;
        }

        drawContext.drawTexture(MANA_BAR, offset, offset, 0, 0, barWidth, barHeight, barWidth, barHeight);
    }
}
