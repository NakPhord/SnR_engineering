package np_mods.snr_engineering.network.C2S;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.registry.CardinalComponents;

import java.util.HashSet;
import java.util.List;

public class OpenMacroRuneC2SPacket {
    public static void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler,
                               PacketByteBuf buf, PacketSender responseSender) {
        Identifier identifier = new Identifier(SnREngineering.MOD_ID, String.valueOf(buf.readLong()));
        CardinalComponents.OPENED_RUNES.get(player).addRunes(new HashSet<>(List.of(identifier)), player);
    }
}
