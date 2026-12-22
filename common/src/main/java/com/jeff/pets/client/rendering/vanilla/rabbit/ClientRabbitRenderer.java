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

package com.jeff.pets.client.rendering.vanilla.rabbit;

import com.jeff.pets.client.rendering.IPetRenderState;
import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.vanilla.passive.ClientRabbit;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.RabbitRenderState;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class ClientRabbitRenderer extends PetRenderer<@NotNull ClientRabbit, @NotNull RabbitRenderState, @NotNull ClientRabbitModel> {
    public static final ModelLayerLocation RABBIT_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("clientrabbit"), "main");
    public String rabbitTextureLocation;

    public ClientRabbitRenderer(EntityRendererProvider.Context context) {
        super(context, new ClientRabbitModel(context.bakeLayer(ModelLayers.RABBIT)), 0.3F);
    }

    public static LayerDefinition createBaseRabbitLayer() {
        ClientRabbitModel.createBodyLayer();
        return LayerDefinition.create(new MeshDefinition(), 64, 32);
    }

    @Override
    protected void scale(@NotNull RabbitRenderState livingEntityRenderState, @NotNull PoseStack poseStack) {
        if (livingEntityRenderState.isBaby) {
            poseStack.scale(0.5f, 0.5f, 0.5f);
        }
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NonNull RabbitRenderState rabbitRenderState) {
        String skin = ((IPetRenderState) rabbitRenderState).pets$getPetSkin();
        switch (skin) {
            case "brown" -> rabbitTextureLocation = "textures/entity/rabbit/rabbit_brown.png";
            case "white" -> rabbitTextureLocation = "textures/entity/rabbit/rabbit_white.png";
            case "black" -> rabbitTextureLocation = "textures/entity/rabbit/rabbit_black.png";
            case "gold" -> rabbitTextureLocation = "textures/entity/rabbit/rabbit_gold.png";
            case "salt" -> rabbitTextureLocation = "textures/entity/rabbit/rabbit_salt.png";
            case "splotched" -> rabbitTextureLocation = "textures/entity/rabbit/rabbit_white_splotched.png";
            case "killer" -> rabbitTextureLocation = "textures/entity/rabbit/rabbit_caerbannog.png";
            case "toast" -> rabbitTextureLocation = "textures/entity/rabbit/rabbit_toast.png";
            case null, default -> rabbitTextureLocation = "textures/entity/rabbit/rabbit_brown.png";
        }

        return Identifier.withDefaultNamespace(rabbitTextureLocation);
    }

    @Override
    public @NonNull RabbitRenderState createRenderState() {
        return new RabbitRenderState();
    }

    @Override
    public void extractRenderState(@NonNull ClientRabbit rabbit, @NonNull RabbitRenderState state, float f) {
        super.extractRenderState(rabbit, state, f);
        state.hopAnimationState.start(0);
    }
}
