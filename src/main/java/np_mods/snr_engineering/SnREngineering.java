package np_mods.snr_engineering;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import np_mods.snr_engineering.command.ModCommands;
import np_mods.snr_engineering.event.SpellTaskHandler;
import np_mods.snr_engineering.event.PlayerTickHandler;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.network.C2S.ItemSyncC2SPacket;
import np_mods.snr_engineering.network.C2S.ManaC2SPacket;
import np_mods.snr_engineering.registry.ModAttributes;
import np_mods.snr_engineering.registry.ModBlocks;
import np_mods.snr_engineering.registry.ModItems;
import np_mods.snr_engineering.util.rune.Runes;

public class SnREngineering implements ModInitializer {

    public static final String MOD_ID = "snr_engineering";

    public static final SpellTaskHandler TASK_HANDLER = new SpellTaskHandler();

    @Override
    public void onInitialize() {
        new Runes();
        new ModAttributes();
        ModAttributes.initialize();
        ModItems.initialize();
        ModBlocks.initialize();
        ModCommands.initialize();
        registerC2SPackets();

        ServerTickEvents.START_SERVER_TICK.register(new PlayerTickHandler());
        ServerTickEvents.START_SERVER_TICK.register(TASK_HANDLER);
    }

    public static void registerC2SPackets() {
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.MANA_CHANGE_ID, ManaC2SPacket::receive);
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.ITEM_SYNC_ID, ItemSyncC2SPacket::receive);
    }
}
