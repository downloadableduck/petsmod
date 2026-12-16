/*
 * MIT License
 *
 * Copyright (c) 2026 downloadableduck
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the "Software"), to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */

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
import java.util.concurrent.CompletableFuture;

public class CustomSuggestionProvider implements SerializableCustomSuggestion {

    private final List<String> values;
    private final CommandRunner runner;

    private CustomSuggestionProvider(List<String> values, CommandRunner runner) {
        this.values = values;
        this.runner = runner;
    }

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
