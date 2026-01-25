package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.ItemData;
import java.util.UUID;

public class FishCatchEvent extends PlayerEvent implements Cancellable {
    private final ItemData loot;
    private boolean cancelled;
    
    public FishCatchEvent(UUID playerId, ItemData loot) {
        super(playerId);
        this.loot = loot;
    }
    
    public ItemData getLoot() {
        return loot;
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
