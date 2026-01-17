package com.argonathsystems.framework.accessorapi.event;

/**
 * Interface for events that can be cancelled.
 */
public interface Cancellable {
    /**
     * Check if the event is cancelled.
     */
    boolean isCancelled();
    
    /**
     * Set the cancelled state of the event.
     */
    void setCancelled(boolean cancelled);
}
