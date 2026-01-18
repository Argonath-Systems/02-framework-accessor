package com.argonathsystems.framework.accessorapi.event;

/**
 * Interface for events that can be cancelled.
 */
public interface Cancellable {
    /**
     * Check if the event is cancelled.
     * @return true if cancelled, false otherwise.
     */
    boolean isCancelled();
    
    /**
     * Set the cancelled state of the event.
     * @param cancelled The cancelled state.
     */
    void setCancelled(boolean cancelled);
}
