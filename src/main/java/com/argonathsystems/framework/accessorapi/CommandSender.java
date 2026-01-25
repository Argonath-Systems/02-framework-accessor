package com.argonathsystems.framework.accessorapi;

import java.util.UUID;

/**
 * Represents an entity that can send and receive command messages.
 * This is typically a player or the server console.
 */
public interface CommandSender {
    
    /**
     * Get the unique ID of this command sender.
     * For console, this may return null or a special UUID.
     * 
     * @return The UUID, or null for console
     */
    UUID getUniqueId();
    
    /**
     * Send a message to this command sender.
     * 
     * @param message The message to send
     */
    void sendMessage(String message);
    
    /**
     * Check if this sender has a specific permission.
     * 
     * @param permission The permission node to check
     * @return true if the sender has the permission
     */
    boolean hasPermission(String permission);
    
    /**
     * Check if this sender is a player.
     * 
     * @return true if this is a player, false if console or other
     */
    boolean isPlayer();
    
    /**
     * Get the name of this command sender.
     * 
     * @return The name (player name or "Console")
     */
    String getName();
}
