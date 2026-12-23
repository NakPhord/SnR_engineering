package np_mods.snr_engineering.data.persistent_state;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.PersistentState;
import np_mods.snr_engineering.handler.TickingTaskHandler;
import np_mods.snr_engineering.spell.processing.PassiveSpellsProcessor;
import np_mods.snr_engineering.spell.serializer.PassiveSpellsProcessorSerializer;

public class PassiveSpellsProcessorPersistentState extends PersistentState {
    private static final PassiveSpellsProcessorSerializer passiveSpellsSerializer = new PassiveSpellsProcessorSerializer();

    protected static PassiveSpellsProcessor processor = new PassiveSpellsProcessor();

    public static PassiveSpellsProcessorPersistentState get(MinecraftServer server) {
        return server.getOverworld().getPersistentStateManager().getOrCreate(PassiveSpellsProcessorPersistentState::fromNbt, PassiveSpellsProcessorPersistentState::new, "passive_spell_processor");
    }

    public void save() {
        markDirty();
    }

    public void load() {
        TickingTaskHandler.addTask(processor);
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt) {
        nbt.put("processor", passiveSpellsSerializer.makeCompound(processor));
        return nbt;
    }

    private static PassiveSpellsProcessorPersistentState fromNbt(NbtCompound nbt) {
        PassiveSpellsProcessorPersistentState state = new PassiveSpellsProcessorPersistentState();
        if (nbt.contains("passive_spell_processor")) {
            processor = passiveSpellsSerializer.makeObject(nbt.getCompound("passive_spell_processor"));
        }
        return state;
    }

    public static PassiveSpellsProcessor getProcessor() {
        return processor;
    }
}
