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

package com.jeff.pets.client.rendering.aprilfools.angryghast;

import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.aprilfools.AngryGhast;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.monster.ghast.GhastModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.GhastRenderState;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class AngryGhastRenderer extends PetRenderer<@NotNull AngryGhast, @NotNull GhastRenderState, @NotNull GhastModel> {

    public static final ModelLayerLocation ANGRY_GHAST_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("angryghast"), "main");

    public AngryGhastRenderer(EntityRendererProvider.Context context) {
        super(context, new GhastModel(context.bakeLayer(ANGRY_GHAST_LOCATION)), 0.75f);
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NonNull GhastRenderState livingEntityRenderState) {
        return Identifier.withDefaultNamespace("textures/entity/angry_ghast/ghast_angry.png");
    }

    @Override
    public @NonNull GhastRenderState createRenderState() {
        return new GhastRenderState();
    }
}
