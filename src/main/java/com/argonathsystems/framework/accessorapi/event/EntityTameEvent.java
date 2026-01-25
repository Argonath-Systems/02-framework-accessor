package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.EntityData;
import java.util.UUID;

public class EntityTameEvent extends PlayerEvent implements Cancellable {
    private final EntityData entity;
    private boolean cancelled;
    
    public EntityTameEvent(UUID playerId, EntityData entity) {
        super(playerId);
        this.entity = entity;
    }
    
    public EntityData getEntity() {
        return entity;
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
