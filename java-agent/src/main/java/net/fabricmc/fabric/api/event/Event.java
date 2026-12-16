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

import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.ApiStatus;

/**
 * Base class for Fabric's event implementations.
 *
 * @param <T> The listener type.
 * @see EventFactory
 */
@ApiStatus.NonExtendable // Should only be extended by fabric API.
public abstract class Event<T> {
    /**
     * The identifier of the default phase.
     * Have a look at {@link EventFactory#createWithPhases} for an explanation of event phases.
     */
    public static final Identifier DEFAULT_PHASE = Identifier.fromNamespaceAndPath("fabric", "default");
    /**
     * The invoker field. This should be updated by the implementation to
     * always refer to an instance containing all code that should be
     * executed upon event emission.
     */
    protected volatile T invoker;

    /**
     * Returns the invoker instance.
     *
     * <p>An "invoker" is an object which hides multiple registered
     * listeners of type T under one instance of type T, executing
     * them and leaving early as necessary.
     *
     * @return The invoker instance.
     */
    public final T invoker() {
        return invoker;
    }

    /**
     * Register a listener to the event, in the default phase.
     * Have a look at {@link #addPhaseOrdering} for an explanation of event phases.
     *
     * @param listener The desired listener.
     */
    public abstract void register(T listener);

    /**
     * Register a listener to the event for the specified phase.
     * Have a look at {@link EventFactory#createWithPhases} for an explanation of event phases.
     *
     * @param phase    Identifier of the phase this listener should be registered for. It will be created if it didn't exist yet.
     * @param listener The desired listener.
     */
    public void register(Identifier phase, T listener) {
        // This is done to keep compatibility with existing Event subclasses, but they should really not be subclassing Event.
        register(listener);
    }

    /**
     * Request that listeners registered for one phase be executed before listeners registered for another phase.
     * Relying on the default phases supplied to {@link EventFactory#createWithPhases} should be preferred over manually
     * registering phase ordering dependencies.
     *
     * <p>Incompatible ordering constraints such as cycles will lead to inconsistent behavior:
     * some constraints will be respected and some will be ignored. If this happens, a warning will be logged.
     *
     * @param firstPhase  The identifier of the phase that should run before the other. It will be created if it didn't exist yet.
     * @param secondPhase The identifier of the phase that should run after the other. It will be created if it didn't exist yet.
     */
    public void addPhaseOrdering(Identifier firstPhase, Identifier secondPhase) {
        // This is not abstract to avoid breaking existing Event subclasses, but they should really not be subclassing Event.
    }
}
