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

package com.jeff.pets.test.client;

import com.jeff.pets.client.addon.PetsModAddons;
import com.jeff.pets.client.addon.impl.PetSkin;
import com.jeff.pets.test.PetsModTestInit;
import com.jeff.pets.test.client.render.TestDummyRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import java.util.List;
import java.util.Optional;

import static com.jeff.pets.test.PetsModTestInit.MOD_ID;

@EventBusSubscriber
@Mod(value = MOD_ID, dist = Dist.CLIENT)
public class PetsModTestModule {

    public static final PetsModAddons ADDON = PetsModAddons.registerAddon(MOD_ID);
    public static String testDummyName = "";
    public static String testDummySkin = "normal";

    public PetsModTestModule(IEventBus bus) {
        bus.addListener(this::registerRenderers);
    }

    @SubscribeEvent
    public static void onInit(FMLClientSetupEvent event) {
        try {
            ADDON.addPet(PetsModTestInit.TEST_DUMMY.get(), "dummy", PetsModTestModule.class.getDeclaredField("testDummyName"), Optional.of(new PetSkin(List.of("normal", "red"), PetsModTestModule.class.getDeclaredField("testDummySkin"))));
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
    }

    public void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(PetsModTestInit.TEST_DUMMY.get(), TestDummyRenderer::new);
    }
}
