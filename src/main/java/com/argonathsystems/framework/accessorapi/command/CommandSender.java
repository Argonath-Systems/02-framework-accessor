package com.argonathsystems.framework.accessorapi.command;

import java.util.Optional;
import java.util.UUID;

/**
 * Represents a command sender (player or console).
 * 
 * <p>Replaces generic Object type for command execution.
 * 
 * @author Argonath Systems Team
 * @version 2.0.0
 * @since 2.0.0
 */
public interface CommandSender {
    
    /**
     * Get the sender's name.
     * 
     * @return Sender name (player name or "Console")
     */
    String getName();
    
    /**
     * Send a message to this sender.
     * 
     * @param message Message to send
     */
    void sendMessage(String message);
    
    /**
     * Check if sender has a permission.
     * 
     * @param permission Permission node
     * @return true if sender has permission
     */
    boolean hasPermission(String permission);
    
    /**
     * Get player ID if this is a player.
     * 
     * @return Optional player ID, empty if console
     */
    Optional<UUID> getPlayerId();
    
    /**
     * Check if this is a player.
     * 
     * @return true if player, false if console
     */
    default boolean isPlayer() {
        return getPlayerId().isPresent();
    }
    
    /**
     * Check if this is console.
     * 
     * @return true if console, false if player
     */
    default boolean isConsole() {
        return getPlayerId().isEmpty();
    }
}
