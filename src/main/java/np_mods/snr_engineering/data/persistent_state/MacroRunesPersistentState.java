package np_mods.snr_engineering.data.persistent_state;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.PersistentState;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.spell.serializer.PatternSerializer;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.registry.internal.RuneTypes;
import np_mods.snr_engineering.util.NbtHelper;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;


public class MacroRunesPersistentState extends PersistentState {
    private static final PatternSerializer patternSerializer = new PatternSerializer();

    private final Map<Long, MacroParams> macro = new ConcurrentHashMap<>();

    private static MacroRunesPersistentState get(MinecraftServer server) {
        return server.getOverworld().getPersistentStateManager().getOrCreate(MacroRunesPersistentState::fromNbt, MacroRunesPersistentState::new, "macro_runes");
    }

    public Set<Long> getMacroIds() {
        return Set.copyOf(macro.keySet());
    }

    public static void addRune(MinecraftServer server, long id, MacroParams params) {
        get(server).macro.put(id, params);
        get(server).markDirty();
        RuneTypes.registryMacroRune(id, params.name(), params.pattern());
        syncRuneToAllClients(server, id);
    }
    public static void registerRunes(MinecraftServer server) {
        get(server).macro.forEach((id, param) ->
            RuneTypes.registryMacroRune(id, param.name, param.pattern)
        );
    }
    public static void syncRuneToAllClients(MinecraftServer server, long id) {
        server.getPlayerManager().getPlayerList().forEach(player -> syncRuneToClient(server, player, id));
    }
    public static void syncRunesToClient(MinecraftServer server, ServerPlayerEntity player) {
        get(server).getMacroIds().forEach(id -> syncRuneToClient(server, player, id));
    }
    public static void syncRuneToClient(MinecraftServer server, ServerPlayerEntity player, long id) {
        MacroParams params = get(server).macro.get(id);
        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeLong(id);
        buf.writeString(params.name);
        buf.writeNbt(patternSerializer.makeCompound(params.pattern));
        buf.writeIntArray(params.icon);
        ServerPlayNetworking.send(player, ModPackets.SYNC_MACRO, buf);
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbtCompound) {
        NbtHelper.writeLongSet(nbtCompound, "macro_ids", getMacroIds());
        macro.forEach((id, params) -> {
            NbtCompound macroStruct = new NbtCompound();
            macroStruct.putString("name", params.name);
            macroStruct.putIntArray("icon", params.icon);
            macroStruct.put("pattern", patternSerializer.makeCompound(params.pattern));
            nbtCompound.put("macro_" + id, macroStruct);
        });
        return nbtCompound;
    }

    public static MacroRunesPersistentState fromNbt(NbtCompound nbtCompound) {
        MacroRunesPersistentState state = new MacroRunesPersistentState();
        for (long id : NbtHelper.readLongSet(nbtCompound, "macro_ids")) {
            NbtCompound macroStruct = nbtCompound.getCompound("macro_" + id);
            String name = macroStruct.getString("name");
            int[] icon = macroStruct.getIntArray("icon");
            SpellPattern pattern = patternSerializer.makeObject(macroStruct.getCompound("pattern"));
            state.macro.put(id, new MacroParams(name, icon, pattern));
        }
        return state;
    }

    public record MacroParams(String name, int[] icon, SpellPattern pattern){}
}
