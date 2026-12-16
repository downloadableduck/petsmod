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

package com.jeff.pets.client.rendering.custom.first.penguin;

import com.jeff.pets.PetsInitializer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class PenguinModel extends EntityModel<@NotNull PenguinRenderState> {

    public static final ModelLayerLocation PENGUIN_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(PetsInitializer.MOD_ID, "penguin"), "main");

    private final ModelPart body;
    private final ModelPart right_foot;
    private final ModelPart left_foot;
    private final ModelPart right_wing;
    private final ModelPart head;
    private final ModelPart left_wing;

    public PenguinModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.right_foot = root.getChild("right_foot");
        this.left_foot = root.getChild("left_foot");
        this.right_wing = root.getChild("right_wing");
        this.head = root.getChild("head");
        this.left_wing = root.getChild("left_wing");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -6.0F, -4.0F, 8.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 14.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

        PartDefinition right_foot = partdefinition.addOrReplaceChild("right_foot", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0F, 21.0F, -2.0F, 0.0F, 0.0F, 0.0F));

        right_foot.addOrReplaceChild("right_foot_r1", CubeListBuilder.create().texOffs(0, 32).addBox(-1.0F, -3.0F, -2.0F, 2.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, -1.5708F));

        PartDefinition left_foot = partdefinition.addOrReplaceChild("left_foot", CubeListBuilder.create(), PartPose.offset(-2.0F, 21.0F, -2.0F));

        left_foot.addOrReplaceChild("left_foot_r1", CubeListBuilder.create().texOffs(32, 0).addBox(-1.0F, -3.0F, -2.0F, 2.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, -1.5708F));

        PartDefinition right_wing = partdefinition.addOrReplaceChild("right_wing", CubeListBuilder.create(), PartPose.offsetAndRotation(4.5F, 8.0F, 0.5F, 0.0F, 1.5708F, 0.0F));

        right_wing.addOrReplaceChild("right_wing_r1", CubeListBuilder.create().texOffs(24, 20).addBox(-10.0F, -2.5F, -0.5F, 10.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

        partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 20).addBox(-5.5F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(12, 32).addBox(0.5F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.0F, -2.5F, 0.0F, 1.5708F, 0.0F));

        PartDefinition left_wing = partdefinition.addOrReplaceChild("left_wing", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.5F, 8.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

        left_wing.addOrReplaceChild("left_wing_r1", CubeListBuilder.create().texOffs(24, 27).addBox(-10.0F, -3.5F, -0.5F, 10.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

        partdefinition.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(32, 10).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 4.0F, 0.0F, 1.5708F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    public void setupAnim(PenguinRenderState state) {
        super.setupAnim(state);
        float flapAngle = (Mth.sin(state.flap) + 1.0F) * state.flapSpeed;
        this.head.xRot = state.xRot * ((float) Math.PI / 180F);
        float animationSpeed = state.walkAnimationSpeed;
        float animationPos = state.walkAnimationPos;
        this.right_foot.xRot = Mth.cos(animationPos * 0.6662F) * 1.4F * animationSpeed;
        this.left_foot.xRot = Mth.cos(animationPos * 0.6662F + (float) Math.PI) * 1.4F * animationSpeed;
        this.right_wing.xRot = flapAngle * 0.75f;
        this.left_wing.xRot = -flapAngle * 0.75f;
        this.body.zRot = Mth.cos(animationPos * 0.6662F) * 0.1F * animationSpeed;
        this.head.zRot = Mth.cos(animationPos * 0.6662F) * 0.1F * animationSpeed;
        if (state.isPassenger) {
            this.root.y += 3;
            this.right_foot.z -= 3;
            this.right_foot.y -= 4;
            this.right_foot.xRot = -1.6f;
            this.left_foot.z -= 3;
            this.left_foot.y -= 4;
            this.left_foot.xRot = -1.6f;
        }
        if (state.isBaby) {
            this.head.xScale = 1.5f;
            this.head.yScale = 1.5f;
            this.head.zScale = 1.5f;
        }
    }
}
