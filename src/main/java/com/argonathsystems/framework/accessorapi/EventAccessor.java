package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.event.AccessorEvent;

import java.util.function.Consumer;

/**
 * Accessor for event registration and emission.
 * 
 * <p>Provides platform-agnostic event handling. Implementations translate
 * between platform events and accessor events.
 * 
 * <p>All events must implement {@link AccessorEvent} for compile-time type safety.
 * 
 * @author Argonath Systems Team
 * @version 1.1.0
 */
public interface EventAccessor {

    /**
     * Register an event listener.
     * 
     * @param <T> Event type, must extend AccessorEvent
     * @param eventType Event class to listen for
     * @param listener Event handler
     * @return Registration handle for unregistering
     */
    <T extends AccessorEvent> EventRegistration register(Class<T> eventType, Consumer<T> listener);

    /**
     * Register an event listener with priority.
     * 
     * @param <T> Event type, must extend AccessorEvent
     * @param eventType Event class to listen for
     * @param listener Event handler
     * @param priority Event priority (higher = called first)
     * @return Registration handle for unregistering
     */
    <T extends AccessorEvent> EventRegistration register(Class<T> eventType, Consumer<T> listener, int priority);

    /**
     * Unregister an event listener.
     * 
     * @param registration Registration handle from register()
     */
    void unregister(EventRegistration registration);

    /**
     * Unregister all event listeners registered by this accessor.
     */
    void unregisterAll();

    /**
     * Emit a custom event.
     * 
     * @param <T> Event type, must extend AccessorEvent
     * @param event Event to emit
     * @return The event after all handlers have processed it
     */
    <T extends AccessorEvent> T emit(T event);

    /**
     * Handle for event registration, used to unregister.
     */
    interface EventRegistration {
        /**
         * Get the event type this registration is for.
         * 
         * @return Event class
         */
        Class<? extends AccessorEvent> getEventType();

        /**
         * Unregister this listener.
         */
        void unregister();
    }
}
