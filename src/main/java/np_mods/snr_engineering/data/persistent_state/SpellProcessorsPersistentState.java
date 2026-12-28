package np_mods.snr_engineering.data.persistent_state;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.PersistentState;
import np_mods.snr_engineering.handler.TickingTaskHandler;
import np_mods.snr_engineering.spell.processing.SpellProcessor;
import np_mods.snr_engineering.spell.processing.SpellProcessorSerializer;

import java.util.List;

public class SpellProcessorsPersistentState extends PersistentState {
    private static final SpellProcessorSerializer spellProcessorSerializer = new SpellProcessorSerializer();

    private NbtList processors = new NbtList();

    public static SpellProcessorsPersistentState get(MinecraftServer server) {
        return server.getOverworld().getPersistentStateManager().getOrCreate(SpellProcessorsPersistentState::fromNbt, SpellProcessorsPersistentState::new, "spell_processors");
    }

    public void save(List<SpellProcessor> processors) {
        this.processors.clear();
        processors.forEach(p -> this.processors.add(spellProcessorSerializer.makeCompound(p)));
        markDirty();
    }

    public void load() {
        for (NbtElement elem : processors) {
            TickingTaskHandler.addTask(spellProcessorSerializer.makeObject((NbtCompound) elem));
        }
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt) {
        nbt.put("processors", processors);
        return nbt;
    }

    private static SpellProcessorsPersistentState fromNbt(NbtCompound nbt) {
        SpellProcessorsPersistentState state = new SpellProcessorsPersistentState();
        state.processors = nbt.getList("processors", NbtElement.COMPOUND_TYPE);
        return state;
    }
}
