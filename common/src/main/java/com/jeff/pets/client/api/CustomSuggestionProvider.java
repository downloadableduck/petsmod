package com.jeff.pets.client.api;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.multiplayer.ClientSuggestionContext;
import net.minecraft.commands.suggestions.SerializableCustomSuggestion;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.network.codec.StreamCodec;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class CustomSuggestionProvider implements SerializableCustomSuggestion {

    private final List<String> values;
    private final CommandRunner runner;

    private CustomSuggestionProvider(List<String> values, CommandRunner runner) { this.values = values; this.runner = runner; }

    public static CustomSuggestionProvider suggest(List<String> values) {
        return new CustomSuggestionProvider(values, null);
    }

    public static CustomSuggestionProvider custom(CommandRunner runner) {
        return new CustomSuggestionProvider(List.of(), runner);
    }

    public SuggestionProvider<ClientSuggestionContext> toSuggestionProvider() {
        return new BrigadierWrapper<>(this);
    }

    @Override
    public @NonNull CompletableFuture<Suggestions> generate(CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) throws CommandSyntaxException {
        if (this.runner != null) {
            return this.runner.run(builder);
        }
        return SuggestionContext.suggest(this.values, builder);
    }

    @Override
    public Type<? extends SerializableCustomSuggestion> type() {
        return new Type<SerializableCustomSuggestion>(MapCodec.unit(this), StreamCodec.unit(this));
    }
}
