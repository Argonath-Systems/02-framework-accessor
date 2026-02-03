package com.argonathsystems.framework.accessorapi;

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
 * <h2>Hotbar-Based Cycling</h2>
 * <p>For hotbar-based cycling keybinds, see the {@code 06-mod-multi-hotbar} mod
 * which implements SM-UI-050 as a standalone mod.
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
 * @version 1.2.0
 * @since SF-NPC-051
 * @see <a href="https://hytalemodding.dev/en/docs">Hytale Modding Docs</a>
 */
public interface InputAccessor {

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
    
    // =========================================================================
    // Hotbar Slot Filtering (SM-UI-050)
    // =========================================================================
    
    /**
     * Register a filter for hotbar slot selection events.
     * 
     * <p>This filter intercepts when players press hotbar keys (1-9, 0)
     * and allows mods to decide whether to block the native behavior.
     * 
     * <p>The filter receives (playerId, slotIndex) where slotIndex is 0-8.
     * Return {@code true} to BLOCK the native slot switch, {@code false} to ALLOW.
     * 
     * <h2>Usage Example</h2>
     * <pre>{@code
     * inputAccessor.registerHotbarSlotFilter((playerId, slotIndex) -> {
     *     // Block slots 7,8,9 (indices 6,7,8) for custom behavior
     *     if (slotIndex >= 6) {
     *         handleCustomSlot(playerId, slotIndex);
     *         return true; // Block native behavior
     *     }
     *     return false; // Allow normal behavior
     * });
     * }</pre>
     * 
     * @param filter The filter function: (playerId, slotIndex) -> shouldBlock
     * @return Registration handle for unregistering
     */
    default HotbarFilterRegistration registerHotbarSlotFilter(
            java.util.function.BiPredicate<UUID, Integer> filter) {
        throw new UnsupportedOperationException("Hotbar slot filtering not implemented by this accessor");
    }
    
    /**
     * Register a filter for hotbar slot selection with full event context.
     * 
     * <p>This variant provides additional context about the slot selection event,
     * including the previous slot, timestamp, and the ability to emit Argonath Events.
     * 
     * @param handler The handler for hotbar slot events
     * @return Registration handle for unregistering
     * @since SM-UI-050 v1.1.0
     */
    default HotbarFilterRegistration registerHotbarSlotHandler(HotbarSlotHandler handler) {
        throw new UnsupportedOperationException("Hotbar slot handler not implemented by this accessor");
    }
    
    /**
     * Handler for hotbar slot events with full context.
     */
    @FunctionalInterface
    interface HotbarSlotHandler {
        /**
         * Handle a hotbar slot selection event.
         * 
         * @param context The event context with slot info and control methods
         * @return true to BLOCK native behavior, false to ALLOW
         */
        boolean handle(HotbarSlotContext context);
    }
    
    /**
     * Context for hotbar slot events.
     * Wraps the Hytale packet data in a platform-agnostic format.
     */
    interface HotbarSlotContext {
        /**
         * @return Player who triggered the slot selection
         */
        UUID getPlayerId();
        
        /**
         * @return Target slot index (0-8 for keys 1-9, 9 for key 0)
         */
        int getTargetSlot();
        
        /**
         * @return Previous active slot index before this selection
         */
        int getPreviousSlot();
        
        /**
         * @return Timestamp when the event occurred (epoch millis)
         */
        long getTimestamp();
        
        /**
         * @return true if this is the initial interaction (not a hold/repeat)
         */
        boolean isInitialInteraction();
        
        /**
         * Mark this event as consumed, preventing other handlers from receiving it.
         */
        void consume();
        
        /**
         * @return true if this event has been consumed by a prior handler
         */
        boolean isConsumed();
    }
    
    /**
     * Registration handle for hotbar slot filters.
     */
    interface HotbarFilterRegistration {
        /**
         * Unregister this filter.
         */
        void unregister();
        
        /**
         * @return true if this registration is still active
         */
        boolean isActive();
    }
}
