package np_mods.snr_engineering;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.MinecraftServer;
import np_mods.snr_engineering.data.persistent_state.PassiveSpellsProcessorPersistentState;
import np_mods.snr_engineering.data.persistent_state.SpellProcessorsPersistentState;
import np_mods.snr_engineering.handler.TickingTaskHandler;
import np_mods.snr_engineering.registry.ModCommands;
import np_mods.snr_engineering.data.persistent_state.MacroRunesPersistentState;
import np_mods.snr_engineering.handler.PlayerTickHandler;
import np_mods.snr_engineering.network.C2S.*;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.registry.*;
import np_mods.snr_engineering.spell.processing.SpellProcessor;

public class SnREngineering implements ModInitializer {

    public static final String MOD_ID = "snr_engineering";

    public static MinecraftServer SERVER_INSTANCE;

    @Override
    public void onInitialize() {
        ModAttributes.initialize();
        ModItems.initialize();
        ModBlocks.initialize();
        ModCommands.initialize();
        ModLootTables.initialize();
        ModTrades.initialize();
        CardinalComponents.initialize();
        new ModPaintings();
        registerC2SPackets();

        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            SERVER_INSTANCE = server;
            MacroRunesPersistentState.registerRunes(server);
            SpellProcessorsPersistentState.get(server).load();
            PassiveSpellsProcessorPersistentState.get(server).load();
        });

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) ->
            MacroRunesPersistentState.syncRunesToClient(server, handler.player)
        );

        TickingTaskHandler.register();
        ServerTickEvents.START_SERVER_TICK.register(new PlayerTickHandler());

        ServerLifecycleEvents.SERVER_STOPPING.register(server -> {
            SpellProcessorsPersistentState.get(server).save(TickingTaskHandler.getTasks(SpellProcessor.class));
            PassiveSpellsProcessorPersistentState.get(server).save();
            TickingTaskHandler.clear();
        });

        ServerLifecycleEvents.SERVER_STOPPED.register(server -> SERVER_INSTANCE = null);
    }

    public static void registerC2SPackets() {
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.ITEM_SYNC, ItemSyncC2SPacket::receive);
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.SAVE_MACRO, SaveMacroRuneC2SPacket::receive);
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.OPEN_MACRO_RUNE, OpenMacroRuneC2SPacket::receive);
    }
}
