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

package com.jeff.pets.client.rendering;

import com.jeff.pets.client.Utils;
import com.jeff.pets.client.rendering.hats.*;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.util.FormattedCharSequence;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.jspecify.annotations.NonNull;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.temporal.TemporalAdjusters;
import java.util.Locale;

public class SantaHatLayer<S extends LivingEntityRenderState, R extends EntityModel<? super S>> extends RenderLayer<S, R> {

    private static final float HAT_RIM_SIZE = 8.0F / 16.0F;
    private static final float HAT_BOTTOM_OFFSET = 2.0F / 16.0F;

    private final SantaHatModel santaHat;
    private final NewYearsHatThingyModel newYearsHat;
    private final BirthdayPartyHatModel birthdayPartyHat;
    private final EggHatModel eggHat;
    private final TurkeyHatModel turkeyHat;
    private final PumpkinHatModel pumpkinHat;

    public SantaHatLayer(RenderLayerParent<S, R> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        this.santaHat = new SantaHatModel(context.bakeLayer(SantaHatModel.LAYER_LOCATION));
        this.newYearsHat = new NewYearsHatThingyModel(context.bakeLayer(NewYearsHatThingyModel.LAYER_LOCATION));
        this.birthdayPartyHat = new BirthdayPartyHatModel(context.bakeLayer(BirthdayPartyHatModel.LAYER_LOCATION));
        this.eggHat = new EggHatModel(context.bakeLayer(EggHatModel.LAYER_LOCATION));
        this.turkeyHat = new TurkeyHatModel(context.bakeLayer(TurkeyHatModel.LAYER_LOCATION));
        this.pumpkinHat = new PumpkinHatModel(context.bakeLayer(PumpkinHatModel.LAYER_LOCATION));
    }

    @Override
    public void submit(@NonNull PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, S state, float yRot, float xRot) {
        Identifier id;

        PoseStack probe = new PoseStack();
        Vector3f scratch = new Vector3f();
        Matrix4f[] bestTransform = new Matrix4f[1];
        ModelPart.Cube[] bestCube = new ModelPart.Cube[1];
        float[] bestScore = {Float.NEGATIVE_INFINITY};

        this.getParentModel().root().visit(probe, (pose, path, cubeIndex, cube) -> {
            float width = cube.maxX - cube.minX;
            float height = cube.maxY - cube.minY;
            float depth = cube.maxZ - cube.minZ;
            float volume = width * height * depth;
            if (volume <= 0.0F) {
                return;
            }

            String partName = path.substring(path.lastIndexOf('/') + 1).toLowerCase(Locale.ROOT);
            float score;
            if (partName.equals("head")) {
                score = 1_000_000.0F + volume;
            } else if (partName.contains("head")) {
                score = 100_000.0F + volume;
            } else {
                float topY = Float.POSITIVE_INFINITY;
                for (int i = 0; i < 8; i++) {
                    float x = (i & 1) == 0 ? cube.minX : cube.maxX;
                    float y = (i & 2) == 0 ? cube.minY : cube.maxY;
                    float z = (i & 4) == 0 ? cube.minZ : cube.maxZ;
                    topY = Math.min(topY, pose.pose().transformPosition(x / 16.0F, y / 16.0F, z / 16.0F, scratch).y);
                }
                score = -topY * 100.0F + volume;
            }

            if (score > bestScore[0]) {
                bestScore[0] = score;
                bestTransform[0] = new Matrix4f(pose.pose()).determineProperties();
                bestCube[0] = cube;
            }
        });

        ModelPart.Cube cube = bestCube[0];
        if (cube == null) {
            return;
        }

        poseStack.pushPose();
        poseStack.mulPose(bestTransform[0]);

        float pixelThing = 1F /16F;

        float headWidth = (cube.maxX - cube.minX) / 16.0F;
        float headHeight = (cube.maxY - cube.minY) / 16F;
        float headDepth = (cube.maxZ - cube.minZ) / 16.0F;
        float hatScale = Math.max(0.2F, Math.min(2.0F, (float) Math.sqrt(headWidth * headDepth) / HAT_RIM_SIZE));
        float centerX = (cube.minX + cube.maxX) / 32.0F;
        float centerZ = (cube.minZ + cube.maxZ) / 32.0F;
        float topY = cube.minY / 16.0F;

        poseStack.translate(centerX, (topY - HAT_BOTTOM_OFFSET * hatScale) + (1.99f * pixelThing), centerZ);
        poseStack.scale(hatScale + (2.01F * pixelThing), hatScale, hatScale + (2.01F * pixelThing));
        if (SpecialDates.isChristmas()) {
            id = Utils.withModNamespace("textures/entity/hat/santa_hat.png");
            submitNodeCollector.submitModel(this.santaHat, state, poseStack, id, lightCoords, OverlayTexture.NO_OVERLAY, 0);
        }
        else if (SpecialDates.isNewYears()) {
            id = Utils.withModNamespace("textures/entity/hat/new_years_hat.png");
            submitNodeCollector.submitModel(this.newYearsHat, state, poseStack, id, lightCoords, OverlayTexture.NO_OVERLAY, 0);
            int pos = 0;
            poseStack.scale(0.1f, 0.1f, 0.1f);
            poseStack.translate(-centerX / 2, 0, 0);

            for (int i : SpecialDates.getYear()) {
                pos++;
                int width = Minecraft.getInstance().font.width(String.valueOf(LocalDateTime.now().getYear()));
                int height = Minecraft.getInstance().font.lineHeight;
                int position = pos * 6;
                submitNodeCollector.submitText(poseStack, centerX  - (width / 2F) + position - 6, height - 25, FormattedCharSequence.forward(String.valueOf(i), Style.EMPTY), true, Font.DisplayMode.NORMAL, lightCoords, SpecialDates.getColor(i), 0, OverlayTexture.NO_OVERLAY);
            }
        } else if (SpecialDates.isThanksgiving()) {
            id = Utils.withModNamespace("textures/entity/hat/turkey.png");
            submitNodeCollector.submitModel(this.turkeyHat, state, poseStack, id, lightCoords, OverlayTexture.NO_OVERLAY, 0);
        } else if (SpecialDates.isPetsModBirthday()) {
            poseStack.translate(0, -1 * pixelThing, 0);
            submitNodeCollector.submitModel(this.birthdayPartyHat, state, poseStack, SpecialDates.getPartyHatForBirthday(), lightCoords, OverlayTexture.NO_OVERLAY, 0);
        } else if (SpecialDates.isEaster()) {
            id = Utils.withModNamespace("textures/entity/hat/egg.png");
            poseStack.scale(0.5f, 0.5f, 0.5f);
            submitNodeCollector.submitModel(this.eggHat, state, poseStack, id, lightCoords, OverlayTexture.NO_OVERLAY, 0);
        } else if (SpecialDates.isHalloween()) {
            id = Utils.withModNamespace("textures/entity/hat/pumpkin.png");
            poseStack.scale((headWidth / (8f / pixelThing)), (headHeight / (8f / pixelThing)), (headDepth / (8f / pixelThing)));
            submitNodeCollector.submitModel(this.pumpkinHat, state, poseStack, id, lightCoords, OverlayTexture.NO_OVERLAY, 0);
        }
        poseStack.popPose();
    }

