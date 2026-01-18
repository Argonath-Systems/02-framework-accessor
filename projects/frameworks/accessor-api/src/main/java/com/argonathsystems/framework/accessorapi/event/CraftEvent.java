package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.ItemData;
import java.util.UUID;

public class CraftEvent extends PlayerEvent implements Cancellable {
    private final ItemData result;
    // Input items could be added here
    private boolean cancelled;
    
    public CraftEvent(UUID playerId, ItemData result) {
        super(playerId);
        this.result = result;
    }
    
    public ItemData getResult() {
        return result;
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
