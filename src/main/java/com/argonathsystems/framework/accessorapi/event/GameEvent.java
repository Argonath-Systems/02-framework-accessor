package com.argonathsystems.framework.accessorapi.event;

/**
 * Base interface for all game events.
 * Extends AccessorEvent to ensure compatibility with EventAccessor.
 */
public interface GameEvent extends AccessorEvent {
    /**
     * Get the name of the event.
     * @return The simple name of the event class.
     */
    @Override
    default String getEventName() {
        return this.getClass().getSimpleName();
    }
}
