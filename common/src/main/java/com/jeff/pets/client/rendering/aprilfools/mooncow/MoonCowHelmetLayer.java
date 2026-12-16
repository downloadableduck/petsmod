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

package com.jeff.pets.client.rendering.aprilfools.mooncow;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.mojang.math.Transformation;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

import java.util.Objects;

public class MoonCowHelmetLayer extends RenderLayer<@NotNull MoonCowRenderState, @NotNull LegacyCowModel> {
    public MoonCowHelmetLayer(final RenderLayerParent<@NotNull MoonCowRenderState, @NotNull LegacyCowModel> renderer) {
        super(renderer);
    }

    @Override
    public void submit(final PoseStack poseStack, final @NotNull SubmitNodeCollector submitNodeCollector, final int lightCoords, final MoonCowRenderState state, final float yRot, final float xRot) {
        poseStack.pushPose();
        Objects.requireNonNull(this.getParentModel().getHead()).translateAndRotate(poseStack);
        poseStack.translate(0.0F, -0.035F, -0.2F);
        poseStack.mulPose((Axis.YP.rotationDegrees(180.0F)).get(new Matrix4f()));
        poseStack.scale(0.625F, -0.625F, -0.625F);
        int overlayCoords = LivingEntityRenderer.getOverlayCoords(state, 0.0F);
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        state.blockOnHead.submit(poseStack, submitNodeCollector, lightCoords, overlayCoords, state.outlineColor);
        poseStack.popPose();
    }
}
