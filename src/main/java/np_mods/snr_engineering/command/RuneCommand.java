package np_mods.snr_engineering.command;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.command.argument.IdentifierArgumentType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.data.EntityDataSaver;
import np_mods.snr_engineering.data.OpenedRunesData;
import np_mods.snr_engineering.util.rune.Runes;

import java.util.HashSet;
import java.util.List;

public class RuneCommand {

    private final static RuneSuggestionProvider provider = new RuneSuggestionProvider();

    public static void initialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(CommandManager.literal("rune")
                        .requires(source -> source.hasPermissionLevel(1))
                        .then(CommandManager.literal("unlock")
                                .then(CommandManager.argument("id", IdentifierArgumentType.identifier())
                                        .suggests(provider)
                                        .executes(context -> {
                                            Identifier runeId = IdentifierArgumentType.getIdentifier(context, "id");
                                            unlockRune(context.getSource().getPlayer(), runeId);
                                            return 1;
                                        })
                                )
                        ).then(CommandManager.literal("unlockAll")
                                .executes(context -> {
                                    unlockAllRunes(context.getSource().getPlayer());
                                    return 1;
                                })
                        )
                        .then(CommandManager.literal("reset")
                                .executes(context -> {
                                    resetRune(context.getSource().getPlayer());
                                    return 1;
                                })
                        )
                ));
    }

    private static void unlockRune(ServerPlayerEntity player, Identifier runeId) {
        OpenedRunesData.unlockRunes((EntityDataSaver) player, new HashSet<>(List.of(runeId)));
    }

    private static void unlockAllRunes(ServerPlayerEntity player) {
        OpenedRunesData.unlockRunes((EntityDataSaver) player, new HashSet<>(Runes.getAllRunes()));
    }

    private static void resetRune(ServerPlayerEntity player) {
        OpenedRunesData.resetRunes((EntityDataSaver) player);
    }
}
