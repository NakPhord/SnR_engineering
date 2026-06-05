package np_mods.snr_engineering.network.C2S;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import np_mods.snr_engineering.spell.pattern.rune.Runes;
import np_mods.snr_engineering.util.MacroUtils;

public class RegistryMacroRuneC2SPacket {

    public static void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler,
                               PacketByteBuf buf, PacketSender responseSender) {
        try {
            long id = buf.readLong();
            MacroUtils.MacroParameters parameters = MacroUtils.loadFromFile(id);
            Runes.registryMacroRune(id, parameters.name(), parameters.pattern());
        } catch (Exception e) {
            System.out.println("Trying to register macro rune without id");
        }
    }
}
