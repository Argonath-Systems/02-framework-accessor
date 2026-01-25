package com.argonathsystems.framework.accessorapi.event;

import java.util.UUID;

/**
 * Fired when a player takes damage.
 */
public class PlayerDamageEvent extends PlayerEvent implements Cancellable {
    
    private int damage;
    private boolean cancelled;

    public PlayerDamageEvent(UUID playerId, int damage) {
        super(playerId);
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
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
