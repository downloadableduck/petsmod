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

package com.jeff.pets.client.rendering.custom.aquatic.koi;

import com.jeff.pets.client.rendering.custom.PetRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class KoiModel extends EntityModel<@NotNull PetRenderState> {
    private final ModelPart body;
    private final ModelPart tail_fin;

    public KoiModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.tail_fin = this.body.getChild("tail_fin");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 20.0F, -7.0F));

        body.addOrReplaceChild("top_fin", CubeListBuilder.create().texOffs(16, 26).addBox(4.0F, -6.0F, -6.0F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, 0.0F, 8.0F));

        PartDefinition left_hind_fin = body.addOrReplaceChild("left_hind_fin", CubeListBuilder.create(), PartPose.offset(4.0F, 0.0F, 2.0F));

        left_hind_fin.addOrReplaceChild("left_hind_fin_r1", CubeListBuilder.create().texOffs(24, 26).addBox(0.6F, 0.0F, 0.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 0.0F, 6.0F, 0.0F, 0.0F, -0.6981F));

        PartDefinition right_hind_fin = body.addOrReplaceChild("right_hind_fin", CubeListBuilder.create(), PartPose.offset(4.0F, 0.0F, 2.0F));

        right_hind_fin.addOrReplaceChild("right_hind_fin_r1", CubeListBuilder.create().texOffs(24, 28).addBox(0.0F, 0.0F, 0.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 6.0F, 0.0F, 0.0F, 0.829F));

        PartDefinition left_fin = body.addOrReplaceChild("left_fin", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        left_fin.addOrReplaceChild("left_fin_r1", CubeListBuilder.create().texOffs(16, 22).addBox(-1.4F, 0.0F, -2.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 0.0F, 2.0F, 0.0F, 0.0F, -0.6981F));

        PartDefinition right_fin = body.addOrReplaceChild("right_fin", CubeListBuilder.create(), PartPose.offset(-4.0F, 0.0F, 2.0F));

        right_fin.addOrReplaceChild("right_fin_r1", CubeListBuilder.create().texOffs(16, 18).addBox(-2.6F, 0.0F, -2.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6109F));

        body.addOrReplaceChild("tail_fin", CubeListBuilder.create().texOffs(0, 18).addBox(0.0F, -8.0F, -2.0F, 0.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 14.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(PetRenderState state) {
        super.setupAnim(state);
        this.body.yRot = -1.0f * 0.25F * Mth.sin(1.0f * 0.6F * state.ageInTicks);
        this.tail_fin.yRot = -this.body.yRot * 1.75f;
    }
}
