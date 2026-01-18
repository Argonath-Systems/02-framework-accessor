package com.argonathsystems.framework.accessorapi.event;

import java.util.UUID;

public class PlayerJoinEvent extends PlayerEvent {
    private String joinMessage;
    
    public PlayerJoinEvent(UUID playerId, String joinMessage) {
        super(playerId);
        this.joinMessage = joinMessage;
    }
    
    public String getJoinMessage() {
        return joinMessage;
    }
    
    public void setJoinMessage(String joinMessage) {
        this.joinMessage = joinMessage;
    }
}
