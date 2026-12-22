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

package com.jeff.pets.client.rendering.vanilla.frog;

import com.jeff.pets.client.rendering.IPetRenderState;
import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.vanilla.passive.ClientFrog;
import net.minecraft.client.model.animal.frog.FrogModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.FrogRenderState;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class ClientFrogRenderer extends PetRenderer<@NotNull ClientFrog, @NotNull FrogRenderState, @NotNull FrogModel> {

    public static final ModelLayerLocation FROG_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("clientfrog"), "main");
    public String frogTexturePath;

    public ClientFrogRenderer(EntityRendererProvider.Context context) {
        super(context, new FrogModel(context.bakeLayer(ModelLayers.FROG)), 0.3F);
    }

    public @NonNull Identifier getTextureLocation(@NonNull FrogRenderState frogRenderState) {
        String skin = ((IPetRenderState) frogRenderState).pets$getPetSkin();
        switch (skin) {
            case "warm" -> frogTexturePath = "textures/entity/frog/frog_warm.png";
            case "cold" -> frogTexturePath = "textures/entity/frog/frog_cold.png";
            case null, default -> frogTexturePath = "textures/entity/frog/frog_temperate.png";
        }
        return Identifier.withDefaultNamespace(frogTexturePath);
    }

    public @NonNull FrogRenderState createRenderState() {
        return new FrogRenderState();
    }

    public void extractRenderState(@NonNull ClientFrog frog, @NonNull FrogRenderState state, float f) {
        super.extractRenderState(frog, state, f);
        state.isSwimming = frog.isInWater();
    }
}
