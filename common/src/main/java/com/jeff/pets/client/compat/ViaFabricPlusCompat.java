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

package com.jeff.pets.client.compat;

import com.jeff.pets.client.Central;

import java.lang.reflect.Method;

public class ViaFabricPlusCompat {
    public static boolean isViaFabricPlusPresent() {
        return Central.get().modsInstalled.contains("viafabricplus");
    }

    public static boolean shouldUpdateThingy() {
        if (!isViaFabricPlusPresent()) {
            return false;
        }
        try {
            Class<?> viaFabricPlus = Class.forName("com.viaversion.viafabricplus.ViaFabricPlusImpl");
            Object instance = viaFabricPlus.getField("INSTANCE").get(null);
            Object protocolVersion = viaFabricPlus.getMethod("getTargetVersion").invoke(instance);
            if (instance != null) {
                try {
                    Method getVersionMethod = protocolVersion.getClass().getMethod("getVersion");

                    if ((Integer) getVersionMethod.invoke(protocolVersion) == 47 || (Integer) getVersionMethod.invoke(protocolVersion) == 4) {
                        return true;
                    }
                } catch (Exception ignored) {
                }
            }

        } catch (Exception ignored) {
        }
        return false;
    }
}
