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

package com.jeff.pets.client.rendering.vanilla.slime;

import com.jeff.pets.client.rendering.IPetRenderState;
import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.vanilla.hostile.ClientSlime;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.monster.slime.SlimeModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.SlimeOuterLayer;
import net.minecraft.client.renderer.entity.state.SlimeRenderState;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class ClientSlimeRenderer extends PetRenderer<@NotNull ClientSlime, @NotNull SlimeRenderState, @NotNull SlimeModel> {

    public static final ModelLayerLocation SLIME_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("clientslime"), "main");

    public ClientSlimeRenderer(EntityRendererProvider.Context context) {
        super(context, new SlimeModel(context.bakeLayer(ModelLayers.SLIME)), 0.75f);
        this.addLayer(new SlimeOuterLayer(this, EntityModelSet.vanilla()));
    }

    @Override
    protected void scale(@NonNull SlimeRenderState slimeRenderState, @NotNull PoseStack poseStack) {
        String skin = ((IPetRenderState) slimeRenderState).pets$getPetSkin();
        int slimeScale = switch (skin) {
            case "medium" -> 2;
            case "large" -> 4;
            case null, default -> 1;
        };
        float f = slimeRenderState.squish / ((float) slimeScale * 0.5F + 1.0F);
        float g = 1.0F / (f + 1.0F);
        poseStack.scale(g * (float) slimeScale, 1.0F / g * (float) slimeScale, g * (float) slimeScale);
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NonNull SlimeRenderState livingEntityRenderState) {
        return Identifier.withDefaultNamespace("textures/entity/slime/slime.png");
    }

    @Override
    public @NonNull SlimeRenderState createRenderState() {
        return new SlimeRenderState();
    }
}
