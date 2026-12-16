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
import com.jeff.pets.client.Utils;
import com.jeff.pets.client.enums.Theme;
import com.jeff.pets.client.network.NetworkManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

import static com.jeff.pets.client.Central.CONFIG;

public class ToggleButton extends Button {

    private final Font font;
    private final PetsConfigScreen screen;
    private final Supplier<Boolean> toggle;

    public ToggleButton(int x, int y, Component message, OnPress onPress, Supplier<Boolean> bool, PetsConfigScreen screen, Component tooltip) {
        super(x, y, 32, 16, message, onPress, Supplier::get);
        this.toggle = bool;
        this.screen = screen;
        this.font = screen.getFont();
        this.setTooltip(Tooltip.create(tooltip));
    }

    @Override
    protected void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, this.getTexture(), this.getX(), this.getY(), this.width, this.height, this.screen.button.color);
        String[] strings = this.message.getString().split("\n");
        int y = this.getY() - (this.font.lineHeight - this.width) - 10;
        for (String string : strings) {
            y += this.font.lineHeight;
            graphics.text(this.font, string, this.getX() + this.width / 2 - this.font.width(string) / 2, y, this.screen.button.color);
        }
    }

    public Identifier getTexture() {
        if (this.toggle() && !this.isHovered()) {
            return Utils.withModNamespace(Theme.getTheme().toString() + "/toggle_on");
        } else if (this.toggle() && this.isHovered()) {
            return Utils.withModNamespace(Theme.getTheme().toString() + "/toggle_on_highlighted");
        } else if (!this.toggle() && !this.isHovered()) {
            return Utils.withModNamespace(Theme.getTheme().toString() + "/toggle_off");
        } else if (!this.toggle() && this.isHovered()) {
            return Utils.withModNamespace(Theme.getTheme().toString() + "/toggle_off_highlighted");
        }
        return Utils.withModNamespace(Theme.getTheme().toString() + "/toggle_on");
    }

    @Override
    public void onPress(@NotNull InputWithModifiers input) {
        super.onPress(input);
        //this.toggle = !this.toggle;
        if (Minecraft.getInstance().player != null) {
            NetworkManager.get().broadcastGeneral(Minecraft.getInstance().player.getStringUUID(), CONFIG.petOn, CONFIG.activePet, Utils.getActivePetName(), Utils.getActivePetSkin(), CONFIG.isBaby, CONFIG.wanderingEnabled);
        }
    }

    private boolean toggle() {
        return this.toggle.get();
    }
}
