package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.keybind.CyclingKeybindService;

import java.util.UUID;
import java.util.function.Consumer;

/**
 * Accessor for input handling and keybind management.
 * 
 * <p>Provides platform-agnostic key action handling. The implementation in
 * the adapter layer translates between platform-specific input events and
 * the accessor's action-based model.
 * 
 * <h2>Architecture</h2>
 * <p>Hytale uses an action-based input system where keys map to "Actions" in
 * the asset pack's {@code input.json}. The server receives action events rather
 * than raw key presses. This accessor abstracts that model for business logic.
 * 
 * <h2>Cycling Keybinds (SF-ARCHITECTURE-028)</h2>
 * <p>For hotbar-based cycling keybinds, use {@link #getCyclingService()}:
 * <pre>{@code
 * CyclingKeybindService cycling = inputAccessor.getCyclingService();
 * cycling.registerHandler("mount.summon", playerId -> mountService.summon(playerId));
 * }</pre>
 * 
 * <h2>Usage Pattern</h2>
 * <pre>{@code
 * // Register a key action handler
 * inputAccessor.registerKeyAction("npc_admin_toggle", (playerId) -> {
 *     // Handle action
 *     openAdminPanel(playerId);
 * });
 * 
 * // Later, unregister when done
 * inputAccessor.unregisterKeyAction("npc_admin_toggle");
 * }</pre>
 * 
 * <h2>Asset Pack Registration</h2>
 * <p>For key actions to work, they must be registered in the asset pack's
 * {@code input.json}:
 * <pre>{@code
 * {
 *   "groups": [
 *     {
 *       "name": "NPC Admin",
 *       "actions": [
 *         {
 *           "id": "npc_admin_toggle",
 *           "key": "N",
 *           "modifiers": ["SHIFT"],
 *           "context": "gameplay"
 *         }
 *       ]
 *     }
 *   ]
 * }
 * }</pre>
 * 
 * @author Argonath Systems Team
 * @version 1.1.0
 * @since SF-NPC-051
 * @see CyclingKeybindService
 * @see <a href="https://hytalemodding.dev/en/docs">Hytale Modding Docs</a>
 */
public interface InputAccessor {

    // =========================================================================
    // Cycling Keybind Service (SF-ARCHITECTURE-028)
    // =========================================================================
    
    /**
     * Get the cycling keybind service for hotbar-based command cycling.
     * 
     * <p>The cycling service allows binding multiple commands to hotbar slots
     * (keys 7, 8, 9, 0 by default) that cycle through on each press.</p>
     * 
     * @return The cycling keybind service
     * @since SF-ARCHITECTURE-028
     */
    CyclingKeybindService getCyclingService();

    // =========================================================================
    // Key Action Handlers
    // =========================================================================

    /**
     * Register a handler for a key action.
     * 
     * <p>The action ID must match an action defined in the asset pack's
     * {@code input.json}. When that action is triggered by the player,
     * the handler will be invoked with the player's UUID.
     * 
     * @param actionId Action identifier (must match input.json definition)
     * @param handler Handler invoked when action is triggered
     * @return Registration handle for unregistering
     * @throws IllegalArgumentException if actionId is null or blank
     * @throws IllegalArgumentException if handler is null
     */
    InputRegistration registerKeyAction(String actionId, Consumer<UUID> handler);

    /**
     * Register a handler for a key action with priority.
     * 
     * <p>Higher priority handlers are invoked first. If a handler consumes
     * the event (via the context), lower priority handlers are not called.
     * 
     * @param actionId Action identifier (must match input.json definition)
     * @param handler Handler invoked when action is triggered
     * @param priority Priority (higher = called first, default is 0)
     * @return Registration handle for unregistering
     */
    InputRegistration registerKeyAction(String actionId, Consumer<UUID> handler, int priority);
    
    /**
     * Register a handler for a key action with full event context.
     * 
     * <p>This variant provides an {@link InputEventContext} with additional
     * information about the key event and the ability to consume it.
     * 
     * @param actionId Action identifier (must match input.json definition)
     * @param handler Handler invoked when action is triggered
     * @return Registration handle for unregistering
     */
    InputRegistration registerKeyActionWithContext(String actionId, KeyActionHandler handler);

    /**
     * Unregister a key action handler.
     * 
     * @param registration Registration handle from registerKeyAction()
     */
    void unregisterKeyAction(InputRegistration registration);

    /**
     * Unregister all handlers for a specific action.
     * 
     * @param actionId Action identifier
     */
    void unregisterAllForAction(String actionId);

    /**
     * Unregister all key action handlers.
     */
    void unregisterAll();

    /**
     * Check if an action has any registered handlers.
     * 
     * @param actionId Action identifier
     * @return true if handlers are registered for this action
     */
    boolean hasHandlers(String actionId);

    // =========================================================================
    // Nested Types
    // =========================================================================

    /**
     * Registration handle for key action handlers.
     */
    interface InputRegistration {
        /**
         * @return The action ID this registration is for
         */
        String getActionId();

        /**
         * Unregister this handler.
         */
        void unregister();

        /**
         * @return true if this registration is still active
         */
        boolean isActive();
    }

    /**
     * Handler for key actions with full event context.
     */
    @FunctionalInterface
    interface KeyActionHandler {
        /**
         * Handle a key action event.
         * 
         * @param playerId Player who triggered the action
         * @param context Event context with additional info and consume capability
         */
        void handle(UUID playerId, InputEventContext context);
    }

    /**
     * Context provided to key action handlers.
     */
    interface InputEventContext {
        /**
         * @return The action ID that was triggered
         */
        String getActionId();

        /**
         * @return Timestamp when the action was triggered (epoch millis)
         */
        long getTimestamp();

        /**
         * @return true if Shift modifier was held
         */
        boolean isShiftHeld();

        /**
         * @return true if Ctrl modifier was held
         */
        boolean isCtrlHeld();

        /**
         * @return true if Alt modifier was held
         */
        boolean isAltHeld();

        /**
         * Consume this event, preventing lower-priority handlers from receiving it.
         */
        void consume();

        /**
         * @return true if this event has been consumed
         */
        boolean isConsumed();
    }
}
