package np_mods.snr_engineering.network;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;

public class S2CPackets {
    public static void openPatternEditScreen(ServerPlayerEntity player, ItemStack stack) {
        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeItemStack(stack);
        ServerPlayNetworking.send(player, ModPackets.OPEN_PATTERN_EDIT_SCREEN, buf);
    }

    public static void openMacroEditScreen(ServerPlayerEntity player) {
        ServerPlayNetworking.send(player, ModPackets.OPEN_MACRO_EDIT_SCREEN, PacketByteBufs.empty());
    }
}
