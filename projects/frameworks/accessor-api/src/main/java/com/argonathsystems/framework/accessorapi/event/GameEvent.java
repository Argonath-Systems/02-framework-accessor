package com.argonathsystems.framework.accessorapi.event;

/**
 * Base interface for all game events.
 */
public interface GameEvent {
    /**
     * Get the name of the event.
     * @return The simple name of the event class.
     */
    default String getEventName() {
        return this.getClass().getSimpleName();
    }
}
