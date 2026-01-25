package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.LocationData;

import java.util.UUID;

public class PlayerMoveEvent extends PlayerEvent implements Cancellable {
    private final LocationData from;
    private final LocationData to;
    private boolean cancelled;
    
    public PlayerMoveEvent(UUID playerId, LocationData from, LocationData to) {
        super(playerId);
        this.from = from;
        this.to = to;
    }
    
    public LocationData getFrom() {
        return from;
    }
    
    public LocationData getTo() {
        return to;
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
