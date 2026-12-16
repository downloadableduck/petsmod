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
import com.jeff.pets.client.screen.buttons.BasicButton;
import com.jeff.pets.client.screen.buttons.ExitButton;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

import java.net.URI;

import static com.mojang.blaze3d.Blaze3D.openUri;

public class TipsScreen extends Screen {

    private final PetsConfigScreen screen;

    public TipsScreen(PetsConfigScreen screen) {
        super(Component.empty());
        this.screen = screen;
    }

    @Override
    public void extractBackground(@NotNull GuiGraphicsExtractor extractor, int mouseX, int mouseY, float a) {
        extractor.pose().pushMatrix();
        super.extractBackground(extractor, mouseX, mouseY, a);
        Window window = Minecraft.getInstance().getWindow();
        extractor.blit(RenderPipelines.GUI_TEXTURED, Utils.withModNamespace("textures/gui/background.png"), 0, 0, 0, 0, window.getGuiScaledWidth(), window.getGuiScaledHeight(), 128, 128, 128, 128);
        PetsConfigScreen.renderBackground(extractor, this.screen.button.color);
        extractor.pose().popMatrix();
    }

    @Override
    public void init() {
        this.addRenderableWidget(new ExitButton(this.screen, 10, 10, 80, 20, (_) -> Minecraft.getInstance().gui.setScreen(new OtherConfigScreen(this.screen))));
        Component component = Component.translatable("message.pets-mod.tips-text");
        this.addRenderableWidget(new BasicButton(this.screen, 40, 40, this.width - 40 * 2, this.height - 40 * 2, component, (_) -> openUri(URI.create("https://www.youtube.com/watch?v=dQw4w9WgXcQ"))));
    }
}
