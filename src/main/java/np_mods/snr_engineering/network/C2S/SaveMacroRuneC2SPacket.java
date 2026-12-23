package np_mods.snr_engineering.network.C2S;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import np_mods.snr_engineering.data.persistent_state.MacroRunesPersistentState;
import np_mods.snr_engineering.spell.serializer.PatternSerializer;

public class SaveMacroRuneC2SPacket {
    private static final PatternSerializer patternSerializer = new PatternSerializer();

    public static void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler,
                               PacketByteBuf buf, PacketSender responseSender) {
        try {
            long id = buf.readLong();
            String name = buf.readString();
            NbtCompound nbt = buf.readNbt();
            assert nbt != null;
            int imageWidth = buf.readInt();
            int imageHeight = buf.readInt();
            int[] icon = new int[imageHeight * imageWidth];

            for (int i = 0; i < icon.length; i++) {
                icon[i] = buf.readInt();
            }

            MacroRunesPersistentState.addRune(server, id, new MacroRunesPersistentState.MacroParams(name, icon, patternSerializer.makeObject(nbt)));
        } catch (Exception e) {
            System.out.println("Trying to register macro rune without id");
        }
    }
}
