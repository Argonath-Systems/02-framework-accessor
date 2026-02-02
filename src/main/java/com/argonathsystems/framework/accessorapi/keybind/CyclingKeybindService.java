package com.argonathsystems.framework.accessorapi.keybind;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Service for managing cycling keybind state and execution.
 * 
 * <p>This service manages multiple hotbar slots configured as cycling keybinds.
 * Each slot can have its own cycle group, and players maintain independent
 * state for each slot.</p>
 * 
 * <h2>Architecture</h2>
 * <pre>
 * [Packet Filter] → [CyclingKeybindService] → [Action Executor]
 *                          ↓
 *                   [CycleState Manager]
 *                          ↓
 *                   [Feedback Renderer]
 * </pre>
 * 
 * <h2>Usage</h2>
 * <pre>{@code
 * CyclingKeybindService service = ...;
 * 
 * // Handle a key press (called by packet filter)
 * service.handleSlotPress(playerId, slotIndex, originalSlot);
 * 
 * // Register a custom handler
 * service.registerHandler("mount.summon_last", (playerId) -> {
 *     mountService.summonLastMount(playerId);
 * });
 * }</pre>
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since SF-ARCHITECTURE-028
 */
public interface CyclingKeybindService {
    
    // =========================================================================
    // Configuration
    // =========================================================================
    
    /**
     * Check if cycling is enabled for a specific slot.
     * 
     * @param slotIndex The hotbar slot index (0-9)
     * @return true if cycling is enabled for this slot
     */
    boolean isSlotEnabled(int slotIndex);
    
    /**
     * Get the set of all enabled cycle slot indices.
     * 
     * @return Set of slot indices (0-9) that have cycling enabled
     */
    Set<Integer> getEnabledSlots();
    
    /**
     * Get the cycle group for a specific slot.
     * 
     * @param slotIndex The hotbar slot index
     * @return The cycle group, or empty if not configured
     */
    Optional<CycleGroup> getCycleGroup(int slotIndex);
    
    /**
     * Get the cycle group by ID.
     * 
     * @param groupId The group ID
     * @return The cycle group, or empty if not found
     */
    Optional<CycleGroup> getCycleGroupById(String groupId);
    
    /**
     * Get all configured cycle groups.
     * 
     * @return Map of slot index to cycle group
     */
    Map<Integer, CycleGroup> getAllCycleGroups();
    
    // =========================================================================
    // State Management
    // =========================================================================
    
    /**
     * Get the current cycle state for a player and slot.
     * 
     * @param playerId Player UUID
     * @param slotIndex Hotbar slot index
     * @return The state, or empty if none exists
     */
    Optional<CycleState> getState(UUID playerId, int slotIndex);
    
    /**
     * Get or create the cycle state for a player and slot.
     * 
     * @param playerId Player UUID
     * @param slotIndex Hotbar slot index
     * @return The existing or newly created state
     */
    CycleState getOrCreateState(UUID playerId, int slotIndex);
    
    /**
     * Reset a player's cycle state for a slot.
     * 
     * @param playerId Player UUID
     * @param slotIndex Hotbar slot index
     */
    void resetState(UUID playerId, int slotIndex);
    
    /**
     * Reset all cycle states for a player.
     * 
     * @param playerId Player UUID
     */
    void resetAllStates(UUID playerId);
    
    /**
     * Clear all state for a player (e.g., on disconnect).
     * 
     * @param playerId Player UUID
     */
    void clearPlayerState(UUID playerId);
    
    // =========================================================================
    // Cycle Operations
    // =========================================================================
    
    /**
     * Handle a slot press event (called by packet filter).
     * 
     * <p>This is the main entry point for processing cycling keybind presses.
     * It will:</p>
     * <ol>
     *   <li>Check if cycling is enabled for the slot</li>
     *   <li>Check for double-tap (execute current action)</li>
     *   <li>Otherwise, advance the cycle and show feedback</li>
     * </ol>
     * 
     * @param playerId Player who pressed the key
     * @param slotIndex The target slot index (the cycle slot)
     * @return Result of handling the press
     */
    CycleResult handleSlotPress(UUID playerId, int slotIndex);
    
    /**
     * Advance the cycle for a player and slot.
     * 
     * @param playerId Player UUID
     * @param slotIndex Hotbar slot index
     * @return The new current action
     */
    CycleAction advanceCycle(UUID playerId, int slotIndex);
    
