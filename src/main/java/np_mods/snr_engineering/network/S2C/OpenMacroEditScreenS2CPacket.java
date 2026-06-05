package np_mods.snr_engineering.network.S2C;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.PacketByteBuf;
import np_mods.snr_engineering.client.gui.pattern_edit.MacroPatternEditScreen;
import np_mods.snr_engineering.spell.pattern.SpellPattern;

public class OpenMacroEditScreenS2CPacket {

    public static void receive(MinecraftClient client, ClientPlayNetworkHandler handler, PacketByteBuf buf, PacketSender responseSender) {
        try {
            client.execute(() -> client.setScreen(new MacroPatternEditScreen(client.player, new SpellPattern())));
        } catch (Exception e) {
            System.out.println("Error while opening macro edit screen");
        }
    }
}
