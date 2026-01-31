package com.argonathsystems.framework.accessorapi.event;

import java.util.UUID;

/**
 * Event fired when a player closes a container.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 */
public class ContainerCloseEvent extends ContainerEvent {

    public ContainerCloseEvent(UUID playerId, String worldId, int x, int y, int z, 
                                String containerId, String containerType) {
        super(playerId, worldId, x, y, z, containerId, containerType);
    }
}
