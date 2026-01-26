package com.argonathsystems.framework.accessorapi;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Extended UI accessor for E2E testing.
 * Provides additional methods for testing UI interactions, capturing commands, and validating state.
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
     * @return The element's current value
     */
    Object getElementValue(UUID playerId, String elementId);
    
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
