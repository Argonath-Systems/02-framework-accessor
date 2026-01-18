package com.argonathsystems.framework.accessorapi;

import java.util.UUID;

/**
 * Accessor for custom UI operations.
 */
public interface UIAccessor {
    
    /**
     * Open a custom UI for a player.
     * @param playerId Target player
     * @param uiId Unique UI identifier (e.g. "inventory", "quest_log")
     * @param context Context data for the UI
     */
    void openUI(UUID playerId, String uiId, Object context);
    
    /**
     * Close the current custom UI for a player.
     */
    void closeUI(UUID playerId);
    
    /**
     * Check if a player has a specific UI open.
     */
    boolean hasUIOpen(UUID playerId, String uiId);
    
    /**
     * Send an update/event to an open UI.
     */
    void sendUIUpdate(UUID playerId, String elementId, Object data);
}
