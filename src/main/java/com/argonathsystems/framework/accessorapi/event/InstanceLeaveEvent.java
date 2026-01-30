package com.argonathsystems.framework.accessorapi.event;

import com.argonathsystems.framework.accessorapi.dto.InstanceData;

import java.util.UUID;

/**
 * Event fired when a player leaves an instance.
 * 
 * <p>This event is NOT cancellable - it's for notification purposes only.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.1.0
 */
public class InstanceLeaveEvent extends InstanceEvent {
    
    private final UUID playerId;
    private final LeaveReason reason;
    private final boolean isLastPlayer;

    /**
     * Create a new instance leave event.
     * 
     * @param playerId The UUID of the player leaving
     * @param instance The instance being left
     * @param reason The reason for leaving
     * @param isLastPlayer true if this is the last player in the instance
     */
    public InstanceLeaveEvent(UUID playerId, InstanceData instance, 
                               LeaveReason reason, boolean isLastPlayer) {
        super(instance);
        this.playerId = playerId;
        this.reason = reason;
        this.isLastPlayer = isLastPlayer;
    }

    /**
     * Get the player leaving the instance.
     * 
     * @return Player UUID
     */
    public UUID getPlayerId() {
        return playerId;
    }

    /**
     * Get the reason for leaving.
     * 
     * @return Leave reason
     */
    public LeaveReason getReason() {
        return reason;
    }

    /**
     * Check if this is the last player leaving.
     * 
     * @return true if last player
     */
    public boolean isLastPlayer() {
        return isLastPlayer;
    }

    /**
     * Reasons why a player might leave an instance.
     */
    public enum LeaveReason {
        /**
         * Player voluntarily left.
         */
        VOLUNTARY,
        
        /**
         * Player was kicked by instance owner.
         */
        KICKED,
        
        /**
         * Player disconnected from server.
         */
        DISCONNECT,
        
        /**
         * Instance expired/timed out.
         */
        INSTANCE_EXPIRED,
        
        /**
         * Instance is being destroyed.
         */
        INSTANCE_DESTROYED,
        
        /**
         * Player died and was removed.
         */
        DEATH,
        
        /**
         * Server shutdown.
         */
        SERVER_SHUTDOWN
    }
}
