package np_mods.snr_engineering;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import np_mods.snr_engineering.command.ModCommands;
import np_mods.snr_engineering.handler.PassiveSpellHandler;
import np_mods.snr_engineering.handler.SpellHandler;
import np_mods.snr_engineering.handler.PlayerTickHandler;
import np_mods.snr_engineering.network.C2S.*;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.registry.*;
import np_mods.snr_engineering.spell.pattern.rune.Runes;
import np_mods.snr_engineering.util.MacroUtils;

public class SnREngineering implements ModInitializer {

    public static final String MOD_ID = "snr_engineering";

    public static final SpellHandler SPELL_HANDLER = new SpellHandler();
    public static final PassiveSpellHandler PASSIVE_SPELL_HANDLER = new PassiveSpellHandler();

    @Override
    public void onInitialize() {
        new Runes();
        for (long id : MacroUtils.getAllIds()) {
            MacroUtils.MacroParameters parameters = MacroUtils.loadFromFile(id);
            Runes.registryMacroRune(id, parameters.name(), parameters.pattern());
        }
        ModAttributes.initialize();
        ModItems.initialize();
        ModBlocks.initialize();
        ModCommands.initialize();
        CardinalComponents.initialize();
        new ModPaintings();
        registerC2SPackets();

        ServerTickEvents.START_SERVER_TICK.register(new PlayerTickHandler());
        ServerTickEvents.START_SERVER_TICK.register(SPELL_HANDLER);
        ServerTickEvents.START_SERVER_TICK.register(PASSIVE_SPELL_HANDLER);
    }

    public static void registerC2SPackets() {
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.ITEM_SYNC, ItemSyncC2SPacket::receive);
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.SYNC_MACRO, SyncMacroRunesC2SPacket::receive);
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.REGISTRY_MACRO, RegistryMacroRuneC2SPacket::receive);
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.SAVE_MACRO, SaveMacroRuneC2SPacket::receive);
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.OPEN_MACRO_RUNE, OpenMacroRuneC2SPacket::receive);
    }
}
