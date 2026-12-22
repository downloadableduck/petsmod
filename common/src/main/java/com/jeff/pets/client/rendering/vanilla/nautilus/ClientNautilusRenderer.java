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

package com.jeff.pets.client.rendering.vanilla.nautilus;

import com.jeff.pets.client.rendering.IPetRenderState;
import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.vanilla.neutral.ClientNautilus;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.animal.nautilus.NautilusModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.NautilusRenderState;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class ClientNautilusRenderer extends PetRenderer<@NotNull ClientNautilus, @NotNull NautilusRenderState, @NotNull NautilusModel> {

    public static final ModelLayerLocation NAUTILUS_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("clientnautilus"), "main");

    public ClientNautilusRenderer(EntityRendererProvider.Context context) {
        super(context, new NautilusModel(context.bakeLayer(ModelLayers.NAUTILUS)), 0.75f);
    }

    protected void scale(@NonNull NautilusRenderState state, @NotNull PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5f, 0.5f, 0.5f);
        }
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NonNull NautilusRenderState state) {
        state.yRot = 180;
        String skin = ((IPetRenderState) state).pets$getPetSkin();
        String nautilusTexturePath = switch (skin) {
            case "zombie" -> "textures/entity/nautilus/zombie_nautilus.png";
            case "coral_zombie" -> "textures/entity/nautilus/zombie_nautilus_coral.png";
            case null, default -> "textures/entity/nautilus/nautilus.png";
        };
        return Identifier.withDefaultNamespace(nautilusTexturePath);
    }

    @Override
    public @NonNull NautilusRenderState createRenderState() {
        return new NautilusRenderState();
    }
}
