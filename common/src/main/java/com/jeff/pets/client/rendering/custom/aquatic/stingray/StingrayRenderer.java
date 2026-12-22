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

package com.jeff.pets.client.rendering.custom.aquatic.stingray;

import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.custom.aquatic.Stingray;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import static com.jeff.pets.PetsInitializer.MOD_ID;

public class StingrayRenderer extends PetRenderer<Stingray, StingrayRenderState, StingrayModel> {

    public static final ModelLayerLocation STINGRAY_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MOD_ID, "stingray"), "main");

    public StingrayRenderer(EntityRendererProvider.Context context) {
        super(context, new StingrayModel(context.bakeLayer(STINGRAY_LOCATION)), 0.75f);
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NotNull StingrayRenderState state) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "textures/entity/stingray/stingray.png");
    }

    @Override
    public @NotNull StingrayRenderState createRenderState() {
        return new StingrayRenderState();
    }

    @Override
    public void extractRenderState(@NonNull Stingray stingray, @NonNull StingrayRenderState state, float f) {
        super.extractRenderState(stingray, state, f);
        state.flapTime = stingray.flap + state.ageInTicks;
    }
}
