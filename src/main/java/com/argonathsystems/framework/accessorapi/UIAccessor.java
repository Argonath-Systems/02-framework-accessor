package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.ui.HudLayoutData;
import com.argonathsystems.framework.accessorapi.ui.UIContext;
import com.argonathsystems.framework.accessorapi.ui.UIUpdateData;

import java.util.UUID;

/**
 * Accessor for custom UI operations.
 * 
 * @version 2.0.0 - Updated to use type-safe UIContext and UIUpdateData
 */
public interface UIAccessor {

    /**
     * Register a UI template definition.
     * @param uiId Unique UI identifier
     * @param uiDef The UI definition (e.g. HyUIML content)
     */
    void registerUI(String uiId, String uiDef);

    /**
     * Open a custom UI for a player.
     * @param playerId Target player
     * @param uiId Unique UI identifier (e.g. "inventory", "quest_log")
     * @param context Context data for the UI (must implement UIContext)
     */
    void openUI(UUID playerId, String uiId, UIContext context);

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
     * @param playerId Target player
     * @param elementId UI element identifier
     * @param data Update data (visibility, text, progress, etc.)
     */
    void sendUIUpdate(UUID playerId, String elementId, UIUpdateData data);
    
    // === HUD-specific methods ===
    
    /**
     * Add a HUD element to a player's screen.
     * @param playerId Target player
     * @param hudId HUD element identifier
     * @param content HUD content (HyUIML or resource path)
     */
    void addHud(UUID playerId, String hudId, String content);
    
    /**
     * Remove a HUD element from a player's screen.
     * @param playerId Target player
     * @param hudId HUD element identifier
     */
    void removeHud(UUID playerId, String hudId);
    
    /**
     * Update an existing HUD element's content.
     * @param playerId Target player
     * @param hudId HUD element identifier
     * @param content New HUD content (HyUIML or resource path)
     */
    void updateHud(UUID playerId, String hudId, String content);
    
    /**
     * Update the layout/positioning of HUD elements.
     * @param playerId Target player
     * @param layoutData Typed HUD layout data
     */
    void updateHudLayout(UUID playerId, HudLayoutData layoutData);
    
    /**
     * Open the HUD editor interface for a player.
     * Allows players to customize HUD positioning.
     * @param playerId Target player
     */
    void openHudEditor(UUID playerId);
    
    /**
     * Close the HUD editor interface for a player.
     * @param playerId Target player
     */
    void closeHudEditor(UUID playerId);
    
    /**
     * Check if a player is currently in HUD edit mode.
     * @param playerId Target player
     * @return true if in edit mode
     */
    boolean isInHudEditMode(UUID playerId);
}
