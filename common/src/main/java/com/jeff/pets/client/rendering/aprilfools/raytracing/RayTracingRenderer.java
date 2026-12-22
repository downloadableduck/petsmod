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

package com.jeff.pets.client.rendering.aprilfools.raytracing;

import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.aprilfools.RayTracing;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.core.ClientAsset;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class RayTracingRenderer extends PetRenderer<@NotNull RayTracing, @NotNull AvatarRenderState, @NotNull HumanoidModel<@NotNull AvatarRenderState>> {

    public static final ModelLayerLocation RAY_TRACING_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("raytracing"), "main");

    private final ClientAsset.Texture playerSkinTexture = new ClientAsset.Texture() {
        @Override
        public @NotNull Identifier texturePath() {
            return Identifier.withDefaultNamespace("textures/entity/ray_tracing.png");
        }

        @Override
        public @NotNull Identifier id() {
            return Identifier.withDefaultNamespace("textures/entity/ray_tracing.png");
        }
    };

    public RayTracingRenderer(EntityRendererProvider.Context context) {
        super(context, new PlayerModel(context.bakeLayer(RAY_TRACING_LOCATION), true), 0.75f);
    }

    public static LayerDefinition createBasePlayerBodyLayer() {
        var mesh = PlayerModel.createMesh(CubeDeformation.NONE, true);
        return LayerDefinition.create(mesh, 64, 64);
    }

    protected PlayerSkin getSkinFromRayTracingTexture() {
        return PlayerSkin.insecure(playerSkinTexture, playerSkinTexture, playerSkinTexture, PlayerModelType.WIDE);
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NonNull AvatarRenderState livingEntityRenderState) {
        return Identifier.withDefaultNamespace("textures/entity/ray_tracing.png");
    }


    @Override
    public @NonNull AvatarRenderState createRenderState() {
        return new AvatarRenderState();
    }

    @Override
    public void extractRenderState(@NonNull RayTracing rayTracing, @NonNull AvatarRenderState state, float f) {
        super.extractRenderState(rayTracing, state, f);
        state.skin = this.getSkinFromRayTracingTexture();
        state.showCape = false;
    }
}
