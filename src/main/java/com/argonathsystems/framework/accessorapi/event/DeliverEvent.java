package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.EntityData;
import com.argonathsystems.framework.accessorapi.dto.ItemData;
import java.util.UUID;

public class DeliverEvent extends PlayerEvent {
    private final EntityData target;
    private final ItemData item;
    
    public DeliverEvent(UUID playerId, EntityData target, ItemData item) {
        super(playerId);
        this.target = target;
        this.item = item;
    }
    
    public EntityData getTarget() {
        return target;
    }

    public ItemData getItem() {
        return item;
    }
}
