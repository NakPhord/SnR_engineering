package np_mods.snr_engineering.client.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.data.EntityDataSaver;
import np_mods.snr_engineering.data.mana.ManaData;
import np_mods.snr_engineering.spell.component.element.Element;

import java.util.HashMap;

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
        int rectY = offset + barHeight / 20 * 5;

        int rectHeight = barHeight / 20 * 7;
        int maxRectWidth = barWidth / 83 * 58;

        ManaData data = new ManaData((EntityDataSaver) client.player);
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
