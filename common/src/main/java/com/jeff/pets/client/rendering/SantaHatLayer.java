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

package com.jeff.pets.client.rendering;

import com.jeff.pets.client.Utils;
import com.jeff.pets.client.rendering.misc.SantaHat;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Locale;

public class SantaHatLayer<S extends LivingEntityRenderState, R extends EntityModel<? super S>> extends RenderLayer<S, R> {

    private static final float HAT_RIM_SIZE = 8.0F / 16.0F;
    private static final float HAT_BOTTOM_OFFSET = 2.0F / 16.0F;

    private final SantaHat hat;

    public SantaHatLayer(RenderLayerParent<S, R> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        this.hat = new SantaHat(context.bakeLayer(SantaHat.LAYER_LOCATION));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, S state, float yRot, float xRot) {
        if (!Time.isChristmas()) return;
        Identifier id = Utils.withModNamespace("textures/entity/hat/santa_hat.png");

        PoseStack probe = new PoseStack();
        Vector3f scratch = new Vector3f();
        Matrix4f[] bestTransform = new Matrix4f[1];
        ModelPart.Cube[] bestCube = new ModelPart.Cube[1];
        float[] bestScore = {Float.NEGATIVE_INFINITY};

        this.getParentModel().root().visit(probe, (pose, path, cubeIndex, cube) -> {
            float width = cube.maxX - cube.minX;
            float height = cube.maxY - cube.minY;
            float depth = cube.maxZ - cube.minZ;
            float volume = width * height * depth;
            if (volume <= 0.0F) {
                return;
            }

            String partName = path.substring(path.lastIndexOf('/') + 1).toLowerCase(Locale.ROOT);
            float score;
            if (partName.equals("head")) {
                score = 1_000_000.0F + volume;
            } else if (partName.contains("head")) {
                score = 100_000.0F + volume;
            } else {
                float topY = Float.POSITIVE_INFINITY;
                for (int i = 0; i < 8; i++) {
                    float x = (i & 1) == 0 ? cube.minX : cube.maxX;
                    float y = (i & 2) == 0 ? cube.minY : cube.maxY;
                    float z = (i & 4) == 0 ? cube.minZ : cube.maxZ;
                    topY = Math.min(topY, pose.pose().transformPosition(x / 16.0F, y / 16.0F, z / 16.0F, scratch).y);
                }
                score = -topY * 100.0F + volume;
            }

            if (score > bestScore[0]) {
                bestScore[0] = score;
                bestTransform[0] = new Matrix4f(pose.pose()).determineProperties();
                bestCube[0] = cube;
            }
        });

        ModelPart.Cube cube = bestCube[0];
        if (cube == null) {
            return;
        }

        poseStack.pushPose();
        poseStack.mulPose(bestTransform[0]);

        float pixelThing = 1F /16F;

        float headWidth = (cube.maxX - cube.minX) / 16.0F;
        float headDepth = (cube.maxZ - cube.minZ) / 16.0F;
        float hatScale = Math.max(0.2F, Math.min(2.0F, (float) Math.sqrt(headWidth * headDepth) / HAT_RIM_SIZE));
        float centerX = (cube.minX + cube.maxX) / 32.0F;
        float centerZ = (cube.minZ + cube.maxZ) / 32.0F;
        float topY = cube.minY / 16.0F;

        poseStack.translate(centerX, (topY - HAT_BOTTOM_OFFSET * hatScale) + (1.99f * pixelThing), centerZ);
        poseStack.scale(hatScale + (2.01F * pixelThing), hatScale, hatScale + (2.01F * pixelThing));
        submitNodeCollector.submitModel(this.hat, state, poseStack, id, lightCoords, OverlayTexture.NO_OVERLAY, 0);
        poseStack.popPose();
    }

    static class Time {
        public static boolean isChristmas() {
            LocalDateTime time = LocalDateTime.now();
            return time.getMonthValue() == 12 && time.getDayOfMonth() == 25;
        }
    }
}
