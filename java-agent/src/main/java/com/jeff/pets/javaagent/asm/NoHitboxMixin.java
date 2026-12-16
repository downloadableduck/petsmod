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

public class NoHitboxMixin {
    public static byte[] transform(byte[] basicClass) {
        ClassReader reader = new ClassReader(basicClass);
        ClassNode classNode = new ClassNode();
        reader.accept(classNode, 0);

        for (MethodNode method : classNode.methods) {
            if ("showHitboxes".equals(method.name)) {
                InsnList isn = new InsnList();
                LabelNode node = new LabelNode();
                isn.add(new FieldInsnNode(
                        Opcodes.GETSTATIC,
                        "com/jeff/pets/client/Central",
                        "CONFIG",
                        "Lcom/jeff/pets/client/PetsConfig;"

                ));

                isn.add(new FieldInsnNode(
                        Opcodes.GETFIELD,
                        "com/jeff/pets/client/PetsConfig",
                        "renderPetHitbox",
                        "Z"
                ));

                isn.add(new JumpInsnNode(Opcodes.IFNE, node));
                isn.add(new VarInsnNode(Opcodes.ALOAD, 1));
                isn.add(new TypeInsnNode(Opcodes.INSTANCEOF, "com/jeff/pets/mob/AbstractPet"));
                isn.add(new JumpInsnNode(Opcodes.IFEQ, node));
                isn.add(new InsnNode(Opcodes.RETURN));
                isn.add(node);
                method.instructions.insert(isn);
            }
        }
        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS | ClassWriter.COMPUTE_FRAMES);
        classNode.accept(writer);
        return writer.toByteArray();
    }
}
