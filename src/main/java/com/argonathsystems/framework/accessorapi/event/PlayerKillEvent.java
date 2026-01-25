package com.argonathsystems.framework.accessorapi.event;

import java.util.UUID;

public class PlayerKillEvent extends PlayerEvent {
    private final UUID victimId;
    
    public PlayerKillEvent(UUID killerId, UUID victimId) {
        super(killerId);
        this.victimId = victimId;
    }
    
    public UUID getVictimId() {
        return victimId;
    }
}
