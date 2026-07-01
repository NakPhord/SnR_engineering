package np_mods.snr_engineering.data.persistent_state;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.PersistentState;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.spell.pattern.PatternUtils;
import np_mods.snr_engineering.spell.pattern.SpellPattern;
import np_mods.snr_engineering.spell.pattern.rune.Runes;
import np_mods.snr_engineering.util.nbt.NbtHelper;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class MacroRunesPersistentState extends PersistentState {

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
        Runes.registryMacroRune(id, params.name(), params.pattern());
        syncRuneToAllClients(server, id);
    }
    public static void registerRunes(MinecraftServer server) {
        get(server).macro.forEach((id, param) ->
            Runes.registryMacroRune(id, param.name, param.pattern)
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
        buf.writeNbt(PatternUtils.getNbtFromPattern(params.pattern));
        buf.writeIntArray(params.icon);
        ServerPlayNetworking.send(player, ModPackets.SYNC_MACRO, buf);
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbtCompound) {
        NbtHelper helper = new NbtHelper(nbtCompound, "macro_ids", NbtHelper.Mode.WRITE);
        helper.writeLongSet(getMacroIds());
        helper.save();
        macro.forEach((id, params) -> {
            nbtCompound.putString("macro_" + id + "_name", params.name);
            nbtCompound.putIntArray("macro_" + id + "_icon", params.icon);
            nbtCompound.put("macro_" + id + "_pattern", PatternUtils.getNbtFromPattern(params.pattern));
        });
        return nbtCompound;
    }
    public static MacroRunesPersistentState fromNbt(NbtCompound nbtCompound) {
        MacroRunesPersistentState state = new MacroRunesPersistentState();
        NbtHelper helper = new NbtHelper(nbtCompound, "macro_ids", NbtHelper.Mode.READ);
        for (long id : helper.readLongSet()) {
            String name = nbtCompound.getString("macro_" + id + "_name");
            int[] icon = nbtCompound.getIntArray("macro_" + id + "_icon");
            SpellPattern pattern = PatternUtils.getSpellPatternFromNBT(nbtCompound.getCompound("macro_" + id + "_pattern"));
            state.macro.put(id, new MacroParams(name, icon, pattern));
        }
        return state;
    }

    public record MacroParams(String name, int[] icon, SpellPattern pattern){}
}
