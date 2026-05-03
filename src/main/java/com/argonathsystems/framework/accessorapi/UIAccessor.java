package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.ui.HudLayoutData;
import com.argonathsystems.framework.accessorapi.ui.UIContext;
import com.argonathsystems.framework.accessorapi.ui.UIEventBinding;
import com.argonathsystems.framework.accessorapi.ui.UIUpdateData;

import java.util.List;
import java.util.UUID;

/**
 * Accessor for custom UI operations.
 * 
 * @version 2.1.0 - Added openUIWithEvents for interactive UIs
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
     * Open a custom UI for a player with event bindings.
     * 
     * <p>This method allows registering event handlers for UI elements, enabling
     * interactive UIs with buttons, inputs, and other interactive elements.
     * 
     * @param playerId Target player
     * @param uiId Unique UI identifier
     * @param context Context data for the UI
     * @param eventBindings List of event bindings for UI elements
     */
    void openUIWithEvents(UUID playerId, String uiId, UIContext context, List<UIEventBinding> eventBindings);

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
    
    // === Native HUD Control ===
    
    /**
     * Hide a native Hytale HUD component for a player.
     * 
     * <p>Used to hide built-in UI elements like the hotbar to allow
     * custom replacements.</p>
     * 
     * @param playerId Target player
     * @param componentId Native component identifier (e.g., "Hotbar", "ItemSlots")
     */
    void hideNativeHud(UUID playerId, String componentId);
    
    /**
     * Show a native Hytale HUD component that was previously hidden.
     * 
     * @param playerId Target player
     * @param componentId Native component identifier (e.g., "Hotbar", "ItemSlots")
     */
    void showNativeHud(UUID playerId, String componentId);
    
    /**
     * Check if a native HUD component is hidden for a player.
     * 
     * @param playerId Target player
     * @param componentId Native component identifier
     * @return true if the component is hidden
     */
    boolean isNativeHudHidden(UUID playerId, String componentId);
    
    // === Player Readiness ===
    
    /**
     * Check if a player is ready for UI operations.
     * 
     * <p>This checks whether the player has completed their world join process
     * and is ready to receive HUD and UI updates. Players are not ready 
     * immediately after the join event fires.</p>
     * 
     * @param playerId Target player
     * @return true if the player is ready for UI operations
     */
    default boolean isPlayerReadyForUI(UUID playerId) {
        // Default implementation assumes player is ready
        // Implementations should override this if they can detect readiness
        return true;
    }
    
    // === Modal-specific methods ===
    
    /**
     * Open a modal dialog for a player.
     * Modals are overlay UI elements that require player interaction before continuing.
     * 
     * @param playerId Target player
     * @param modalId Modal identifier
     * @param content Modal content (HyUIML)
     * @param context Context data for the modal
     */
    void openModal(UUID playerId, String modalId, String content, UIContext context);
    
    /**
     * Close a modal dialog for a player.
     * 
     * @param playerId Target player
     * @param modalId Modal identifier
     */
    void closeModal(UUID playerId, String modalId);
    
    /**
     * Update data in an open modal.
     * 
     * @param playerId Target player
     * @param modalId Modal identifier
     * @param elementId Element within modal to update
     * @param data Update data
     */
    void updateModal(UUID playerId, String modalId, String elementId, UIUpdateData data);
    
    /**
     * Check if a player has a specific modal open.
     * 
     * @param playerId Target player
     * @param modalId Modal identifier
     * @return true if modal is open
     */
    boolean hasModalOpen(UUID playerId, String modalId);
    
    // === Page-specific methods ===
    
    /**
     * Open a full-screen page for a player.
     * Pages are full-screen UI that typically pause the game.
     * 
     * @param playerId Target player
     * @param pageId Page identifier
     * @param content Page content (HyUIML)
     * @param context Context data for the page
     */
    void openPage(UUID playerId, String pageId, String content, UIContext context);
    
    /**
     * Open a full-screen page for a player with interactive event bindings.
     * 
     * <p>Combines page content and event bindings in a single call, ensuring
     * both the HyUIML markup and event listeners are applied to the same
     * page instance. Use this instead of calling {@link #openPage} followed
     * by {@link #openUIWithEvents} separately.</p>
     * 
     * @param playerId Target player
     * @param pageId Page identifier
     * @param content Page content (HyUIML)
     * @param context Context data for the page
     * @param eventBindings List of event bindings for interactive elements
     */
    void openPageWithEvents(UUID playerId, String pageId, String content, UIContext context, List<UIEventBinding> eventBindings);
    
    /**
     * Close a page for a player.
     * 
     * @param playerId Target player
     * @param pageId Page identifier
     */
    void closePage(UUID playerId, String pageId);
    
    /**
     * Update data in an open page.
     * 
     * @param playerId Target player
     * @param pageId Page identifier
     * @param elementId Element within page to update
     * @param data Update data
     */
    void updatePage(UUID playerId, String pageId, String elementId, UIUpdateData data);
}
