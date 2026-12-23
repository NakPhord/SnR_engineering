package np_mods.snr_engineering.command;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.Identifier;
import np_mods.snr_engineering.registry.internal.RuneTypes;

import java.util.concurrent.CompletableFuture;

public class RuneSuggestionProvider implements SuggestionProvider<ServerCommandSource> {
    @Override
    public CompletableFuture<Suggestions> getSuggestions(CommandContext<ServerCommandSource> context, SuggestionsBuilder builder) {

        for (Identifier rune : RuneTypes.getAllRunes()) {
            builder.suggest(rune.toString());
        }

        return builder.buildFuture();
    }
}
