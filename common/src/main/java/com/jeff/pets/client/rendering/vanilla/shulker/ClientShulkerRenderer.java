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

package com.jeff.pets.client.rendering.vanilla.shulker;

import com.jeff.pets.client.rendering.IPetRenderState;
import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.vanilla.hostile.ClientShulker;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.monster.shulker.ShulkerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ShulkerRenderState;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class ClientShulkerRenderer extends PetRenderer<@NotNull ClientShulker, @NotNull ShulkerRenderState, @NotNull ShulkerModel> {

    public static final ModelLayerLocation SHULKER_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("clientshulker"), "main");

    public ClientShulkerRenderer(EntityRendererProvider.Context context) {
        super(context, new ShulkerModel(context.bakeLayer(ModelLayers.SHULKER)), 0.75f);
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NonNull ShulkerRenderState state) {
        String shulkerFile;
        String folderPath = "textures/entity/shulker/";
        String skin = ((IPetRenderState) state).pets$getPetSkin();
        switch (skin) {
            case "black" -> shulkerFile = "shulker_black.png";
            case "brown" -> shulkerFile = "shulker_brown.png";
            case "cyan" -> shulkerFile = "shulker_cyan.png";
            case "light_blue" -> shulkerFile = "shulker_light_blue.png";
            case "light_gray" -> shulkerFile = "shulker_light_gray.png";
            case "lime" -> shulkerFile = "shulker_lime.png";
            case "magenta" -> shulkerFile = "shulker_magenta.png";
            case "orange" -> shulkerFile = "shulker_orange.png";
            case "pink" -> shulkerFile = "shulker_pink.png";
            case "purple" -> shulkerFile = "shulker_purple.png";
            case "red" -> shulkerFile = "shulker_red.png";
            case "white" -> shulkerFile = "shulker_white.png";
            case "yellow" -> shulkerFile = "shulker_yellow.png";
            case null, default -> shulkerFile = "shulker.png";
        }
        return Identifier.withDefaultNamespace(folderPath + shulkerFile);
    }

    @Override
    public @NonNull ShulkerRenderState createRenderState() {
        return new ShulkerRenderState();
    }

    @Override
    public void extractRenderState(@NonNull ClientShulker shulker, @NonNull ShulkerRenderState state, float f) {
        super.extractRenderState(shulker, state, f);
        state.yBodyRot = 180;
        state.peekAmount = 1;
    }
}
