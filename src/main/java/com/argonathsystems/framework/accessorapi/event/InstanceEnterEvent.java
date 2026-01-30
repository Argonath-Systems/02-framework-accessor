package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.InstanceData;

import java.util.UUID;

/**
 * Event fired when a player enters an instance.
 * 
 * <p>This event is cancellable - cancelling prevents the player from entering.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.1.0
 */
public class InstanceEnterEvent extends InstanceEvent implements Cancellable {
    
    private final UUID playerId;
    private final boolean isFirstPlayer;
    private boolean cancelled;

    /**
     * Create a new instance enter event.
     * 
     * @param playerId The UUID of the player entering
     * @param instance The instance being entered
     * @param isFirstPlayer true if this is the first player to enter
     */
    public InstanceEnterEvent(UUID playerId, InstanceData instance, boolean isFirstPlayer) {
        super(instance);
        this.playerId = playerId;
        this.isFirstPlayer = isFirstPlayer;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    /**
     * Get the player entering the instance.
     * 
     * @return Player UUID
     */
    public UUID getPlayerId() {
        return playerId;
    }

    /**
     * Check if this is the first player to enter the instance.
     * 
     * @return true if first player
     */
    public boolean isFirstPlayer() {
        return isFirstPlayer;
    }
}
