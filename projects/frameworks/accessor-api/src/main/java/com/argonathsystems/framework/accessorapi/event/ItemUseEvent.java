package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.ItemData;
import java.util.UUID;

public class ItemUseEvent extends PlayerEvent implements Cancellable {
    private final ItemData item;
    private boolean cancelled;
    
    public ItemUseEvent(UUID playerId, ItemData item) {
        super(playerId);
        this.item = item;
    }
    
    public ItemData getItem() {
        return item;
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
