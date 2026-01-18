package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.EntityData;
import java.util.UUID;

public class EntityKillEvent implements GameEvent {
    private final EntityData victim;
    private final UUID killerId; // Can be player or entity or null
    
    public EntityKillEvent(EntityData victim, UUID killerId) {
        this.victim = victim;
        this.killerId = killerId;
    }
    
    public EntityData getVictim() {
        return victim;
    }
    
    public UUID getKillerId() {
        return killerId;
    }
}
