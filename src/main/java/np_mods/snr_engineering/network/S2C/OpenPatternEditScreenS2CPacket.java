package np_mods.snr_engineering.network.S2C;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import np_mods.snr_engineering.client.gui.pattern_edit.PatternEditScreen;
import np_mods.snr_engineering.util.ItemStackUtils;

public class OpenPatternEditScreenS2CPacket {

    public static void receive(MinecraftClient client, ClientPlayNetworkHandler handler, PacketByteBuf buf, PacketSender responseSender) {
        ItemStack stack = buf.readItemStack();
        try {
            client.execute(() -> client.setScreen(new PatternEditScreen(client.player, ItemStackUtils.getSpellPatternFromNBT(stack))));
        } catch (Exception e) {
            System.out.println("Error while opening rune grid");
        }
    }
}
