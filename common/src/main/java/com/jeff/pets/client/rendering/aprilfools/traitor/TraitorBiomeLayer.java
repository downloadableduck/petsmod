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

package com.jeff.pets.client.rendering.aprilfools.traitor;

import com.jeff.pets.client.rendering.IPetRenderState;
import com.jeff.pets.client.rendering.vanilla.evoker.ClientEvokerModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.EvokerRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public class TraitorBiomeLayer extends RenderLayer<@NotNull EvokerRenderState, @NotNull ClientEvokerModel> {

    public static final ModelLayerLocation DESERT_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("textures/entity/villager/type/desert.png"), "main");
    public static final ModelLayerLocation JUNGLE_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("textures/entity/villager/type/jungle.png"), "main");
    public static final ModelLayerLocation PLAINS_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("textures/entity/villager/type/plains.png"), "main");
    public static final ModelLayerLocation SAVANNA_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("textures/entity/villager/type/savanna.png"), "main");
    public static final ModelLayerLocation SNOW_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("textures/entity/villager/type/snow.png"), "main");
    public static final ModelLayerLocation SWAMP_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("textures/entity/villager/type/swamp.png"), "main");
    public static final ModelLayerLocation TAIGA_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("textures/entity/villager/type/taiga.png"), "main");

    private final TraitorRenderer renderer;

    public TraitorBiomeLayer(TraitorRenderer renderer) {
        super(renderer);
        this.renderer = renderer;
    }

    @Override
    public void submit(@NotNull PoseStack poseStack, @NotNull SubmitNodeCollector submitNodeCollector, int i, EvokerRenderState entityRenderState, float f, float g) {
        poseStack.pushPose();
        poseStack.scale(1.001f, 1.001f, 1.001f);
        switch (this.renderer.getPetSkin(((IPetRenderState) entityRenderState).pets$getPetSkin())) {
            case "desert" ->
                    renderColoredCutoutModel(this.getParentModel(), DESERT_LOCATION.model(), poseStack, submitNodeCollector, entityRenderState.lightCoords, entityRenderState, -1, OverlayTexture.NO_OVERLAY);
            case "jungle" ->
                    renderColoredCutoutModel(this.getParentModel(), JUNGLE_LOCATION.model(), poseStack, submitNodeCollector, entityRenderState.lightCoords, entityRenderState, -1, OverlayTexture.NO_OVERLAY);
            case "savanna" ->
                    renderColoredCutoutModel(this.getParentModel(), SAVANNA_LOCATION.model(), poseStack, submitNodeCollector, entityRenderState.lightCoords, entityRenderState, -1, OverlayTexture.NO_OVERLAY);
            case "snow" ->
                    renderColoredCutoutModel(this.getParentModel(), SNOW_LOCATION.model(), poseStack, submitNodeCollector, entityRenderState.lightCoords, entityRenderState, -1, OverlayTexture.NO_OVERLAY);
            case "swamp" ->
                    renderColoredCutoutModel(this.getParentModel(), SWAMP_LOCATION.model(), poseStack, submitNodeCollector, entityRenderState.lightCoords, entityRenderState, -1, OverlayTexture.NO_OVERLAY);
            case "taiga" ->
                    renderColoredCutoutModel(this.getParentModel(), TAIGA_LOCATION.model(), poseStack, submitNodeCollector, entityRenderState.lightCoords, entityRenderState, -1, OverlayTexture.NO_OVERLAY);

            case null, default ->
                    renderColoredCutoutModel(this.getParentModel(), PLAINS_LOCATION.model(), poseStack, submitNodeCollector, entityRenderState.lightCoords, entityRenderState, -1, OverlayTexture.NO_OVERLAY);
        }
        poseStack.popPose();
    }
}
