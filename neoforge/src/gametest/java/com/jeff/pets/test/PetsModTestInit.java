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

package com.jeff.pets.test;

import com.jeff.pets.test.mob.TestDummy;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import static com.jeff.pets.test.PetsModTestInit.MOD_ID;

@Mod(MOD_ID)
public class PetsModTestInit {

    public static final String MOD_ID = "pets_mod_test";

    public static final DeferredRegister<@NotNull EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, MOD_ID);


    public static final ResourceKey<@NotNull EntityType<?>> TEST_DUMMY_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "test-dummy"));
    public static final DeferredHolder<@NotNull EntityType<?>, @NotNull EntityType<@NotNull TestDummy>> TEST_DUMMY = ENTITY_TYPES.register(
            "dummy", () ->
                    EntityType.Builder.of(TestDummy::new, MobCategory.CREATURE)
                            .sized(1f, 1f)
                            .eyeHeight(1)
                            .build(TEST_DUMMY_KEY));

    public PetsModTestInit(IEventBus bus) {
        ENTITY_TYPES.register(bus);
        bus.addListener(this::onInitialize);
    }

    public void onInitialize(EntityAttributeCreationEvent event) {
        event.put(TEST_DUMMY.get(), TestDummy.createAttributes().build());
    }
}
