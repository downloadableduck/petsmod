package com.jeff.pets.javaagent.asm;

import com.jeff.pets.client.Central;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.tree.CommandNode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.commands.CommandBox;
import net.minecraft.commands.SuggestionBox;
import net.minecraft.commands.suggestions.SuggestionContext;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import java.lang.reflect.Field;

public class ClientCommonPacketListenerImplMixin {
    public static byte[] transform(byte[] basicClass) {
        ClassNode node = new ClassNode();
        ClassReader reader = new ClassReader(basicClass);
        reader.accept(node, 0);
        for (MethodNode method : node.methods) {
            if (method.name.equals("handleCommands")) {
                for (AbstractInsnNode instruction : method.instructions) {
                    if (instruction.getOpcode() == Opcodes.RETURN) {
                        method.instructions.insertBefore(instruction, new MethodInsnNode(
                                Opcodes.INVOKESTATIC,
                                "com/jeff/pets/javaagent/asm/ClientCommonPacketListenerImplMixin",
                                "handleCommands",
                                "()V",
                                false
                        ));
                    }
                }
            }
        }
        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS | ClassWriter.COMPUTE_FRAMES);
        node.accept(writer);
        return writer.toByteArray();
    }

    public static void handleCommands() {
        SuggestionBox suggestionBox = Minecraft.getInstance().getConnection().commandSuggestions();
        try {
            Field field = CommandBox.class.getDeclaredField("dispatcher");
            field.setAccessible(true);
            CommandDispatcher<?> serverDispatcher = (CommandDispatcher<?>) field.get(suggestionBox);
            CommandNode clientPetNode = Central.dispatcher.getRoot().getChild("pet");
            if (clientPetNode != null) {
                serverDispatcher.getRoot().getChildren().removeIf(node -> node.getName().equals("pet"));
                serverDispatcher.getRoot().addChild(clientPetNode);
            }
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
