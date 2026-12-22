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

package com.jeff.pets.client.rendering.vanilla.horse;

import com.jeff.pets.client.rendering.IPetRenderState;
import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.vanilla.passive.ClientHorse;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.animal.equine.HorseModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EquineRenderState;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class ClientHorseRenderer extends PetRenderer<@NotNull ClientHorse, @NotNull EquineRenderState, @NotNull HorseModel> {
    public static final ModelLayerLocation HORSE_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("clienthorse"), "main");
    public String horseTextureLocation;

    public ClientHorseRenderer(EntityRendererProvider.Context context) {
        super(context, new HorseModel(context.bakeLayer(ModelLayers.HORSE)), 0.5f);
    }

    public static LayerDefinition createBaseHorseLayer() {
        HorseModel.createBodyMesh(CubeDeformation.NONE);
        return LayerDefinition.create(new MeshDefinition(), 64, 64);
    }

    protected void scale(@NonNull EquineRenderState state, @NotNull PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5f, 0.5f, 0.5f);
        }
    }

    public @NonNull Identifier getTextureLocation(@NonNull EquineRenderState horseRenderState) {
        String skin = ((IPetRenderState) horseRenderState).pets$getPetSkin();
        switch (skin) {
            case "brown" -> horseTextureLocation = "textures/entity/horse/horse_brown.png";
            case "chestnut" -> horseTextureLocation = "textures/entity/horse/horse_chestnut.png";
            case "creamy" -> horseTextureLocation = "textures/entity/horse/horse_creamy.png";
            case "dark_brown" -> horseTextureLocation = "textures/entity/horse/horse_darkbrown.png";
            case "gray" -> horseTextureLocation = "textures/entity/horse/horse_gray.png";
            case "white" -> horseTextureLocation = "textures/entity/horse/horse_white.png";
            case "skeleton" -> horseTextureLocation = "textures/entity/horse/horse_skeleton.png";
            case "zombie" -> horseTextureLocation = "textures/entity/horse/horse_zombie.png";
            case null, default -> horseTextureLocation = "textures/entity/horse/horse_black.png";
        }
        return Identifier.withDefaultNamespace(horseTextureLocation);
    }

    public @NonNull EquineRenderState createRenderState() {
        return new EquineRenderState();
    }
}
