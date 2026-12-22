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

package com.jeff.pets.client;

import com.jeff.pets.client.enums.*;
import com.jeff.pets.client.network.NetworkManager;
import com.jeff.pets.client.screen.KeyBindingsConfigScreen;
import com.jeff.pets.client.screen.OtherConfigScreen;
import com.jeff.pets.client.screen.buttons.*;
import com.jeff.pets.mob.AbstractPet;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.social.EntityPortraitWidget;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

import static com.jeff.pets.client.Central.CONFIG;

public class PetsConfigScreen extends Screen {

    public final String entityName;
    public float ticks;
    public NametagButton button;
    public boolean closing = false;
    public AbstractPet entity;
    public DropdownMenu dropdownMenu;
    public DropDownButton petsButton;
    public SearchBox searchBox;

    public PetsConfigScreen() {
        super(Component.empty());
        ticks = 0;
        if (Minecraft.getInstance().level != null) {
            entity = Utils.getLocalActivePet();
            if (entity != null) {
                entity.setOwner(Minecraft.getInstance().player);
            }
        }
        this.entityName = Utils.getActivePetName();
        this.searchBox = new SearchBox(this.getFont(), Component.empty());
    }

    public static void extractEntityInInventoryFollowsMouse(GuiGraphicsExtractor graphics, int x0, int y0, int x1, int y1, int size, float offsetY, float mouseX, float mouseY, LivingEntity entity) {
        float centerX = (float) (x0 + x1) / 2.0F;
        float centerY = (float) (y0 + y1) / 2.0F;
        float xAngle = (float) Math.atan((centerX - mouseX) / 40.0F);
        float yAngle = (float) Math.atan((centerY - mouseY) / 40.0F);
        renderEntityInInventoryFollowsAngle(graphics, x0, y0, x1, y1, size, offsetY, xAngle, yAngle, entity);
    }

    public static void renderEntityInInventoryFollowsAngle(GuiGraphicsExtractor graphics, int x0, int y0, int x1, int y1, int size, float offsetY, float xAngle, float yAngle, LivingEntity entity) {
        Quaternionf rotation = (new Quaternionf()).rotateZ((float) Math.PI);
        Quaternionf xRotation = (new Quaternionf()).rotateX(yAngle * 20.0F * ((float) Math.PI / 180F));
        rotation.mul(xRotation);
        EntityRenderState renderState = EntityPortraitWidget.extractRenderState(entity);
        if (renderState instanceof LivingEntityRenderState livingRenderState) {
            livingRenderState.bodyRot = 180.0F + xAngle * 20.0F;
            livingRenderState.yRot = xAngle * 20.0F;
            if (livingRenderState.pose != Pose.FALL_FLYING) {
                livingRenderState.xRot = -yAngle * 20.0F;
            } else {
                livingRenderState.xRot = 0.0F;
            }

            livingRenderState.boundingBoxWidth /= livingRenderState.scale;
            livingRenderState.boundingBoxHeight /= livingRenderState.scale;
            livingRenderState.scale = 1.0F;
        }

        Vector3f translation = new Vector3f(0.0F, renderState.boundingBoxHeight / 2.0F + offsetY, 0.0F);
        graphics.entity(renderState, (float) size, translation, rotation, xRotation, x0, y0, x1, y1);
    }

    public static void renderBackground(GuiGraphicsExtractor extractor, int color) {
        Window window = Minecraft.getInstance().getWindow();
        extractor.blit(GuiPipeline.TEXTURED, Utils.withModNamespace("textures/gui/background_" + Theme.getTheme().toString() + ".png"), 0, 0, 0, 0, window.getGuiScaledWidth(), window.getGuiScaledHeight(), 864, 360, 864, 360, color);
    }

