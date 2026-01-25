package com.argonathsystems.framework.accessorapi.event;

import java.util.UUID;

public class PlayerQuitEvent extends PlayerEvent {
    private String quitMessage;
    
    public PlayerQuitEvent(UUID playerId, String quitMessage) {
        super(playerId);
        this.quitMessage = quitMessage;
    }
    
    public String getQuitMessage() {
        return quitMessage;
    }
    
    public void setQuitMessage(String quitMessage) {
        this.quitMessage = quitMessage;
    }
}
