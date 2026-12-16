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

package net.fabricmc.fabric.mixin.command.client;

import org.objectweb.asm.*;

public class ClientPacketListenerImplMixin extends ClassVisitor implements Opcodes {
    protected ClientPacketListenerImplMixin(ClassVisitor classVisitor) {
        super(ASM9, classVisitor);
    }

    public static byte[] transform(byte[] classfileBuffer) {
        ClassReader reader = new ClassReader(classfileBuffer);
        ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_FRAMES);
        ClientPacketListenerImplMixin transformer = new ClientPacketListenerImplMixin(writer);
        reader.accept(transformer, 0);
        return writer.toByteArray();
    }

    @Override
    public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
        MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
        if (name.equals("handleCommands") && descriptor.equals("(Lnet/minecraft/network/protocol/game/ClientboundCommandsPacket;)V")) {
            return new MethodVisitor(ASM9, mv) {
                boolean injectedPacketSet = false;

                @Override
                public void visitMethodInsn(int opcode, String owner, String methodName, String descriptorStr, boolean isInterface) {
                    super.visitMethodInsn(opcode, owner, methodName, descriptorStr, isInterface);
                    /*f (!injectedPacketSet && methodName.equals("ensureRunningOnSameThread")) {
                        mv.visitVarInsn(ALOAD, 0);
                        mv.visitVarInsn(ALOAD, 1);
                        mv.visitFieldInsn(PUTFIELD, "net/minecraft/client/multiplayer/ClientPacketListener", "lastReceivedCommandsPacket", "Lnet/minecraft/network/protocol/game/ClientboundCommandsPacket;");
                        injectedPacketSet = true;
                    }*/
                }

                @Override
                public void visitInsn(int opcode) {
                    if (opcode == RETURN) {
                        mv.visitVarInsn(ALOAD, 0);
                        //this tries to fetch the dispatcher, add the suggestion box call :/
                        mv.visitFieldInsn(GETFIELD, "net/minecraft/client/multiplayer/ClientCommonPacketListenerImpl", "commandSuggestions", "Lnet/minecraft/commands/SuggestionBox;");
                        mv.visitFieldInsn(GETFIELD, "net/minecraft/commands/SuggestionBox", "dispatcher", "Lcom/mojang/brigadier/CommandDispatcher;");
                        mv.visitVarInsn(ALOAD, 0);
                        mv.visitTypeInsn(CHECKCAST, "net/minecraft/client/multiplayer/ClientPacketListener");
                        mv.visitFieldInsn(GETFIELD, "net/minecraft/client/multiplayer/ClientPacketListener", "suggestionsProvider", "Lnet/minecraft/client/multiplayer/ClientSuggestionContext;");
                        mv.visitTypeInsn(CHECKCAST, "net/fabricmc/fabric/api/client/command/v2/FabricClientCommandSource");
                        mv.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/impl/command/client/ClientCommandInternals", "addCommands", "(Lcom/mojang/brigadier/CommandDispatcher;Lnet/fabricmc/fabric/api/client/command/v2/FabricClientCommandSource;)V", false);
                    }
                    super.visitInsn(opcode);
                }
            };
        }
        return mv;
    }
}
