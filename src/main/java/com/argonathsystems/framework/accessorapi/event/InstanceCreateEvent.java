package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.InstanceData;

import java.util.UUID;

/**
 * Event fired when an instance is created.
 * 
 * <p>This event is fired after the instance is fully initialized and ready for players.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.1.0
 */
public class InstanceCreateEvent extends InstanceEvent {

    /**
     * Create a new instance create event.
     * 
     * @param instance The newly created instance
     */
    public InstanceCreateEvent(InstanceData instance) {
        super(instance);
    }

    /**
     * Get the owner ID.
     * 
     * @return Owner UUID
     */
    public UUID getOwnerId() {
        return getInstance().ownerId();
    }
}
