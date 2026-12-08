package com.jeff.pets.client.api;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.client.multiplayer.ClientSuggestionContext;

@FunctionalInterface
public interface ClientCommandRegistrar {
    CommandDispatcher<ClientSuggestionContext> getDispatcher();
}