    /**
     * Go back one step in the cycle.
     * 
     * @param playerId Player UUID
     * @param slotIndex Hotbar slot index
     * @return The new current action
     */
    CycleAction goBackCycle(UUID playerId, int slotIndex);
    
    /**
     * Get the current action without advancing.
     * 
     * @param playerId Player UUID
     * @param slotIndex Hotbar slot index
     * @return The current action, or empty if no state
     */
    Optional<CycleAction> getCurrentAction(UUID playerId, int slotIndex);
    
    /**
     * Execute the current action for a player and slot.
     * 
     * @param playerId Player UUID
     * @param slotIndex Hotbar slot index
     * @return true if execution was successful
     */
    boolean executeCurrentAction(UUID playerId, int slotIndex);
    
    // =========================================================================
    // Group Management
    // =========================================================================
    
    /**
     * Switch a player to a different cycle group for a slot.
     * 
     * @param playerId Player UUID
     * @param slotIndex Hotbar slot index
     * @param groupId The new group ID
     * @return true if switch was successful
     */
    boolean switchGroup(UUID playerId, int slotIndex, String groupId);
    
    /**
     * Get available groups for a player (based on permissions).
     * 
     * @param playerId Player UUID
     * @param slotIndex Hotbar slot index
     * @return List of available group IDs
     */
    List<String> getAvailableGroups(UUID playerId, int slotIndex);
    
    // =========================================================================
    // Handler Registration
    // =========================================================================
    
    /**
     * Register a custom action handler.
     * 
     * <p>Handler actions use the format "handler:id" in configuration.
     * The handler is invoked when that action is executed.</p>
     * 
     * @param handlerId The handler ID (e.g., "mount.summon_last")
     * @param handler The handler function receiving player UUID
     */
    void registerHandler(String handlerId, Consumer<UUID> handler);
    
    /**
     * Unregister a custom action handler.
     * 
     * @param handlerId The handler ID to unregister
     */
    void unregisterHandler(String handlerId);
    
    /**
     * Check if a handler is registered.
     * 
     * @param handlerId The handler ID
     * @return true if registered
     */
    boolean hasHandler(String handlerId);
    
    // =========================================================================
    // Configuration Management
    // =========================================================================
    
    /**
     * Reload configuration from disk.
     */
    void reloadConfig();
    
    /**
     * Register a cycle group programmatically.
     * 
     * @param group The cycle group to register
     */
    void registerCycleGroup(CycleGroup group);
    
    /**
     * Unregister a cycle group.
     * 
     * @param slotIndex The slot to unregister
     */
    void unregisterCycleGroup(int slotIndex);
    
    // =========================================================================
    // Result Types
    // =========================================================================
    
    /**
     * Result of handling a cycle slot press.
     */
    record CycleResult(
        ResultType type,
        CycleAction currentAction,
        CycleAction nextAction,
        String message
    ) {
        public enum ResultType {
            /** Advanced to next action, showing feedback */
            ADVANCED,
            /** Double-tap detected, executed current action */
            EXECUTED,
            /** Single-action slot, executed immediately */
            INSTANT_EXECUTE,
            /** Slot not enabled for cycling */
            NOT_ENABLED,
            /** Player doesn't have permission for this cycle */
            NO_PERMISSION,
            /** No actions configured for this slot */
            NO_ACTIONS,
            /** Error during execution */
            ERROR
        }
        
        public boolean isSuccess() {
            return type == ResultType.ADVANCED || 
                   type == ResultType.EXECUTED || 
                   type == ResultType.INSTANT_EXECUTE;
        }
        
        public boolean shouldShowFeedback() {
            return type == ResultType.ADVANCED;
        }
        
        public static CycleResult advanced(CycleAction current, CycleAction next) {
            return new CycleResult(ResultType.ADVANCED, current, next, null);
        }
        
        public static CycleResult executed(CycleAction action) {
            return new CycleResult(ResultType.EXECUTED, action, null, "Executed: " + action.display());
        }
        
        public static CycleResult instantExecute(CycleAction action) {
            return new CycleResult(ResultType.INSTANT_EXECUTE, action, null, null);
        }
        
        public static CycleResult notEnabled() {
            return new CycleResult(ResultType.NOT_ENABLED, null, null, "Slot not configured for cycling");
        }
        
        public static CycleResult noPermission() {
            return new CycleResult(ResultType.NO_PERMISSION, null, null, "No permission for this cycle");
        }
        
        public static CycleResult error(String message) {
            return new CycleResult(ResultType.ERROR, null, null, message);
        }
    }
}
