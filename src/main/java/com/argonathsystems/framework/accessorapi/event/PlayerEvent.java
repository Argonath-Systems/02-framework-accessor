package com.argonathsystems.framework.accessorapi.event;

import java.util.UUID;

/**
 * Base class for player-related events.
 */
public abstract class PlayerEvent implements GameEvent {
    private final UUID playerId;
    
    public PlayerEvent(UUID playerId) {
        this.playerId = playerId;
    }
    
    public UUID getPlayerId() {
        return playerId;
    }
}
