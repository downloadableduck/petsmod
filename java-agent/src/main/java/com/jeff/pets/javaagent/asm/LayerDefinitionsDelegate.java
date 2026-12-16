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

import com.google.common.collect.ImmutableMap;
import com.jeff.pets.client.PetsClientInitializer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;

public class LayerDefinitionsDelegate {

    private static volatile boolean initialized = false;

    public static ImmutableMap.Builder<ModelLayerLocation, LayerDefinition> populateBuilder(
            ImmutableMap.Builder<ModelLayerLocation, LayerDefinition> builder) {

        if (!initialized) {
            try {
                PetsClientInitializer.registerModelLayers(((location, layerDefinition) -> builder.put(location, layerDefinition.getLayerDefinition())));
            } catch (Throwable t) {
                t.printStackTrace();
            }
            initialized = true;
        }

        ModelLayersAccessor.CUSTOM_PROVIDERS.forEach((location, provider) -> {
            if (location == null || provider == null) return;

            try {
                LayerDefinition definition = provider.getLayerDefinition();
                if (definition != null) {
                    builder.put(location, definition);
                } else {
                    builder.put(location, createFallback());
                }
            } catch (Throwable t) {
                t.printStackTrace();
                builder.put(location, createFallback());
            }
        });

        return builder;
    }

    private static LayerDefinition createFallback() {
        return LayerDefinition.create(new MeshDefinition(), 16, 16);
    }
}