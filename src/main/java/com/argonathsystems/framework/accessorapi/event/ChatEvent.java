package com.argonathsystems.framework.accessorapi.event;

import java.util.UUID;

public class ChatEvent extends PlayerEvent implements Cancellable {
    private String message;
    private String format; // e.g. "<%s> %s"
    private boolean cancelled;
    
    public ChatEvent(UUID playerId, String message, String format) {
        super(playerId);
        this.message = message;
        this.format = format;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public String getFormat() {
        return format;
    }
    
    public void setFormat(String format) {
        this.format = format;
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
