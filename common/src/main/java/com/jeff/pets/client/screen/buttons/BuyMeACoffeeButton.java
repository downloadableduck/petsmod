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

package com.jeff.pets.client.screen.buttons;

import com.jeff.pets.client.PetsConfigScreen;
import com.jeff.pets.client.enums.Theme;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.net.URI;
import java.util.function.Supplier;

import static com.jeff.pets.PetsInitializer.MOD_ID;
import static com.mojang.blaze3d.Blaze3D.openUri;
import static net.minecraft.util.Util.getPlatform;

public class BuyMeACoffeeButton extends Button {
    private final PetsConfigScreen screen;

    public BuyMeACoffeeButton(PetsConfigScreen screen, int x, int y, int width, int height) {
        super(x, y, width, height, Component.translatable("message.pets-mod.screen.donate"), (_ -> openUri(URI.create("https://buymeacoffee.com/downloadableduck"))), Supplier::get);
        this.screen = screen;
    }

    @Override
    protected void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        Identifier id = this.isHovered() ? Identifier.fromNamespaceAndPath(MOD_ID, Theme.getTheme().toString() + "/dark_button_highlighted") : Identifier.fromNamespaceAndPath(MOD_ID, Theme.getTheme().toString() + "/dark_button");
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, id, this.getX(), this.getY(), this.width, this.height, screen.button.color);
        graphics.text(screen.getFont(), this.message, this.getX() + 20, this.getY() + 6, this.screen.button.color);
    }
}
