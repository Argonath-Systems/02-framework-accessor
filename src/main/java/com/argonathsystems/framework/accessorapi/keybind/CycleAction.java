package com.argonathsystems.framework.accessorapi.keybind;

import java.util.Objects;

/**
 * Represents a single action in a keybind cycle.
 * 
 * <p>Actions can be of three types:</p>
 * <ul>
 *   <li>{@link ActionType#COMMAND} - Execute a command as the player</li>
 *   <li>{@link ActionType#MENU} - Open a UI panel</li>
 *   <li>{@link ActionType#HANDLER} - Call a registered Java handler</li>
 * </ul>
 * 
 * <h2>Example Configuration</h2>
 * <pre>{@code
 * - type: command
 *   value: "/quest journal"
 *   display: "📜 Quest Journal"
 *   icon: "item:argonath:quest_book"
 * }</pre>
 * 
 * @param type The action type (command, menu, or handler)
 * @param value The action value (command string, panel ID, or handler ID)
 * @param display Human-readable display text with optional emoji
 * @param icon Optional icon identifier for UI display
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since SF-ARCHITECTURE-028
 */
public record CycleAction(
    ActionType type,
    String value,
    String display,
    String icon
) {
    
    /**
     * Types of actions that can be triggered by a keybind.
     */
    public enum ActionType {
        /** Execute a command as the player (e.g., "/quest journal") */
        COMMAND,
        /** Open a UI panel via UIAccessor (e.g., "ui:quest_journal") */
        MENU,
        /** Call a registered Java handler (e.g., "mount.summon_last") */
        HANDLER
    }
    
    /**
     * Construct a CycleAction with validation.
     */
    public CycleAction {
        Objects.requireNonNull(type, "type cannot be null");
        Objects.requireNonNull(value, "value cannot be null");
        if (value.isBlank()) {
            throw new IllegalArgumentException("value cannot be blank");
        }
        if (display == null || display.isBlank()) {
            display = value; // Default display to value
        }
        if (icon == null) {
            icon = ""; // Default to empty icon
        }
    }
    
    /**
     * Create a command action.
     * 
     * @param command The command to execute (e.g., "/quest journal")
     * @param display Display text for feedback
     * @return New command action
     */
    public static CycleAction command(String command, String display) {
        return new CycleAction(ActionType.COMMAND, command, display, null);
    }
    
    /**
     * Create a command action with icon.
     */
    public static CycleAction command(String command, String display, String icon) {
        return new CycleAction(ActionType.COMMAND, command, display, icon);
    }
    
    /**
     * Create a menu action.
     * 
     * @param panelId The panel ID to open (e.g., "quest_journal")
     * @param display Display text for feedback
     * @return New menu action
     */
    public static CycleAction menu(String panelId, String display) {
        return new CycleAction(ActionType.MENU, panelId, display, null);
    }
    
    /**
     * Create a menu action with icon.
     */
    public static CycleAction menu(String panelId, String display, String icon) {
        return new CycleAction(ActionType.MENU, panelId, display, icon);
    }
    
    /**
     * Create a handler action.
     * 
     * @param handlerId The handler ID to invoke (e.g., "mount.summon_last")
     * @param display Display text for feedback
     * @return New handler action
     */
    public static CycleAction handler(String handlerId, String display) {
        return new CycleAction(ActionType.HANDLER, handlerId, display, null);
    }
    
    /**
     * Create a handler action with icon.
     */
    public static CycleAction handler(String handlerId, String display, String icon) {
        return new CycleAction(ActionType.HANDLER, handlerId, display, icon);
    }
}
