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

package net.fabricmc.fabric.api.client.command.v2;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.fabricmc.fabric.impl.command.client.ClientCommandInternals;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import org.jspecify.annotations.Nullable;

/**
 * Manages client-sided commands and provides some related helper methods.
 *
 * <p>Client-sided commands are fully executed on the client,
 * so players can use them in both singleplayer and multiplayer.
 *
 * <p>Registrations can be done in handlers for {@link ClientCommandRegistrationCallback#EVENT}
 * (See example below.)
 *
 * <p>The commands are run on the client game thread by default.
 * Avoid doing any heavy calculations here as that can freeze the game's rendering.
 * For example, you can move heavy code to another thread.
 *
 * <p>This class also has alternatives to the server-side helper methods in
 * {@link net.minecraft.commands.Commands}:
 * {@link #literal(String)} and {@link #argument(String, ArgumentType)}.
 *
 * <p>The precedence rules of client-sided and server-sided commands with the same name
 * are an implementation detail that is not guaranteed to remain the same in future versions.
 * The aim is to make commands from the server take precedence over client-sided commands
 * in a future version of this API.
 *
 * <p>Commands that may perform destructive or privileged operations should generally
 * require {@link FabricClientCommandSource#attended()} so they only run when explicitly
 * entered by the user, and not when triggered from a server-provided text component.
 *
 * <h2>Example command</h2>
 * <pre>
 * {@code
 * ClientCommandRegistrationCallback.EVENT.register((dispatcher, buildContext) -> {
 * 		dispatcher.register(
 * 			ClientCommands.literal("hello").executes(context -> {
 * 				context.getSource().sendFeedback(Component.literal("Hello, world!"));
 * 				return 0;
 *            })
 * 		);
 * });
 * }
 * </pre>
 */
public final class ClientCommands {
    private ClientCommands() {
    }

    /**
     * Gets the active command dispatcher that handles client command registration and execution.
     *
     * <p>May be null when not connected to a server (dedicated or integrated).</p>
     *
     * @return active dispatcher if present
     */
    public static @Nullable CommandDispatcher<FabricClientCommandSource> getActiveDispatcher() {
        return ClientCommandInternals.getActiveDispatcher();
    }

    /**
     * Refresh the command completions. This is helpful when a condition as defined using {@link LiteralArgumentBuilder#requires}
     * changes for a client command. The method uses the last received {@code minecraft:commands}
     * packet and calls its handler. This triggers the client command's condition to be reevaluated.
     *
     * @throws IllegalStateException if not connected to a server (dedicated or integrated) or no
     *                               {@code minecraft:commands} packet has been received yet
     */
    public static void refreshCommandCompletions() {
        ClientPacketListener packetListener = Minecraft.getInstance().getConnection();

        if (packetListener == null) {
            throw new IllegalStateException("Not connected to a server (dedicated or integrated)!");
        }

        ClientboundCommandsPacket lastReceivedCommandsPacket = ((ClientCommandInternals.LastReceivedCommandsPacketAccessor) packetListener).fabric_api$getLastReceivedCommandsPacket();

        if (lastReceivedCommandsPacket == null) {
            throw new IllegalStateException("Not yet received a 'minecraft:commands' packet!");
        }

        packetListener.handleCommands(lastReceivedCommandsPacket);
    }

    /**
     * Creates a literal argument builder.
     *
     * @param name the literal name
     * @return the created argument builder
     */
    public static LiteralArgumentBuilder<FabricClientCommandSource> literal(String name) {
        return LiteralArgumentBuilder.literal(name);
    }

    /**
     * Creates a required argument builder.
     *
     * @param name the name of the argument
     * @param type the type of the argument
     * @param <T>  the type of the parsed argument value
     * @return the created argument builder
     */
    public static <T> RequiredArgumentBuilder<FabricClientCommandSource, T> argument(String name, ArgumentType<T> type) {
        return RequiredArgumentBuilder.argument(name, type);
    }
}
