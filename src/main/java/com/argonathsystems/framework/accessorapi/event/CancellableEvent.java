package com.argonathsystems.framework.accessorapi.event;

/**
 * Marker interface for events that can be cancelled.
 * 
 * <p>Cancellable events allow listeners to prevent the default
 * behavior from occurring. The platform adapter is responsible
 * for respecting the cancelled state.
 * 
 * @author Argonath Systems
 * @since 1.1.0
 */
public interface CancellableEvent extends AccessorEvent {
    
    /**
     * Checks if this event has been cancelled.
     * 
     * @return true if cancelled
     */
    boolean isCancelled();
    
    /**
     * Sets the cancelled state of this event.
     * 
     * @param cancelled true to cancel the event
     */
    void setCancelled(boolean cancelled);
    
    /**
     * Cancels this event.
     * Convenience method equivalent to {@code setCancelled(true)}.
     */
    default void cancel() {
        setCancelled(true);
    }
}
