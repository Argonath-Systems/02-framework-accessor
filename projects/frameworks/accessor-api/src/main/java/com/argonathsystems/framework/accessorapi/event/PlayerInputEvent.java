package com.argonathsystems.framework.accessorapi.event;

import java.util.UUID;

/**
 * Fired when a player presses a key.
 */
public class PlayerInputEvent extends PlayerEvent {
    
    private final String key; // e.g. "KEY_W" or specific action
    private final boolean isDown; // Pressed vs Released
    // Modifiers
    private final boolean shift;
    private final boolean ctrl;
    private final boolean alt;

    public PlayerInputEvent(UUID playerId, String key, boolean isDown, boolean shift, boolean ctrl, boolean alt) {
        super(playerId);
        this.key = key;
        this.isDown = isDown;
        this.shift = shift;
        this.ctrl = ctrl;
        this.alt = alt;
    }

    public String getKey() {
        return key;
    }

    public boolean isDown() {
        return isDown;
    }
    
    public boolean isShift() { return shift; }
    public boolean isCtrl() { return ctrl; }
    public boolean isAlt() { return alt; }
}
