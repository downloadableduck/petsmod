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

package com.jeff.pets.client.rendering.aprilfools.mooncow;

import com.jeff.pets.client.rendering.PetRenderer;
import com.jeff.pets.mob.aprilfools.MoonCow;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

/**
 * Alright I give up. I'll try and add the glass helmet on the moon cow back if and when Minecraft
 * makes it easier to do, since this is ridiculous.
 */
public class MoonCowRenderer extends PetRenderer<@NotNull MoonCow, @NotNull MoonCowRenderState, @NotNull LegacyCowModel> {

    public static final ModelLayerLocation MOON_COW_LOCATION = new ModelLayerLocation(Identifier.withDefaultNamespace("mooncow"), "main");
    private final BlockModelResolver resolver;

    public MoonCowRenderer(EntityRendererProvider.Context context) {
        super(context, new LegacyCowModel(context.bakeLayer(MOON_COW_LOCATION)), 0.75f);
        this.resolver = context.getBlockModelResolver();
        this.addLayer(new MoonCowHelmetLayer(this));
    }

    @Override
    public @NonNull Identifier getTextureLocation(@NonNull MoonCowRenderState livingEntityRenderState) {
        return Identifier.withDefaultNamespace("textures/entity/cow/moon_cow.png");
    }

    @Override
    public @NonNull MoonCowRenderState createRenderState() {
        return new MoonCowRenderState();
    }

    @Override
    public void extractRenderState(@NonNull MoonCow cow, @NonNull MoonCowRenderState state, float f) {
        super.extractRenderState(cow, state, f);
        //state.blockOnHead.submit(poseStack, Minecraft.getInstance().gameRenderer.getSubmitNodeStorage(), state.lightCoords, LivingEntityRenderer.getOverlayCoords(state, 0), state.outlineColor);
        this.resolver.update(state.blockOnHead, Blocks.GLASS.defaultBlockState(), BlockDisplayContext.create());
    }
}
