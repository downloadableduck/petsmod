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

package com.jeff.pets.client.rendering.vanilla.cat;

import com.jeff.pets.PetsInitializer;
import com.jeff.pets.client.rendering.IPetRenderState;
import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.vanilla.passive.ClientCat;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.CatRenderState;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class ClientCatRenderer extends PetRenderer<@NotNull ClientCat, @NotNull CatRenderState, @NotNull ClientCatModel> {
    public static final ModelLayerLocation CAT_LOCATION = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(PetsInitializer.MOD_ID, "clientcat"), "main"
    );

    public ClientCatRenderer(EntityRendererProvider.Context context) {
        super(context, new ClientCatModel(context.bakeLayer(ModelLayers.CAT)), 0.7F);
    }

    public static LayerDefinition createCatBodyLayer() {
        ClientCatModel.createBodyMesh(CubeDeformation.NONE);
        return LayerDefinition.create(new MeshDefinition(), 64, 32);
    }

    @Override
    protected void scale(@NonNull CatRenderState state, @NotNull PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5f, 0.5f, 0.5f);
        }
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NonNull CatRenderState livingEntityRenderState) {
        String skin = ((IPetRenderState) livingEntityRenderState).pets$getPetSkin();
        return switch (skin) {
            case "black" -> Identifier.withDefaultNamespace("textures/entity/cat/cat_all_black.png");
            case "british_shorthair" ->
                    Identifier.withDefaultNamespace("textures/entity/cat/cat_british_shorthair.png");
            case "calico" -> Identifier.withDefaultNamespace("textures/entity/cat/cat_calico.png");
            case "jellie" -> Identifier.withDefaultNamespace("textures/entity/cat/cat_jellie.png");
            case "ocelot" -> Identifier.withDefaultNamespace("textures/entity/cat/cat_ocelot.png");
            case "persian" -> Identifier.withDefaultNamespace("textures/entity/cat/cat_persian.png");
            case "ragdoll" -> Identifier.withDefaultNamespace("textures/entity/cat/cat_ragdoll.png");
            case "red" -> Identifier.withDefaultNamespace("textures/entity/cat/cat_red.png");
            case "siamese" -> Identifier.withDefaultNamespace("textures/entity/cat/cat_siamese.png");
            case "tabby" -> Identifier.withDefaultNamespace("textures/entity/cat/cat_tabby.png");
            case "white" -> Identifier.withDefaultNamespace("textures/entity/cat/cat_white.png");
            case null, default -> Identifier.withDefaultNamespace("textures/entity/cat/cat_black.png");
        };
    }

    @Override
    public @NonNull CatRenderState createRenderState() {
        return new CatRenderState();
    }

    @Override
    public void extractRenderState(@NonNull ClientCat cat, @NonNull CatRenderState state, float f) {
        super.extractRenderState(cat, state, f);
        state.isSitting = cat.isPassenger();
    }
}
