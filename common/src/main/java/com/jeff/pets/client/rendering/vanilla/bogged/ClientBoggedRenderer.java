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

package com.jeff.pets.client.rendering.vanilla.bogged;

import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.vanilla.hostile.ClientBogged;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.monster.skeleton.BoggedModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.SkeletonClothingLayer;
import net.minecraft.client.renderer.entity.state.BoggedRenderState;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class ClientBoggedRenderer extends PetRenderer<@NotNull ClientBogged, @NotNull BoggedRenderState, @NotNull BoggedModel> {

    public static final ModelLayerLocation BOGGED_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("clientbogged"), "main");

    public ClientBoggedRenderer(EntityRendererProvider.Context context) {
        super(context, new BoggedModel(context.bakeLayer(ModelLayers.BOGGED)), 0.75f);
        this.addLayer(new SkeletonClothingLayer<>(this, EntityModelSet.vanilla(), ModelLayers.BOGGED_OUTER_LAYER, Identifier.withDefaultNamespace("textures/entity/skeleton/bogged_overlay.png")));
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NonNull BoggedRenderState livingEntityRenderState) {
        return Identifier.withDefaultNamespace("textures/entity/skeleton/bogged.png");
    }

    @Override
    public @NonNull BoggedRenderState createRenderState() {
        return new BoggedRenderState();
    }

    @Override
    public void setupRotations(@NonNull BoggedRenderState state, @NotNull PoseStack poseStack, float f, float g) {
        super.setupRotations(state, poseStack, f, g);
        if (state.isPassenger) {
            poseStack.translate(0, -0.5, 0);
        }
    }

    @Override
    public void extractRenderState(@NonNull ClientBogged bogged, @NonNull BoggedRenderState state, float f) {
        super.extractRenderState(bogged, state, f);
        state.isPassenger = bogged.isPassenger() || bogged.sitting;
    }
}
