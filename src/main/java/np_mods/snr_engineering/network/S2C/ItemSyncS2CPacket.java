package np_mods.snr_engineering.network.S2C;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Hand;

public class ItemSyncS2CPacket {

    public static void receive(MinecraftClient client, ClientPlayNetworkHandler handler,
                               PacketByteBuf buf, PacketSender responseSender) {
        try {
            ItemStack item = buf.readItemStack();
            if (client.player != null)
                client.player.setStackInHand(Hand.MAIN_HAND, item);
        } catch (Exception e) {
            System.out.println("Trying to sync empty stack or not valid hand");
        }
    }
}