    @Override
    public void extractBackground(@NotNull GuiGraphicsExtractor graphics) {
        float duration = (float) 4 / 20;
        float delta = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaTicks();
        if (!this.closing) {
            ticks = Math.min(1.0f, ticks + (delta * duration));
        } else {
            ticks = Math.min(1.0f, ticks + (delta - duration));
        }

        if (this.closing && this.ticks <= 0) {
            this.onActualClose();
        }
        int alpha = (int) (ticks * 255);

        int color = (alpha << 24) | 0xFFFFFF;
        if (this.button != null) {
            this.button.color = color;
        }
        super.extractBackground(graphics);
        Window window = Minecraft.getInstance().getWindow();
        int xo = this.width / 2;
        int yo = this.height / 2;
        int size = 0;
        if (this.entity != null) {
            size = (int) (75 / Math.max(0.01, this.entity.getBoundingBox().getSize()));
        }
        int boxSize = 250;
        int x = ((this.width - font.width(CONFIG.activePet)) - (this.width / 2));
        int y = this.height - this.font.lineHeight - 15;
        //this.panorama.extractRenderState(graphics, this.width, this.height, true);
        renderBackground(graphics, color);
        graphics.text(this.font, Component.translatable("message.pets-mod.screen.your-selected-pet-is"), (this.width - font.width(Component.translatable("message.pets-mod.screen.your-selected-pet-is"))) / 2, this.height - this.font.lineHeight - 35, color);
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y);
        graphics.pose().scale(2);
        graphics.text(this.font, Component.nullToEmpty(Utils.capitalize(CONFIG.activePet).replaceAll("_", " ")), 0, 0, color);
        graphics.pose().popMatrix();
        if (entity != null) {
            try {
                if (CONFIG.petOn)
                    extractEntityInInventoryFollowsMouse(graphics, xo - boxSize, yo - boxSize, xo + boxSize, yo + boxSize, size, 0.0625F, 30, 120, entity);
            } catch (Exception ignored) {
            }
        } else {
            Component component = Component.translatable("message.pets-mod.screen.could-not-load-pet").withStyle(ChatFormatting.RED);
            graphics.text(Minecraft.getInstance().font, component, this.width / 2 - this.font.width(component) / 2, this.height / 2, color);
        }
    }

    @Override
    public void init() {
        int fontWidth = font.width(CONFIG.activePet) * 2;
        int width = this.width / 2;
        int height = this.height - this.font.lineHeight - 15;
        this.button = this.addRenderableWidget(new NametagButton(this.width, this.height - 212, this.minecraft.font, this.minecraft.font.width("1") * 16, this.minecraft.font.lineHeight, Component.nullToEmpty(this.entityName)));
        this.addRenderableWidget(new DropDownButton(this, width - (fontWidth / 2) - 10 - 80, height - 3, 80, 20, Component.translatable("message.pets-mod.screen.switch-skin"), Type.SKIN, null));
        this.petsButton = this.addRenderableWidget(new DropDownButton(this, width + (fontWidth / 2) + 10, height - 3, 80, 20, Component.translatable("message.pets-mod.screen.change"), Type.PET, null));
        this.addRenderableWidget(new ToggleButton(this.width - 42, this.height / 2 - 40, Component.translatable("message.pets-mod.screen.pet-on"), (_) -> {
            CONFIG.petOn = !CONFIG.petOn;
            NetworkManager.get().broadcastTogglePet(Objects.requireNonNull(Minecraft.getInstance().player).getStringUUID(), Utils.getActivePetName(), CONFIG.petOn);
        }, () -> CONFIG.petOn, this, Component.translatable("message.pets-mod.screen.pet-on-tooltip")));
        this.addRenderableWidget(new ToggleButton(this.width - 42, this.height / 2 + 40, Component.translatable("message.pets-mod.screen.baby"), (_) -> {
            CONFIG.isBaby = !CONFIG.isBaby;
            NetworkManager.get().broadcastToggleBaby(Objects.requireNonNull(Minecraft.getInstance().player).getStringUUID(), CONFIG.isBaby);
        }, () -> CONFIG.isBaby, this, Component.translatable("message.pets-mod.screen.is-baby-tooltip")));
        this.addRenderableWidget(new PanelButton(this.width / 2 - 35, 0, 70, 20, Component.translatable("message.pets-mod.screen.general"), (_) -> {

        }, this, () -> Minecraft.getInstance().gui.screen() instanceof PetsConfigScreen));
        this.addRenderableWidget(new PanelButton(this.width / 2 + 45, 0, 70, 20, Component.translatable("message.pets-mod.screen.other"), (_) -> Minecraft.getInstance().gui.setScreen(new OtherConfigScreen(this)), this, () -> Minecraft.getInstance().gui.screen() instanceof OtherConfigScreen));
        this.addRenderableWidget(new PanelButton(this.width / 2 - 115, 0, 70, 20, Component.translatable("message.pets-mod.screen.keybinding"), (_) -> Minecraft.getInstance().gui.setScreen(new KeyBindingsConfigScreen(this)), this, () -> false));
        this.addRenderableWidget(new ExitButton(this, 10, 10, 80, 20));
        this.addRenderableWidget(this.searchBox);
    }

    @Override
    public void onClose() {
        if (!this.closing) {
            this.closing = true;
            return;
        }
        this.onActualClose();
    }

    public DropdownMenu getDropDownMenu() {
        EnumImpl enu = switch (CONFIG.activePet) {
            case "duck" -> DuckSkins.mallard;
            case "cat" -> CatSkins.black;
            case "racoon" -> RacoonSkins.normal;
            case "sheep" -> SheepSkins.white;
            case "axolotl" -> AxolotlSkins.gold;
            case "camel" -> CamelSkins.camel;
            case "chicken" -> ChickenSkins.temperate;
            case "creeper", "nerd_creeper", "smiling_creeper" -> CreeperSkins.normal;
            case "copper_golem" -> CopperGolemSkins.unoxidized;
            case "cow" -> CowSkins.temperate;
            case "frog" -> FrogSkins.temperate;
            case "horse" -> HorseSkins.white;
            case "parrot" -> ParrotSkins.green;
            case "pig" -> PigSkins.temperate;
            case "rabbit" -> RabbitSkins.black;
            case "snow_golem" -> SnowGolemSkins.pumpkin_on;
            case "squid" -> SquidSkins.squid;
            case "strider" -> StriderSkins.warm;
            case "villager" -> VillagerSkins.unemployed;
            case "mooshroom" -> MooshroomSkins.red;
            case "bee" -> BeeSkins.happy;
            case "fox" -> FoxSkins.red;
            case "llama" -> LlamaSkins.brown;
            case "nautilus" -> NautilusSkins.nautilus;
            case "panda" -> PandaSkins.normal;
            case "piglin" -> PiglinSkins.piglin;
            case "wolf" -> WolfSkins.pale;
            case "hoglin" -> HoglinSkins.hoglin;
            case "magma_cube", "slime", "tropical_slime" -> SlimeLikeSkins.large;
            case "zombie_villager" -> ZombieVillagerSkins.unemployed;
            case "wither" -> WitherSkins.normal;
            case "dumbo_octopus" -> DumboOctopusSkins.yellow;
            case "traitor" -> TraitorSkins.plains;
            case "shulker" -> ShulkerSkins.normal;
            case null, default -> BlankEnum.no_skins_are_available;
        };
        return new DropdownMenu(this, this.convertToList(enu), Type.SKIN);
    }

    public DropdownMenu getPetsMenu() {
        DropdownMenu menu = new DropdownMenu(this, this.convertToList(PetList.duck), Type.PET);
        this.dropdownMenu = menu;
        return menu;
    }

    public DropdownMenu getKeyBindingMenu() {
        return new DropdownMenu(this, this.convertToList(Action.Right_Click), Type.KEYBIND);
    }

    public DropdownMenu getCorrectMenuForCase(Type type) {
        if (type == Type.SKIN) {
            return getDropDownMenu();
        } else if (type == Type.PET) {
            return this.getPetsMenu();
        }
        return this.getKeyBindingMenu();
    }

    @Override
    public void tick() {
        if (this.entity == null) return;
        this.entity.tick();
        this.entity.walkAnimation.setSpeed(0.3f);
        super.tick();
    }

    public ArrayList<String> convertToList(EnumImpl enumImpl) {
        ArrayList<String> values = new ArrayList<>();
        Arrays.stream(((Enum<?>) enumImpl).getClass().getEnumConstants()).forEach((string) -> values.add(string.name()));
        return values;
    }

    public void onActualClose() {
        super.onClose();
        Central.get().saveConfig();
        this.searchBox.setVisible(false);
    }

    @Override
    public boolean mouseScrolled(double x, double y, double scrollX, double scrollY) {
        boolean bl = super.mouseScrolled(x, y, scrollX, scrollY);
        this.getPetsMenu().onScroll(scrollY < 0);
        this.getDropDownMenu().onScroll(scrollY < 0);
        return bl;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
