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
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

import static com.jeff.pets.PetsInitializer.MOD_ID;

public class DropDownButton extends Button {

    private final PetsConfigScreen screen;
    private final Type type;
    private final String name;
    public boolean opened = false;

    public DropDownButton(PetsConfigScreen screen, int x, int y, int width, int height, MutableComponent component, Type type, String name) {
        super(x, y, width, height, component, (_) -> {
        }, Supplier::get);
        this.screen = screen;
        this.type = type;
        this.name = name;
    }

    @Override
    protected void extractContents(@NotNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        if (this.opened) {
            DropdownMenu menu = this.screen.getCorrectMenuForCase(this.type);
            menu.name = this.name;
            menu.extractRenderState(graphics, mouseX, mouseY, this.getX(), this.getY() - 15);
            this.screen.searchBox.setVisible(true);
        } else {
            this.screen.searchBox.setVisible(false);
        }
        Identifier id = this.isHovered() ? Identifier.fromNamespaceAndPath(MOD_ID, Theme.getTheme().toString() + "/dark_button_highlighted") : Identifier.fromNamespaceAndPath(MOD_ID, Theme.getTheme().toString() + "/dark_button");
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, id, this.getX(), this.getY(), this.width, this.height, screen.button.color);
        graphics.text(screen.getFont(), this.message, this.getX() + this.width / 2 - this.screen.getFont().width(this.message) / 2, this.getY() + 6, this.screen.button.color);
    }

    @Override
    public void onPress(@NotNull InputWithModifiers input) {
        this.opened = !this.opened;
    }
}
