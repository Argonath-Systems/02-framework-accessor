package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.ItemData;
import java.util.UUID;

public class ItemPickupEvent extends PlayerEvent implements Cancellable {
    private final ItemData item;
    private final UUID entityId; // The item entity being picked up
    private boolean cancelled;
    
    public ItemPickupEvent(UUID playerId, ItemData item, UUID entityId) {
        super(playerId);
        this.item = item;
        this.entityId = entityId;
    }
    
    public ItemData getItem() {
        return item;
    }
    
    public UUID getEntityId() {
        return entityId;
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
