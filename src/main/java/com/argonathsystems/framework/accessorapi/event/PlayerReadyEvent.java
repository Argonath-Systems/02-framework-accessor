package com.argonathsystems.framework.accessorapi.event;

import java.util.UUID;

/**
 * Event fired when a player is fully ready for gameplay operations.
 * 
 * <p>This event fires after the player has:</p>
 * <ul>
 *   <li>Connected to the server</li>
 *   <li>Been assigned to a world</li>
 *   <li>Their entity reference is valid</li>
 *   <li>They can receive UI updates (HUDs, menus, etc.)</li>
 * </ul>
 * 
 * <p><b>Use Case:</b> This is the canonical event for showing HUDs and initializing
 * player-specific gameplay features. Unlike {@link PlayerJoinEvent}, which fires
 * during the connection phase, this event guarantees the player is fully in-world.</p>
 * 
 * <p><b>Example:</b></p>
 * <pre>{@code
 * eventAccessor.register(PlayerReadyEvent.class, event -> {
 *     UUID playerId = event.getPlayerId();
 *     // Safe to show HUD, access inventory, etc.
 *     hud.show(playerId);
 * });
 * }</pre>
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.2.0
 * @see PlayerJoinEvent
 */
public class PlayerReadyEvent extends PlayerEvent {
    
    private final String playerName;
    
    /**
     * Create a new player ready event.
     * 
     * @param playerId The player's UUID
     * @param playerName The player's display name
     */
    public PlayerReadyEvent(UUID playerId, String playerName) {
        super(playerId);
        this.playerName = playerName;
    }
    
    /**
     * Create a new player ready event with only player ID.
     * 
     * @param playerId The player's UUID
     */
    public PlayerReadyEvent(UUID playerId) {
        this(playerId, null);
    }
    
    /**
     * Get the player's display name.
     * 
     * @return The player's display name, or null if not available
     */
    public String getPlayerName() {
        return playerName;
    }
    
    @Override
    public String toString() {
        return "PlayerReadyEvent{playerId=" + getPlayerId() + ", playerName=" + playerName + "}";
    }
}
