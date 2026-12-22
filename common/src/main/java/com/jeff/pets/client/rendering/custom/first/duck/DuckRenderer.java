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

package com.jeff.pets.client.rendering.custom.first.duck;

import com.jeff.pets.PetsInitializer;
import com.jeff.pets.client.rendering.IPetRenderState;
import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.custom.first.Duck;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class DuckRenderer extends PetRenderer<@NotNull Duck, @NotNull DuckRenderState, @NotNull DuckModel> {
    public String duckTexturePath;

    public DuckRenderer(final EntityRendererProvider.Context context) {
        super(context, new DuckModel(context.bakeLayer(DuckModel.LAYER_LOCATION)), 0.3F);
    }

    @Override
    protected void scale(@NotNull DuckRenderState livingEntityRenderState, @NotNull PoseStack poseStack) {
        if (livingEntityRenderState.isBaby) {
            poseStack.scale(0.6f, 0.6f, 0.6f);
        }
    }

    @Override
    public @NonNull DuckRenderState createRenderState() {
        return new DuckRenderState();
    }

    @Override
    public void extractRenderState(final @NonNull Duck duck, final @NonNull DuckRenderState state, final float partialTicks) {
        state.isServerEntity = duck.isServerEntity();
        state.duckSpecies = duck.getEntityData().get(Duck.DUCK_SKIN);
        state.flap = Mth.lerp(partialTicks, duck.oFlap, duck.flap);
        state.flapSpeed = Mth.lerp(partialTicks, duck.oFlapSpeed, duck.flapSpeed);
        super.extractRenderState(duck, state, partialTicks);
        state.isPassenger = duck.isPassenger() || duck.sitting;
    }

    @Override
    public @NonNull Identifier getTextureLocation(final @NonNull DuckRenderState state) {
        if (!state.isServerEntity) {
            String skin = ((IPetRenderState) state).pets$getPetSkin();
            switch (skin) {
                case "pekin" -> duckTexturePath = "textures/entity/duck/pekin.png";
                case "rubber" -> duckTexturePath = "textures/entity/duck/rubber.png";
                case "bronze" -> duckTexturePath = "textures/entity/duck/bronze.png";
                case "silver" -> duckTexturePath = "textures/entity/duck/silver.png";
                case null, default -> duckTexturePath = "textures/entity/duck/mallard_male.png";
            }
            return Identifier.fromNamespaceAndPath(PetsInitializer.MOD_ID, duckTexturePath);
        } else {
            if (state.duckSpecies == 0) {
                return Identifier.fromNamespaceAndPath(PetsInitializer.MOD_ID, "textures/entity/duck/mallard_male.png");
            } else if (state.duckSpecies == 1) {
                return Identifier.fromNamespaceAndPath(PetsInitializer.MOD_ID, "textures/entity/duck/pekin.png");
            } else {
                return Identifier.fromNamespaceAndPath(PetsInitializer.MOD_ID, "textures/entity/duck/yeahitdidntwork");
            }
        }
    }
}