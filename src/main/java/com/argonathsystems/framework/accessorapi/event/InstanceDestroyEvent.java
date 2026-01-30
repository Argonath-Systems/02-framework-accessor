package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.InstanceData;

import java.util.UUID;

/**
 * Event fired when an instance is destroyed.
 * 
 * <p>This event is fired before the instance is fully cleaned up.
 * All players will have already been removed when this fires.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.1.0
 */
public class InstanceDestroyEvent extends InstanceEvent {
    
    private final DestroyReason reason;

    /**
     * Create a new instance destroy event.
     * 
     * @param instance The instance being destroyed
     * @param reason The reason for destruction
     */
    public InstanceDestroyEvent(InstanceData instance, DestroyReason reason) {
        super(instance);
        this.reason = reason;
    }

    /**
     * Get the destruction reason.
     * 
     * @return Destroy reason
     */
    public DestroyReason getReason() {
        return reason;
    }

    /**
     * Reasons why an instance might be destroyed.
     */
    public enum DestroyReason {
        /**
         * Instance completed successfully (e.g., dungeon cleared).
         */
        COMPLETED,
        
        /**
         * All players left the instance.
         */
        EMPTY,
        
        /**
         * Instance duration expired.
         */
        EXPIRED,
        
        /**
         * Instance owner manually destroyed it.
         */
        OWNER_ACTION,
        
        /**
         * Server is shutting down.
         */
        SERVER_SHUTDOWN,
        
        /**
         * Administrative action.
         */
        ADMIN_ACTION,
        
        /**
         * Instance encountered an error.
         */
        ERROR
    }
}
