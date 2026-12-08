package com.jeff.pets.client.mixin;

import com.jeff.pets.client.Central;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.tree.CommandNode;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.commands.SuggestionBox;
import net.minecraft.commands.suggestions.CustomSuggestion;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientCommonPacketListenerImpl.class)
public abstract class ClientPacketListenerMixin {

    @Shadow
    public abstract SuggestionBox commandSuggestions();

    @Inject(at = @At(value = "RETURN"), method = "handleCommands")
    private void pets$onHandleCommandSuggestions(ClientboundCommandsPacket packet, CallbackInfo ci) {
        CommandDispatcher<?> serverDispatcher = this.commandSuggestions().dispatcher;
        CommandNode clientPetNode = Central.dispatcher.getRoot().getChild("pet");
        if (clientPetNode != null) {
            serverDispatcher.getRoot().getChildren().removeIf(node -> node.getName().equals("pet"));
            serverDispatcher.getRoot().addChild(clientPetNode);
        }
    }
}
