package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.EntityData;
import java.util.UUID;

public class DefendEvent extends PlayerEvent {
    private final EntityData target;
    private final boolean success;
    
    public DefendEvent(UUID playerId, EntityData target, boolean success) {
        super(playerId);
        this.target = target;
        this.success = success;
    }
    
    public EntityData getTarget() {
        return target;
    }
    
    public boolean isSuccess() {
        return success;
    }
}
