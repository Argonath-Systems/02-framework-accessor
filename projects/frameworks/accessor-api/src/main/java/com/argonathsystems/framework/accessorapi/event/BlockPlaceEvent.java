package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.LocationData;
import java.util.UUID;

public class BlockPlaceEvent extends PlayerEvent implements Cancellable {
    private final LocationData blockLocation;
    private final String blockType;
    private boolean cancelled;
    
    public BlockPlaceEvent(UUID playerId, LocationData blockLocation, String blockType) {
        super(playerId);
        this.blockLocation = blockLocation;
        this.blockType = blockType;
    }
    
    public LocationData getBlockLocation() {
        return blockLocation;
    }
    
    public String getBlockType() {
        return blockType;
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
