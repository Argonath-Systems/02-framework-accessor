package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.EntityData;
import java.util.UUID;

public class EntityBreedEvent extends PlayerEvent implements Cancellable {
    private final EntityData parent1;
    private final EntityData parent2;
    private final EntityData child;
    private boolean cancelled;
    
    public EntityBreedEvent(UUID playerId, EntityData parent1, EntityData parent2, EntityData child) {
        super(playerId);
        this.parent1 = parent1;
        this.parent2 = parent2;
        this.child = child;
    }
    
    public EntityData getParent1() {
        return parent1;
    }

    public EntityData getParent2() {
        return parent2;
    }

    public EntityData getChild() {
        return child;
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
