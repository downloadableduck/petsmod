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

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class EntityRenderDispatcherDelegate {

    public static final Map<EntityType<?>, EntityRenderer<?, ?>> CUSTOM_RENDERERS = new ConcurrentHashMap<>();
    public static final Map<String, EntityRenderer<?, ?>> CUSTOM_RENDERERS_BY_ID = new ConcurrentHashMap<>();

    public static Map<EntityType<?>, EntityRenderer<?, ?>> appendCustomRenderers(Map<EntityType<?>, EntityRenderer<?, ?>> vanillaMap) {
        Map<EntityType<?>, EntityRenderer<?, ?>> merged = new java.util.HashMap<>(vanillaMap);

        BuiltInRegistries.ENTITY_TYPE.forEach(type -> {
            Identifier id = BuiltInRegistries.ENTITY_TYPE.getKey(type);
            if (id != null && CUSTOM_RENDERERS_BY_ID.containsKey(id.toString())) {
                merged.put(type, CUSTOM_RENDERERS_BY_ID.get(id.toString()));
            }
        });

        return Map.copyOf(merged);
    }

    public static EntityRenderer<?, ?> getFallbackRenderer(EntityType<?> type) {
        return CUSTOM_RENDERERS.get(type);
    }

    public static void registerRenderer(Identifier id, EntityRenderer<?, ?> renderer) {
        CUSTOM_RENDERERS_BY_ID.put(id.toString(), renderer);
    }

    @SuppressWarnings("unchecked")
    public static EntityRenderer<Entity, ?> getFallbackRenderer(Entity entity) {
        if (entity == null) return null;

        EntityType<?> type = entity.getType();
        Identifier id = BuiltInRegistries.ENTITY_TYPE.getKey(type);

        if (id != null) {
            EntityRenderer<?, ?> renderer = CUSTOM_RENDERERS_BY_ID.get(id.toString());
            if (renderer != null) {
                return (EntityRenderer<Entity, ?>) renderer;
            }
        }

        return null;
    }
}