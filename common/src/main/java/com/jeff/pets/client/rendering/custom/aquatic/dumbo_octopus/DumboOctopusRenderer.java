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

package com.jeff.pets.client.rendering.custom.aquatic.dumbo_octopus;

import com.jeff.pets.client.rendering.IPetRenderState;
import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.custom.aquatic.DumboOctopus;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import static com.jeff.pets.PetsInitializer.MOD_ID;

public class DumboOctopusRenderer extends PetRenderer<DumboOctopus, DumboOctopusRenderState, DumboOctopusModel> {

    public static final ModelLayerLocation DUMBO_OCTOPUS_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MOD_ID, "dumbo_octopus"), "main");
    final float speed = 0.5f;
    double i = 45;
    float direction = 1;

    public DumboOctopusRenderer(EntityRendererProvider.Context context) {
        super(context, new DumboOctopusModel(context.bakeLayer(DUMBO_OCTOPUS_LOCATION)), 0.5f);
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NotNull DumboOctopusRenderState state) {
        String path;
        String yellow = "textures/entity/dumbo_octopus/yellow.png";
        String red = "textures/entity/dumbo_octopus/red.png";
        String blue = "textures/entity/dumbo_octopus/blue.png";
        String green = "textures/entity/dumbo_octopus/green.png";
        String orange = "textures/entity/dumbo_octopus/orange.png";
        String pink = "textures/entity/dumbo_octopus/pink.png";
        if (!state.isServerEntity) {
            String skin = ((IPetRenderState) state).pets$getPetSkin();
            switch (skin) {
                case "red" -> path = red;
                case "blue" -> path = blue;
                case "green" -> path = green;
                case "orange" -> path = orange;
                case "pink" -> path = pink;
                case null, default -> path = yellow;
            }
        } else {
            switch (state.dumboOctopusSkin) {
                case 2 -> path = red;
                case 3 -> path = blue;
                case 4 -> path = green;
                case 5 -> path = orange;
                case 6 -> path = pink;
                default -> path = yellow;
            }
        }
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public @NotNull DumboOctopusRenderState createRenderState() {
        return new DumboOctopusRenderState();
    }

    @Override
    public void extractRenderState(@NonNull DumboOctopus octopus, @NonNull DumboOctopusRenderState state, float f) {
        super.extractRenderState(octopus, state, f);
        state.isServerEntity = octopus.isServerEntity();
        state.dumboOctopusSkin = octopus.getEntityData().get(DumboOctopus.OCTOPUS_SKIN);
        float currentSpeed;
        if (i > 67.5f) {
            currentSpeed = speed;
        } else {
            currentSpeed = 1.0f;
        }
        i += (direction * currentSpeed);
        if (i >= 90 || i <= 45) {
            direction *= -1;
        }
        state.tentacleAngle = (float) (i % 360);
    }
}
