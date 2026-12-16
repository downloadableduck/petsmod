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

package com.jeff.pets.client.mixin;

import com.jeff.pets.client.Utils;
import com.jeff.pets.client.rendering.IPetRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(EntityRenderState.class)
public class EntityRenderStateMixin implements IPetRenderState {
    @Unique
    private boolean pets$isMyPet;

    @Unique
    private String pets$petSkin = "";

    @Override
    public boolean pets$isMyPet() {
        return this.pets$isMyPet;
    }

    @Override
    public void pets$setMyPet(boolean myPet) {
        this.pets$isMyPet = myPet;
    }

    @Override
    public String pets$getPetSkin() {
        if (this.pets$isMyPet) {
            return Utils.getActivePetSkin();
        }
        return this.pets$petSkin;
    }

    @Override
    public void pets$setPetSkin(String skin) {
        this.pets$petSkin = skin;
    }
}