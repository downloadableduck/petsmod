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

package com.jeff.pets.client.rendering.vanilla.llama;

import com.jeff.pets.client.rendering.IPetRenderState;
import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.vanilla.neutral.ClientLlama;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LlamaRenderState;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class ClientLlamaRenderer extends PetRenderer<@NotNull ClientLlama, @NotNull LlamaRenderState, @NotNull ClientLlamaModel> {

    public static final ModelLayerLocation LLAMA_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("clientllama"), "main");
    public String llamaTexturePath;

    public ClientLlamaRenderer(EntityRendererProvider.Context context) {
        super(context, new ClientLlamaModel(context.bakeLayer(ModelLayers.LLAMA)), 0.75F);
    }

    public static LayerDefinition createLlamaLayer() {
        ClientLlamaModel.createBodyLayer(CubeDeformation.NONE);

        return LayerDefinition.create(new MeshDefinition(), 128, 64);
    }

    @Override
    protected void scale(@NonNull LlamaRenderState state, @NotNull PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5f, 0.5f, 0.5f);
        }
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NonNull LlamaRenderState livingEntityRenderState) {
        String skin = ((IPetRenderState) livingEntityRenderState).pets$getPetSkin();
        switch (skin) {
            case "creamy" -> llamaTexturePath = "textures/entity/llama/llama_creamy.png";
            case "gray" -> llamaTexturePath = "textures/entity/llama/llama_gray.png";
            case "white" -> llamaTexturePath = "textures/entity/llama/llama_white.png";
            case null, default -> llamaTexturePath = "textures/entity/llama/llama_brown.png";
        }
        return Identifier.withDefaultNamespace(llamaTexturePath);
    }

    @Override
    public @NonNull LlamaRenderState createRenderState() {
        return new LlamaRenderState();
    }
}
