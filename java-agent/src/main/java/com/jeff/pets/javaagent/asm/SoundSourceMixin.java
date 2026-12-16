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

package com.jeff.pets.javaagent.asm;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.*;

public class SoundSourceMixin {
    public static byte[] transform(byte[] basicclass) {
        ClassReader reader = new ClassReader(basicclass);
        ClassNode classNode = new ClassNode();
        reader.accept(classNode, 0);
        classNode.fields.add(new FieldNode(
                Opcodes.ACC_STATIC | Opcodes.ACC_PUBLIC | Opcodes.ACC_ENUM | Opcodes.ACC_FINAL,
                "PETS",
                "Lnet/minecraft/sounds/SoundSource;",
                null,
                null
        ));

        for (MethodNode method : classNode.methods) {
            if (method.name.equals("$values")) {
                AbstractInsnNode target = null;
                IntInsnNode biPushNode = null;
                for (AbstractInsnNode node : method.instructions) {
                    if (node.getOpcode() == Opcodes.GETSTATIC && node instanceof FieldInsnNode fieldInsnNode) {
                        if (fieldInsnNode.name.equals("UI")) {
                            target = fieldInsnNode;
                        }
                    }
                    if (node instanceof IntInsnNode intNode && intNode.getOpcode() == Opcodes.BIPUSH && intNode.operand == 11) {
                        biPushNode = intNode;
                    }
                }
                if (target != null && biPushNode != null) {
                    biPushNode.operand = 12;
                    AbstractInsnNode node = target.getNext().getNext();
                    method.instructions.insertBefore(node, new InsnNode(
                            Opcodes.DUP
                    ));
                    method.instructions.insertBefore(node, new IntInsnNode(
                            Opcodes.BIPUSH,
                            11
                    ));

                    method.instructions.insertBefore(node, new FieldInsnNode(
                            Opcodes.GETSTATIC,
                            "net/minecraft/sounds/SoundSource",
                            "PETS",
                            "Lnet/minecraft/sounds/SoundSource;"
                    ));

                    method.instructions.insertBefore(node, new InsnNode(
                            Opcodes.AASTORE
                    ));
                }
            }
            if (method.name.equals("<clinit>")) {
                AbstractInsnNode target = null;
                for (AbstractInsnNode node : method.instructions) {
                    if (node.getOpcode() == Opcodes.PUTSTATIC && node instanceof FieldInsnNode methodInsnNode) {
                        if (methodInsnNode.name.equals("UI")) {
                            target = methodInsnNode;
                            break;
                        }
                    }
                }

                if (target != null) {

                    method.instructions.insertBefore(target, new TypeInsnNode(
                            Opcodes.NEW,
                            "net/minecraft/sounds/SoundSource"
                    ));
                    method.instructions.insertBefore(target, new InsnNode(
                            Opcodes.DUP
                    ));
                    method.instructions.insertBefore(target, new LdcInsnNode(
                            "PETS"
                    ));

                    method.instructions.insertBefore(target, new IntInsnNode(
                            Opcodes.BIPUSH,
                            11
                    ));

                    method.instructions.insertBefore(target, new LdcInsnNode("pets"));

                    method.instructions.insertBefore(
                            target,
                            new MethodInsnNode(
                                    Opcodes.INVOKESPECIAL,
                                    "net/minecraft/sounds/SoundSource",
                                    "<init>",
                                    "(Ljava/lang/String;ILjava/lang/String;)V"
                            )
                    );

                    method.instructions.insertBefore(target, new FieldInsnNode(
                            Opcodes.PUTSTATIC,
                            "net/minecraft/sounds/SoundSource",
                            "PETS",
                            "Lnet/minecraft/sounds/SoundSource;"
                    ));
                }
            }
        }
        ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
        classNode.accept(writer);
        return writer.toByteArray();
    }
}
