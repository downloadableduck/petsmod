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

package com.jeff.pets.client.screen;

import com.jeff.pets.client.PetsConfigScreen;
import com.jeff.pets.client.screen.buttons.*;
import com.mojang.blaze3d.Blaze3D;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

import java.net.URI;

import static com.jeff.pets.client.Central.CONFIG;

public class OtherConfigScreen extends Screen {

    private final PetsConfigScreen screen;

    public OtherConfigScreen(PetsConfigScreen screen) {
        super(Component.empty());
        this.screen = screen;
    }

    @Override
    public void extractBackground(@NotNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        Window window = Minecraft.getInstance().getWindow();
        graphics.pose().pushMatrix();
        super.extractBackground(graphics, mouseX, mouseY, a);
        PetsConfigScreen.renderBackground(graphics, this.screen.button.color);
        graphics.pose().popMatrix();
    }

    @Override
    public void init() {
        this.addRenderableWidget(new ExitButton(this.screen, 10, 10, 80, 20));
        this.addRenderableWidget(new BuyMeACoffeeButton(this.screen, this.getRectangle().right() - 90, this.getRectangle().bottom() - 25, 80, 20));
        this.addRenderableWidget(new PanelButton(this.width / 2 - 35, 0, 70, 20, Component.translatable("message.pets-mod.screen.general"), (_) -> Minecraft.getInstance().gui.setScreen(this.screen), this.screen, () -> Minecraft.getInstance().gui.screen() instanceof PetsConfigScreen));
        this.addRenderableWidget(new PanelButton(this.width / 2 + 45, 0, 70, 20, Component.translatable("message.pets-mod.screen.other"), (_) -> {
        }, this.screen, () -> Minecraft.getInstance().gui.screen() instanceof OtherConfigScreen));
        this.addRenderableWidget(new PanelButton(this.width / 2 - 115, 0, 70, 20, Component.translatable("message.pets-mod.screen.keybinding"), (_) -> Minecraft.getInstance().gui.setScreen(new KeyBindingsConfigScreen(this.screen)), this.screen, () -> false));
        this.addRenderableWidget(new ToggleButton(this.getRectangle().left() + 42, this.height / 2 + 40, Component.translatable("option.pets-mod.always-show-nametag"), (_) -> CONFIG.alwaysRenderNametag = !CONFIG.alwaysRenderNametag, () -> CONFIG.alwaysRenderNametag, this.screen, Component.translatable("message.pets-mod.screen.always-show-nametag")));
        this.addRenderableWidget(new ToggleButton(this.getRectangle().left() + 42, this.height / 2 - 40, Component.translatable("option.pets-mod.show-pet-hitboxes"), (_) -> CONFIG.renderPetHitbox = !CONFIG.renderPetHitbox, () -> CONFIG.renderPetHitbox, this.screen, Component.translatable("message.pets-mod.screen.render-pet-hitboxes")));
        this.addRenderableWidget(new ToggleButton(this.getRectangle().left() + 130, this.height / 2 + 40, Component.translatable("option.pets-mod.pet-wandering"), (_) -> CONFIG.wanderingEnabled = !CONFIG.wanderingEnabled, () -> CONFIG.wanderingEnabled, this.screen, Component.translatable("message.pets-mod.screen.wandering-enabled")));
        this.addRenderableWidget(new ToggleButton(this.getRectangle().left() + 130, this.height / 2 - 40, Component.translatable("option.pets-mod.ghost-hand-pets"), (_) -> CONFIG.hitThroughPets = !CONFIG.hitThroughPets, () -> CONFIG.hitThroughPets, this.screen, Component.translatable("message.pets-mod.screen.hit-through-pets")));
        this.addRenderableWidget(new ToggleButton(this.getRectangle().left() + 218, this.height / 2 - 40, Component.translatable("message.pets-mod.update-notifications"), (_) -> CONFIG.notifyForUpdates = !CONFIG.notifyForUpdates, () -> CONFIG.notifyForUpdates, this.screen, Component.translatable("message.pets-mod.screen.notify-updates")));
        this.addRenderableWidget(new ToggleButton(this.getRectangle().left() + 218, this.height / 2 + 40, Component.translatable("option.pets-mod.use-polished-theme"), (_) -> CONFIG.usePolishedTheme = !CONFIG.usePolishedTheme, () -> CONFIG.usePolishedTheme, this.screen, Component.translatable("message.pets-mod.new-and-improved")));
        this.addRenderableWidget(new BasicButton(this.screen, this.getRectangle().right() - 90, this.getRectangle().bottom() - 55, 80, 20, Component.translatable("link.pets-mod.report-issues"), (_) -> Blaze3D.openUri(URI.create("https://github.com/downloadableduck/petsmod/issues"))));
        this.addRenderableWidget(new BasicButton(this.screen, this.getRectangle().right() - 90, this.getRectangle().bottom() - 85, 80, 20, Component.translatable("link.pets-mod.browse-addons"), (_) -> Blaze3D.openUri(URI.create("https://modrinth.com/organization/pets"))));
        this.addRenderableWidget(new BasicButton(this.screen, this.getRectangle().right() - 90, this.getRectangle().bottom() - 115, 80, 20, Component.translatable("message.pets-mod.screen.tips"), (_) -> Minecraft.getInstance().gui.setScreen(new TipsScreen(this.screen))));
    }
}
