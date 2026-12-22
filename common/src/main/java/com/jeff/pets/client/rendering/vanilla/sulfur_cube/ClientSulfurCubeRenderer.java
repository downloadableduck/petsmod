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

package com.jeff.pets.client.rendering.vanilla.sulfur_cube;

import com.jeff.pets.client.Utils;
import com.jeff.pets.client.rendering.IPetRenderState;
import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.vanilla.passive.ClientSulfurCube;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.monster.slime.SulfurCubeModel;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.SulfurCubeInnerLayer;
import net.minecraft.client.renderer.entity.state.SulfurCubeRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;

import static com.jeff.pets.PetsInitializer.MOD_ID;

public class ClientSulfurCubeRenderer extends PetRenderer<ClientSulfurCube, SulfurCubeRenderState, SulfurCubeModel> {

    public static final ModelLayerLocation SULFUR_CUBE_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MOD_ID, "sulfur_cube"), "main");
    private final BlockModelResolver blockModelResolver;

    public ClientSulfurCubeRenderer(EntityRendererProvider.Context context) {
        super(context, new SulfurCubeModel(context.bakeLayer(SULFUR_CUBE_LOCATION)), 0.5f);
        this.addLayer(new SulfurCubeInnerLayer(this, context.getModelSet()));
        this.blockModelResolver = context.getBlockModelResolver();
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NonNull SulfurCubeRenderState state) {
        return Identifier.withDefaultNamespace("textures/entity/sulfur_cube/sulfur_cube_outer.png");
    }

    @Override
    public @NonNull SulfurCubeRenderState createRenderState() {
        return new SulfurCubeRenderState();
    }

    @Override
    public void extractRenderState(@NonNull ClientSulfurCube cube, @NonNull SulfurCubeRenderState state, float f) {
        super.extractRenderState(cube, state, f);
        state.passengerOffset = new Vec3(0, -1, 0);
        Block block = Utils.getBlockFromString(((IPetRenderState) state).pets$getPetSkin());
        if (block.equals(Blocks.AIR)) {
            state.containedBlock.clear();
        } else {
            this.blockModelResolver.update(state.containedBlock, block.defaultBlockState(), BlockDisplayContext.create());
        }
    }
}
