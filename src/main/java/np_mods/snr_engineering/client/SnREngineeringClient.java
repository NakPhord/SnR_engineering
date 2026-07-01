package np_mods.snr_engineering.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.option.StickyKeyBinding;
import np_mods.snr_engineering.SnREngineering;
import np_mods.snr_engineering.client.gui.rune_edit.widget.BooleanParameterWidget;
import np_mods.snr_engineering.client.gui.rune_edit.widget.NumberParameterWidget;
import np_mods.snr_engineering.client.gui.rune_edit.widget.ParameterWidget;
import np_mods.snr_engineering.client.hud.ModHud;
import np_mods.snr_engineering.network.ModPackets;
import np_mods.snr_engineering.network.S2C.*;
import np_mods.snr_engineering.spell.component.parameter.cases.BooleanParameter;
import np_mods.snr_engineering.spell.component.parameter.cases.NumberParameter;
import org.lwjgl.glfw.GLFW;

public class SnREngineeringClient implements ClientModInitializer {

    private static StickyKeyBinding switchManaBarMode;

    @Override
    public void onInitializeClient() {
        registerS2CPackets();
        registerParamsWidgets();
        registerKeyBindings();
    }

    private static void registerS2CPackets() {
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.SYNC_MACRO, SyncMacroRuneS2CPacket::receive);
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.OPEN_PATTERN_EDIT_SCREEN, OpenPatternEditScreenS2CPacket::receive);
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.OPEN_MACRO_EDIT_SCREEN, OpenMacroEditScreenS2CPacket::receive);
    }

    private static void registerParamsWidgets() {
        ParameterWidget.registryWidget(BooleanParameter.class, BooleanParameterWidget.class);
        ParameterWidget.registryWidget(NumberParameter.class, NumberParameterWidget.class);
    }

    private static void registerKeyBindings() {
        switchManaBarMode = (StickyKeyBinding) KeyBindingHelper.registerKeyBinding(new StickyKeyBinding(
                "key." + SnREngineering.MOD_ID + ".switch_mana_bar_mode",
                GLFW.GLFW_KEY_P,
                "category." + SnREngineering.MOD_ID,
                () -> true
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client ->
            ModHud.setShowManaAmount(switchManaBarMode.isPressed())
        );
    }
}
