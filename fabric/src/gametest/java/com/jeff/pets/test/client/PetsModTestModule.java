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
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.renderer.entity.EntityRenderers;

import java.util.List;
import java.util.Optional;

import static com.jeff.pets.test.PetsModTestInit.MOD_ID;

public class PetsModTestModule implements ClientModInitializer {

    public static final PetsModAddons ADDON = PetsModAddons.registerAddon(MOD_ID);
    public static String testDummyName = "";
    public static String testDummySkin = "normal";
    public static boolean aBoolean;

    @Override
    public void onInitializeClient() {
        EntityRenderers.register(PetsModTestInit.TEST_DUMMY, TestDummyRenderer::new);
        try {
            ADDON.addSerializableField(this.getClass().getDeclaredField("aBoolean"));
            ADDON.addPet(PetsModTestInit.TEST_DUMMY, "dummy", this.getClass().getDeclaredField("testDummyName"), Optional.of(new PetSkin(List.of("normal", "red"), this.getClass().getDeclaredField("testDummySkin"))));
            ADDON.addSetting("test", this.getClass().getDeclaredField("aBoolean"));
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
    }
}
