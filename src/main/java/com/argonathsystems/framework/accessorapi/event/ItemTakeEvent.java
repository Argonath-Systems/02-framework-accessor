package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.ItemData;

import java.util.UUID;

/**
 * Event fired when a player takes an item from a container.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 */
public class ItemTakeEvent extends ContainerEvent {

    private final int slot;
    private final ItemData item;

    public ItemTakeEvent(UUID playerId, String worldId, int x, int y, int z, 
                          String containerId, String containerType, int slot, ItemData item) {
        super(playerId, worldId, x, y, z, containerId, containerType);
        this.slot = slot;
        this.item = item;
    }

    /**
     * Get the slot the item was taken from.
     */
    public int getSlot() {
        return slot;
    }

    /**
     * Get the item that was taken.
     */
    public ItemData getItem() {
        return item;
    }
}
