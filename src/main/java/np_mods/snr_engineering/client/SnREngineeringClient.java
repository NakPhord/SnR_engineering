package np_mods.snr_engineering.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import np_mods.snr_engineering.client.gui.GridScreen;
import np_mods.snr_engineering.util.rune.RuneTable;
import org.lwjgl.glfw.GLFW;

public class SnREngineeringClient implements ClientModInitializer {

    private static KeyBinding keyBinding;

    private static GridScreen gridScreen;

    @Override
    public void onInitializeClient() {
        new RuneTable();

        keyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "controls.open_spell_grid",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_R,
                "SnR Engineering"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (keyBinding.wasPressed()) {
                client.setScreen(new GridScreen());
            }
        });
    }
}
