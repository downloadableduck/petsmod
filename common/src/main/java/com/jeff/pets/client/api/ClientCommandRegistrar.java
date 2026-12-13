package com.jeff.pets.client.api;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.client.multiplayer.ClientSuggestionContext;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.suggestions.CustomSuggestion;

@FunctionalInterface
public interface ClientCommandRegistrar {
    CommandDispatcher<ClientSuggestionContext> getDispatcher();
}
