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

import com.jeff.pets.client.api.ModelLayerRegistrar;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ModelLayersAccessor {

    public static final Map<ModelLayerLocation, ModelLayerRegistrar.LayerDefinitionRegistrar> CUSTOM_PROVIDERS = new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    public static void registerModelLayer(ModelLayerLocation layer, ModelLayerRegistrar.LayerDefinitionRegistrar provider) {
        if (layer == null || provider == null) return;

        try {
            Field field = ModelLayers.class.getDeclaredField("ALL_MODELS");
            field.setAccessible(true);

            Set<ModelLayerLocation> currentSet = (Set<ModelLayerLocation>) field.get(null);

            if (currentSet != null) {
                synchronized (currentSet) {
                    Set<ModelLayerLocation> newSet = new HashSet<>(currentSet);
                    newSet.add(layer);

                    field.set(null, Collections.synchronizedSet(newSet));
                }
            }

            CUSTOM_PROVIDERS.put(layer, provider);

        } catch (Throwable t) {
            t.printStackTrace();
        }
    }
}