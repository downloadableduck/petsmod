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

package net.fabricmc.fabric.api.event;

import java.lang.annotation.*;

/**
 * Indicates that this {@link Event} is auto-invoking:
 * it calls the event callback implemented by a context parameter type automatically and without registration.
 *
 * <p>This means that this event can be listened to in two ways:
 * <ul>
 *     <li>If the consumer is the context parameter and it implements the callback, it will be automatically invoked, don't register manually.
 *     <li>Otherwise, there is no invocation and the listener needs manual registration as usual.
 * </ul>
 *
 * <p>Do note that there may be more than one context parameter.
 *
 * <p>A typical use case is feature augmentation, for example to expose raw clicks to slots.
 * The event callback has a slot parameter - the context parameter - and the event itself is carrying this annotation.
 * All the slot needs to receive slot clicks is to implement {@code SlotClickCallback} on itself.
 * It shouldn't do any explicit event registration like {@code SLOT_CLICK_EVENT.register(this::onSlotClick)},
 * otherwise it will see extraneous callback invocations.
 *
 * <p>In general, an auto-invoking event bridges the gap between the flexibility of an event with global reach,
 * and the convenience of implementing an interface that gets detected automatically.
 *
 * <p>This is a documentation-only annotation, the event factory has to implement the functionality explicitly by checking the parameter type and invoking it.
 * On top of adding this annotation, the event field or method should document which parameters are context parameters,
 * and under which circumstances they are invoked.
 */
// TODO: explore enforcing that auto-invoked listeners don't register themselves.
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.METHOD})
public @interface AutoInvokingEvent {
}