    static class SpecialDates {
        public static boolean isChristmas() {
            LocalDateTime time = LocalDateTime.now();
            return time.getMonthValue() == 12 && time.getDayOfMonth() == 25;
        }

        public static boolean isNewYears() {
            LocalDateTime time = LocalDateTime.now();
            return time.getMonthValue() == 12 && time.getDayOfMonth() == 31;
        }

        public static boolean isThanksgiving() {
            LocalDateTime date = LocalDateTime.now();
            LocalDateTime thanksgiving = date.with(TemporalAdjusters.dayOfWeekInMonth(4, DayOfWeek.THURSDAY));
            return date.getDayOfYear() == thanksgiving.getDayOfYear();
        }

        public static boolean isPetsModBirthday() {
            LocalDateTime date = LocalDateTime.now();
            return date.getMonth() == Month.MARCH && date.getDayOfMonth() == 6;
        }

        public static Identifier getPartyHatForBirthday() {
            String prefix = "textures/entity/hat/party/";
            int year = LocalDateTime.now().getYear();
            String color = switch(year % 5) {
                case 0 -> "blue";
                case 1 -> "green";
                case 2 -> "orange";
                case 3 -> "purple";
                case 4 -> "red";
                default -> throw new IllegalStateException("Unexpected value: " + year % 5);
            };
            return Utils.withModNamespace(prefix + color + ".png");
        }

        public static boolean isEaster() {
            LocalDateTime date = LocalDateTime.now();
            int year = date.getYear();
            int a = year % 19;
            int b = year / 100;
            int c = year % 100;
            int d = b / 4;
            int e = b % 4;
            int f = (b + 8) / 25;
            int g = (b - f + 1) / 3;
            int h = (19 * a + b - d - g + 15) % 30;
            int i = c / 4;
            int k = c % 4;
            int l = (32 + 2 * e + 2 * i - h - k) % 7;
            int m = (a + 11 * h + 22 * l) / 451;
            int month = (h + l - 7 * m + 114) / 31;
            int day = ((h + l - 7 * m + 114) % 31) + 1;

            return date.getMonthValue() == month && date.getDayOfMonth() == day;
        }

        public static boolean isHalloween() {
            LocalDateTime date = LocalDateTime.now();
            return date.getMonth() == Month.OCTOBER && date.getDayOfMonth() == 31;
        }

        public static boolean isAprilFools() {
            LocalDateTime date = LocalDateTime.now();
            return date.getMonth() == Month.APRIL && date.getDayOfMonth() == 1;
        }

        public static int[] getYear() {
            int year = LocalDateTime.now().getYear();
            int thousands = (year / 1000) % 10;
            int hundreds = (year / 100) % 10;
            int tens = (year / 10) % 10;
            int ones = year % 10;

            return new int[]{thousands, hundreds, tens, ones + 1};
        }

        public static int getColor(int i) {
            int[] palette = {
                    0xFFFF5555,
                    0xFFFFAA00,
                    0xFFFFFF55,
                    0xFF55FF55,
                    0xFF55FFFF,
                    0xFF5555FF,
                    0xFFFF55FF
            };

            int year = LocalDateTime.now().getYear() + 1;
            int index = Math.floorMod(i + year, palette.length);
            return palette[index];
        }
    }
}
