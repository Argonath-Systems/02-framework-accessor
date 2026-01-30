package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.InstanceData;

import java.util.UUID;

/**
 * Base class for instance-related events.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.1.0
 */
public abstract class InstanceEvent implements GameEvent {
    
    private final InstanceData instance;

    /**
     * Create a new instance event.
     * 
     * @param instance The instance data
     */
    protected InstanceEvent(InstanceData instance) {
        this.instance = instance;
    }

    /**
     * Get the instance data.
     * 
     * @return Instance data
     */
    public InstanceData getInstance() {
        return instance;
    }

    /**
     * Get the instance ID.
     * 
     * @return Instance UUID
     */
    public UUID getInstanceId() {
        return instance.instanceId();
    }

    /**
     * Get the instance type.
     * 
     * @return Instance type string
     */
    public String getInstanceType() {
        return instance.instanceType();
    }
}
