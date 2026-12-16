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

package net.fabricmc.fabric.api.util;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;

/**
 * Represents a result of an event that controls execution of some action.
 */
public enum EventResult implements StringRepresentable {
    /**
     * Prevents further event handling, while allowing related action.
     */
    ALLOW("allow"),
    /**
     * Continues execution of further events.
     * In case of being returned by a final callback, it might either act the same as ALLOW
     * or execute additional logic to determine the outcome.
     */
    PASS("pass"),
    /**
     * Prevents further event handling, while also preventing related action.
     */
    DENY("deny");

    public static final Codec<EventResult> CODEC = StringRepresentable.fromEnum(EventResult::values);

    private final String name;

    EventResult(String name) {
        this.name = name;
    }

    /**
     * Checks whatever action should be allowed.
     *
     * @return true if it's allowed, otherwise false.
     */
    public boolean allowAction() {
        return this != DENY;
    }

    /**
     * Checks whatever action should be allowed, with custom return value for {@link EventResult#PASS}.
     *
     * @return true if it's allowed, otherwise false.
     */
    public boolean allowAction(boolean passResult) {
        return switch (this) {
            case PASS -> passResult;
            case ALLOW -> true;
            case DENY -> false;
        };
    }

    /**
     * Value of this enum as string.
     *
     * @return lowercase name of the value.
     */
    @Override
    public String getSerializedName() {
        return this.name;
    }
}
