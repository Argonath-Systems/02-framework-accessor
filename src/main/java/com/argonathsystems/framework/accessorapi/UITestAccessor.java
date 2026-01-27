package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.data.DataValue;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Extended UI accessor for E2E testing.
 * Provides additional methods for testing UI interactions, capturing commands, and validating state.
 * 
 * @version 2.0.0 - Updated to use DataValue
 */
public interface UITestAccessor extends UIAccessor {
    
    // =========================================================================
    // UI Testing & Inspection
    // =========================================================================
    
    /**
     * Gets all UI elements on the current page for a player.
     * Used for testing and validation.
     * 
     * @param playerId The player ID
     * @return List of UI elements with their properties
     */
    List<UIElement> getPageElements(UUID playerId);
    
    /**
     * Gets the value of a specific UI element.
     * 
     * @param playerId The player ID
     * @param elementId The element ID
     * @return The element's current value (type-safe)
     */
    DataValue getElementValue(UUID playerId, String elementId);
    
    /**
     * Checks if a UI element is visible.
     * 
     * @param playerId The player ID
     * @param elementId The element ID
     * @return true if visible, false otherwise
     */
    boolean isElementVisible(UUID playerId, String elementId);
    
    // =========================================================================
    // Interaction Simulation
    // =========================================================================
    
    /**
     * Simulates a click on a UI element.
     * 
     * @param playerId The player ID
     * @param elementId The element ID to click
     */
    void clickElement(UUID playerId, String elementId);
    
    /**
     * Simulates typing text into an input field.
     * 
     * @param playerId The player ID
     * @param elementId The input element ID
     * @param text The text to type
     */
    void typeText(UUID playerId, String elementId, String text);
    
    /**
     * Simulates selecting an option from a dropdown.
     * 
     * @param playerId The player ID
     * @param elementId The dropdown element ID
     * @param value The value to select
     */
    void selectOption(UUID playerId, String elementId, String value);
    
    /**
     * Simulates hovering over a UI element.
     * 
     * @param playerId The player ID
     * @param elementId The element ID
     */
    void hoverElement(UUID playerId, String elementId);
    
    /**
     * Simulates dragging a UI element.
     * 
     * @param playerId The player ID
     * @param elementId The element ID
     * @param x New X position
     * @param y New Y position
     */
    void dragElement(UUID playerId, String elementId, int x, int y);
    
    /**
     * Changes the value of a UI element (for forms, inputs, etc).
     * 
     * @param playerId The player ID
     * @param elementId The element ID
     * @param newValue The new value (type-safe)
     */
    void changeValue(UUID playerId, String elementId, DataValue newValue);
    
    /**
     * Submits a form with multiple field values.
     * 
     * @param playerId The player ID
     * @param formData Map of element IDs to values (type-safe)
     */
    void submitForm(UUID playerId, Map<String, DataValue> formData);
    
    // =========================================================================
    // HUD Testing
    // =========================================================================
    
    /**
     * Gets all visible HUD components for a player.
     * 
     * @param playerId The player ID
     * @return Set of visible HUD component IDs
     */
    Set<String> getVisibleHudComponents(UUID playerId);
    
    /**
     * Checks if a specific HUD component is visible.
     * 
     * @param playerId The player ID
     * @param componentId The HUD component ID
     * @return true if visible
     */
    boolean isHudComponentVisible(UUID playerId, String componentId);
    
    /**
     * Gets all active custom HUDs for a player.
     * 
     * @param playerId The player ID
     * @return List of custom HUD IDs
     */
    List<String> getActiveCustomHuds(UUID playerId);
    
    /**
     * Gets the data associated with a HUD.
     * 
     * @param playerId The player ID
     * @param hudId The HUD ID
     * @return The HUD data
     */
    Object getHudData(UUID playerId, String hudId);
    
    // =========================================================================
    // Command Capture & History
    // =========================================================================
    
    /**
     * Gets all captured UI commands for a player during testing.
     * 
     * @param playerId The player ID
     * @return List of captured commands
     */
    List<CapturedUICommand> getCapturedCommands(UUID playerId);
    
    /**
     * Clears the captured command history for a player.
     * 
     * @param playerId The player ID
     */
    void clearCapturedCommands(UUID playerId);
}
