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

import com.jeff.pets.client.PetsClientInitializer;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import sun.misc.Unsafe;

import java.lang.reflect.Field;

public class KeyMappingDelegate {
    public static void createKeyBinding() {
        PetsClientInitializer.createKeyBinding((keyMapping -> {
            try {
                Field f = Unsafe.class.getDeclaredField("theUnsafe");
                f.setAccessible(true);
                Unsafe unsafe = (Unsafe) f.get(null);
                Options instance = Minecraft.getInstance().options;
                Field keyMappingsField = Options.class.getDeclaredField("keyMappings");
                long offset = unsafe.objectFieldOffset(keyMappingsField);
                KeyMapping[] currentMappings = (KeyMapping[]) unsafe.getObject(instance, offset);
                KeyMapping[] newMappings = new KeyMapping[currentMappings.length + 1];

                System.arraycopy(currentMappings, 0, newMappings, 0, currentMappings.length);
                newMappings[currentMappings.length] = keyMapping;
                unsafe.putObject(instance, offset, newMappings);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            return keyMapping;
        }));
    }
}
