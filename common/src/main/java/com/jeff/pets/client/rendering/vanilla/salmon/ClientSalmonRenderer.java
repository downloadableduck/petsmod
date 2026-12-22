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

package com.jeff.pets.client.rendering.vanilla.salmon;

import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.vanilla.passive.ClientSalmon;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.state.SalmonRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.jspecify.annotations.NonNull;

public class ClientSalmonRenderer extends PetRenderer<@NotNull ClientSalmon, @NotNull LivingEntityRenderState, @NotNull ClientSalmonModel> {

    public static final ModelLayerLocation SALMON_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("clientsalmon"), "main");

    public ClientSalmonRenderer(EntityRendererProvider.Context context) {
        super(context, new ClientSalmonModel(context.bakeLayer(ModelLayers.SALMON)), 0.4F);
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NonNull LivingEntityRenderState salmonRenderState) {
        return Identifier.withDefaultNamespace("textures/entity/fish/salmon.png");
    }

    public @NonNull SalmonRenderState createRenderState() {
        return new SalmonRenderState();
    }

    protected void setupRotations(@NonNull LivingEntityRenderState salmonRenderState, @NotNull PoseStack poseStack, float f, float g) {
        super.setupRotations(salmonRenderState, poseStack, f, g);
        float h = 1.0F;
        float i = 1.0F;

        float j = h * 4.3F * Mth.sin(i * 0.6F * salmonRenderState.ageInTicks);
        poseStack.mulPose(Axis.YP.rotationDegrees(j).get(new Matrix4f()));
    }
}
