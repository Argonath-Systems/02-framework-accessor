package com.argonathsystems.framework.accessorapi.event;

import java.util.UUID;

/**
 * Base event for container interactions.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 */
public abstract class ContainerEvent extends PlayerEvent implements Cancellable {

    private final String worldId;
    private final int x;
    private final int y;
    private final int z;
    private final String containerId;
    private final String containerType;
    private boolean cancelled;

    protected ContainerEvent(UUID playerId, String worldId, int x, int y, int z, 
                              String containerId, String containerType) {
        super(playerId);
        this.worldId = worldId;
        this.x = x;
        this.y = y;
        this.z = z;
        this.containerId = containerId;
        this.containerType = containerType;
    }

    public String getWorldId() {
        return worldId;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getZ() {
        return z;
    }

    public String getContainerId() {
        return containerId;
    }

    public String getContainerType() {
        return containerType;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }
}
