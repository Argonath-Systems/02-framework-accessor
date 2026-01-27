package com.argonathsystems.framework.accessorapi.event;

/**
 * Base marker interface for all events in the accessor framework.
 * 
 * <p>All events that go through the {@link com.argonathsystems.framework.accessorapi.EventAccessor}
 * must implement this interface. This provides compile-time type safety
 * to ensure only proper event types are registered and emitted.
 * 
 * <p>This is a platform-agnostic event interface. The adapter layer is
 * responsible for translating between platform-specific events (e.g., Hytale events)
 * and these accessor events.
 * 
 * @author Argonath Systems
 * @since 1.1.0
 */
public interface AccessorEvent {
    
    /**
     * Gets the name of this event type.
     * 
     * <p>Default implementation returns the simple class name.
     * 
     * @return Event name for logging/debugging
     */
    default String getEventName() {
        return getClass().getSimpleName();
    }
    
    /**
     * Gets the timestamp when this event was created.
     * 
     * @return Epoch milliseconds
     */
    default long getTimestamp() {
        return System.currentTimeMillis();
    }
}
