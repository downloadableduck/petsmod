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
import com.jeff.pets.client.screen.buttons.DropDownButton;
import com.jeff.pets.client.screen.buttons.ExitButton;
import com.jeff.pets.client.screen.buttons.PanelButton;
import com.jeff.pets.client.screen.buttons.Type;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

public class KeyBindingsConfigScreen extends Screen {

    private final PetsConfigScreen screen;

    public KeyBindingsConfigScreen(PetsConfigScreen screen) {
        super(Component.empty());
        this.screen = screen;
    }

    @Override
    public void extractBackground(@NotNull GuiGraphicsExtractor extractor, int mouseX, int mouseY, float a) {
        super.extractBackground(extractor, mouseX, mouseY, a);
        Window window = Minecraft.getInstance().getWindow();
        extractor.pose().pushMatrix();
        PetsConfigScreen.renderBackground(extractor, this.screen.button.color);
        extractor.pose().popMatrix();
    }

    @Override
    public void init() {
        this.addRenderableWidget(new PanelButton(this.width / 2 - 35, 0, 70, 20, Component.translatable("message.pets-mod.screen.general"), (_) -> Minecraft.getInstance().gui.setScreen(this.screen), this.screen, () -> Minecraft.getInstance().gui.screen() instanceof PetsConfigScreen));
        this.addRenderableWidget(new PanelButton(this.width / 2 + 45, 0, 70, 20, Component.translatable("message.pets-mod.screen.other"), (_) -> Minecraft.getInstance().gui.setScreen(new OtherConfigScreen(this.screen)), this.screen, () -> Minecraft.getInstance().gui.screen() instanceof OtherConfigScreen));
        this.addRenderableWidget(new PanelButton(this.width / 2 - 115, 0, 70, 20, Component.translatable("message.pets-mod.screen.keybinding"), (_) -> {
        }, this.screen, () -> Minecraft.getInstance().gui.screen() instanceof KeyBindingsConfigScreen));
        this.addRenderableWidget(new ExitButton(this.screen, 10, 10, 80, 20));
        this.addRenderableWidget(new DropDownButton(this.screen, this.width / 2 - 40, this.height / 2, 80, 20, Component.translatable("message.pets-mod.screen.interact"), Type.KEYBIND, "interact"));
        this.addRenderableWidget(new DropDownButton(this.screen, this.width / 2 - 130, this.height / 2, 80, 20, Component.translatable("message.pets-mod.screen.pick-up"), Type.KEYBIND, "pick up"));
        this.addRenderableWidget(new DropDownButton(this.screen, this.width / 2 + 50, this.height / 2, 80, 20, Component.translatable("message.pets-mod.screen.sit"), Type.KEYBIND, "sit"));
    }
}
