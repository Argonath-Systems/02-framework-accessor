package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.EntityData;
import java.util.UUID;

public class EscortEvent extends PlayerEvent {
    private final EntityData draftee;
    private final boolean success;
    
    public EscortEvent(UUID playerId, EntityData draftee, boolean success) {
        super(playerId);
        this.draftee = draftee;
        this.success = success;
    }
    
    public EntityData getDraftee() {
        return draftee;
    }
    
    public boolean isSuccess() {
        return success;
    }
}
