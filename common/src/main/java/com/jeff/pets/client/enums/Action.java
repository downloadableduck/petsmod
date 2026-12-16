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

package com.jeff.pets.client.enums;

import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public enum Action implements EnumImpl {
    Off(() -> false),
    Right_Click(() -> {
        if (shouldReturn()) return false;
        boolean isRightPressed = Minecraft.getInstance().options.keyUse.isDown();
        return isRightPressed && Objects.requireNonNull(Minecraft.getInstance().player).getItemInHand(InteractionHand.MAIN_HAND).isEmpty();
    }),
    Right_Click_and_Jump(() -> {
        if (shouldReturn()) return false;
        return Right_Click.isDown() && !Objects.requireNonNull(Minecraft.getInstance().player).onGround();
    }),
    Right_click_and_Sneak(() -> {
        if (shouldReturn()) return false;
        return Right_Click.isDown() && Objects.requireNonNull(Minecraft.getInstance().player).isShiftKeyDown();
    });
    private final Supplier<Boolean> bl;

    Action(Supplier<Boolean> bl) {
        this.bl = bl;
    }

    public static boolean shouldReturn() {
        return Minecraft.getInstance().player == null;
    }

    public boolean isDown() {
        return bl.get();
    }

    @Override
    public List<Enum<?>> getAllValues() {
        return List.of(Action.values());
    }
}
