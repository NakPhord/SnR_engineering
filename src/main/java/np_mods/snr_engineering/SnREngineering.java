package np_mods.snr_engineering;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import np_mods.snr_engineering.registry.ModCommands;
import np_mods.snr_engineering.data.persistent_state.MacroRunesPersistentState;
import np_mods.snr_engineering.handler.PassiveSpellHandler;
import np_mods.snr_engineering.handler.SpellHandler;
import np_mods.snr_engineering.handler.PlayerTickHandler;
import np_mods.snr_engineering.network.C2S.*;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.registry.*;
import np_mods.snr_engineering.spell.pattern.rune.Runes;

public class SnREngineering implements ModInitializer {

    public static final String MOD_ID = "snr_engineering";

    public static final SpellHandler SPELL_HANDLER = new SpellHandler();
    public static final PassiveSpellHandler PASSIVE_SPELL_HANDLER = new PassiveSpellHandler();

    @Override
    public void onInitialize() {
        new Runes();
        ModAttributes.initialize();
        ModItems.initialize();
        ModBlocks.initialize();
        ModCommands.initialize();
        ModLootTables.initialize();
        ModTrades.initialize();
        CardinalComponents.initialize();
        new ModPaintings();
        registerC2SPackets();

        ServerLifecycleEvents.SERVER_STARTED.register(MacroRunesPersistentState::registerRunes);
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) ->
            MacroRunesPersistentState.syncRunesToClient(server, handler.player)
        );

        ServerTickEvents.START_SERVER_TICK.register(new PlayerTickHandler());
        ServerTickEvents.START_SERVER_TICK.register(SPELL_HANDLER);
        ServerTickEvents.START_SERVER_TICK.register(PASSIVE_SPELL_HANDLER);
    }

    public static void registerC2SPackets() {
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.ITEM_SYNC, ItemSyncC2SPacket::receive);
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.SAVE_MACRO, SaveMacroRuneC2SPacket::receive);
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.OPEN_MACRO_RUNE, OpenMacroRuneC2SPacket::receive);
    }
}
