package com.jeff.pets.client.api;

import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;

import java.util.concurrent.CompletableFuture;

public interface CommandRunner {
    CompletableFuture<Suggestions> run(SuggestionsBuilder builder);
}
