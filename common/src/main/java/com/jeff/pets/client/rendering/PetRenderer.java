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

import com.jeff.pets.client.PetsConfigScreen;
import com.jeff.pets.client.compat.ViaFabricPlusCompat;
import com.jeff.pets.mob.AbstractPet;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import static com.jeff.pets.client.Central.CONFIG;

/**
 * Used as a shared piece of code across all the renderers. The main point of this class
 * is to provide a {@code state.isUpsideDown} check for all mobs.
 */
public abstract class PetRenderer<D extends AbstractPet, U extends LivingEntityRenderState, K extends EntityModel<? super U>> extends MobRenderer<@NotNull D, @NotNull U, @NotNull K> {

    public PetRenderer(EntityRendererProvider.Context context, K model, float shadow) {
        super(context, model, shadow);
        this.addLayer(new SantaHatLayer<>(this, context));
    }

    @Override
    public void extractRenderState(@NonNull D entity, @NonNull U state, float f) {
        try {
            super.extractRenderState(entity, state, f);
        } catch (Exception ignored) {
        }

        state.isUpsideDown = entity.getPlainTextName().equals("Grumm") || entity.getPlainTextName().equals("Dinnerbone");
        if (state.passengerOffset == null) {
            state.passengerOffset = new Vec3(0, 0, 0);
        }
        if (ViaFabricPlusCompat.shouldUpdateThingy() && entity.isPassenger()) {
            state.passengerOffset = new Vec3(state.passengerOffset.x, state.passengerOffset.y + 0.35, state.passengerOffset.z);
        }
        IPetRenderState petRenderState = (IPetRenderState) state;
        boolean isOwner = entity.getOwner() != null &&
                entity.getOwner().equals(Minecraft.getInstance().player);

        petRenderState.pets$setMyPet(isOwner);
        petRenderState.pets$setPetSkin(entity.petSkin != null ? entity.petSkin : "");
        if (petRenderState.pets$isMyPet()) {
            state.isBaby = CONFIG.isBaby;
        } else {
            state.isBaby = entity.isBaby();
        }
    }

    @Override
    public RenderType getRenderType(@NonNull U state, boolean transparent, boolean force, boolean glowing) {
        if (Minecraft.getInstance().gui.screen() instanceof PetsConfigScreen) {
            return RenderTypes.entityTranslucent(this.getTextureLocation(state));
        }
        return super.getRenderType(state, transparent, force, glowing);
    }

    @Override
    public void submit(U state, PoseStack poseStack, @NotNull SubmitNodeCollector node, @NotNull CameraRenderState cameraRenderState) {
        poseStack.pushPose();
        if (state.hasPose(Pose.SLEEPING)) {
            Direction bedOrientation = state.bedOrientation;
            if (bedOrientation != null) {
                float headOffset = state.eyeHeight - 0.1F;
                poseStack.translate((float) (-bedOrientation.getStepX()) * headOffset, 0.0F, (float) (-bedOrientation.getStepZ()) * headOffset);
            }
        }

        float scale = state.scale;
        poseStack.scale(scale, scale, scale);
        this.setupRotations(state, poseStack, state.bodyRot, scale);
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        this.scale(state, poseStack);
        poseStack.translate(0.0F, -1.501F, 0.0F);
        boolean isBodyVisible = this.isBodyVisible(state);
        boolean forceTransparent = !isBodyVisible && !state.isInvisibleToPlayer;
        RenderType renderType = this.getRenderType(state, isBodyVisible, forceTransparent, state.appearsGlowing());
        if (renderType != null) {
            int overlayCoords = getOverlayCoords(state, this.getWhiteOverlayProgress(state));
            node.submitModel(this.model, state, poseStack, renderType, state.lightCoords, overlayCoords, this.getColor(), null, state.outlineColor);
        }

        if (this.shouldRenderLayers(state) && !this.layers.isEmpty()) {
            this.model.setupAnim(state);

            for (RenderLayer<@NotNull U, @NotNull K> layer : this.layers) {
                layer.submit(poseStack, node, state.lightCoords, state, state.yRot, state.xRot);
            }
        }

        poseStack.popPose();
        if (state.leashStates != null) {
            for (EntityRenderState.LeashState leashState : state.leashStates) {
                node.submitLeash(poseStack, leashState);
            }
        }

        this.submitNameDisplay(state, poseStack, node, cameraRenderState);
    }

    private int getColor() {
        if (Minecraft.getInstance().gui.screen() instanceof PetsConfigScreen screen) {
            return screen.button.color;
        }
        return 0xFFFFFFFF;
    }

    public String getPetSkin(String traitorSkin) {
        return traitorSkin;
    }

    @Override
    public boolean shouldShowName(D entity, double distanceToCamera) {
        if (entity.getName().getString().isEmpty()) {
            return false;
        }
        if (CONFIG.alwaysRenderNametag && !(Minecraft.getInstance().gui.screen() instanceof PetsConfigScreen)) {
            return true;
        }
        return super.shouldShowName(entity, distanceToCamera);
    }
}
