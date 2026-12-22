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

package com.jeff.pets.client.rendering.vanilla.wolf;

import com.jeff.pets.client.rendering.IPetRenderState;
import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.vanilla.neutral.ClientWolf;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class ClientWolfRenderer extends PetRenderer<@NotNull ClientWolf, @NotNull WolfRenderState, @NotNull ClientWolfModel> {

    public static final ModelLayerLocation WOLF_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("clientwolf"), "main");

    public ClientWolfRenderer(EntityRendererProvider.Context context) {
        super(context, new ClientWolfModel(context.bakeLayer(ModelLayers.WOLF)), 0.75f);
    }

    public static LayerDefinition createBodyLayer() {
        ClientWolfModel.createBodyLayer(CubeDeformation.NONE);
        return LayerDefinition.create(new MeshDefinition(), 64, 32);
    }

    @Override
    protected void scale(@NotNull WolfRenderState livingEntityRenderState, @NotNull PoseStack poseStack) {
        if (livingEntityRenderState.isBaby) {
            poseStack.scale(0.5f, 0.5f, 0.5f);
        }
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NonNull WolfRenderState livingEntityRenderState) {
        String wolfTexturePath;
        String skin = ((IPetRenderState) livingEntityRenderState).pets$getPetSkin();

        switch (skin) {
            case "ashen" -> wolfTexturePath = "textures/entity/wolf/wolf_ashen.png";
            case "black" -> wolfTexturePath = "textures/entity/wolf/wolf_black.png";
            case "chestnut" -> wolfTexturePath = "textures/entity/wolf/wolf_chestnut.png";
            case "rusty" -> wolfTexturePath = "textures/entity/wolf/wolf_rusty.png";
            case "snowy" -> wolfTexturePath = "textures/entity/wolf/wolf_snowy.png";
            case "spotted" -> wolfTexturePath = "textures/entity/wolf/wolf_spotted.png";
            case "striped" -> wolfTexturePath = "textures/entity/wolf/wolf_striped.png";
            case "woods" -> wolfTexturePath = "textures/entity/wolf/wolf_woods.png";
            case null, default -> wolfTexturePath = "textures/entity/wolf/wolf.png";
        }

        return Identifier.withDefaultNamespace(wolfTexturePath);
    }

    @Override
    public @NonNull WolfRenderState createRenderState() {
        return new WolfRenderState();
    }

    @Override
    public void extractRenderState(@NonNull ClientWolf wolf, @NonNull WolfRenderState state, float f) {
        super.extractRenderState(wolf, state, f);
        state.isSitting = wolf.isPassenger();
    }
}
