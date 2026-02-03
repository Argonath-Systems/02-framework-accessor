package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.dto.ItemData;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Accessor for inventory operations.
 * 
 * <p>Provides platform-agnostic inventory management.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 */
public interface InventoryAccessor {

    /**
     * Get all items in a player's inventory.
     * 
     * @param playerId Player's unique identifier
     * @return List of items in the inventory
     */
    List<ItemData> getInventoryContents(UUID playerId);

    /**
     * Get the item in a specific slot.
     * 
     * @param playerId Player's unique identifier
     * @param slot Slot index
     * @return Optional containing the item, empty if slot is empty
     */
    Optional<ItemData> getItem(UUID playerId, int slot);

    /**
     * Set the item in a specific slot.
     * 
     * @param playerId Player's unique identifier
     * @param slot Slot index
     * @param item Item to place, or null to clear
     */
    void setItem(UUID playerId, int slot, ItemData item);

    /**
     * Add an item to the player's inventory.
     * 
     * @param playerId Player's unique identifier
     * @param item Item to add
     * @return Remaining items that couldn't be added (empty if all added)
     */
    Optional<ItemData> addItem(UUID playerId, ItemData item);

    /**
     * Remove an item from the player's inventory.
     * 
     * @param playerId Player's unique identifier
     * @param itemId Item type to remove
     * @param amount Amount to remove
     * @return true if the full amount was removed
     */
    boolean removeItem(UUID playerId, String itemId, int amount);

    /**
     * Check if the player has an item.
     * 
     * @param playerId Player's unique identifier
     * @param itemId Item type to check
     * @param amount Minimum amount required
     * @return true if the player has at least the specified amount
     */
    boolean hasItem(UUID playerId, String itemId, int amount);

    /**
     * Check if the player has an item (at least 1).
     * 
     * @param playerId Player's unique identifier
     * @param itemId Item type to check
     * @return true if the player has at least 1
     */
    default boolean hasItem(UUID playerId, String itemId) {
        return hasItem(playerId, itemId, 1);
    }

    /**
     * Count how many of an item the player has.
     * 
     * @param playerId Player's unique identifier
     * @param itemId Item type to count
     * @return Total count across all slots
     */
    int countItem(UUID playerId, String itemId);

    /**
     * Get the item in the player's main hand.
     * 
     * @param playerId Player's unique identifier
     * @return Optional containing the held item
     */
    Optional<ItemData> getMainHandItem(UUID playerId);

    /**
     * Get the item in a specific hotbar slot.
     * 
     * <p>This method specifically accesses the hotbar section (slots 0-8),
     * as opposed to {@link #getItem(UUID, int)} which uses combined inventory slots.
     * 
     * @param playerId Player's unique identifier
     * @param hotbarSlot Hotbar slot index (0-8)
     * @return Optional containing the item, empty if slot is empty or out of range
     */
    Optional<ItemData> getHotbarItem(UUID playerId, int hotbarSlot);

    /**
     * Get the number of empty slots in the player's inventory.
     * 
     * @param playerId Player's unique identifier
     * @return Number of empty slots
     */
    int getEmptySlots(UUID playerId);

    /**
     * Clear the player's entire inventory.
     * 
     * @param playerId Player's unique identifier
     */
    void clearInventory(UUID playerId);

    // ============================================================
    // Container Operations (for instanced loot)
    // ============================================================

    /**
     * Get the contents of a container as seen by a specific player.
     * Used for per-player instanced loot containers.
     * 
     * @param playerId Player viewing the container
     * @param containerId Container identifier
     * @return List of items in the container
     */
    List<ItemData> getContainerContents(UUID playerId, String containerId);

    /**
     * Set the contents of a container as seen by a specific player.
     * Used for per-player instanced loot containers.
     * 
     * @param playerId Player viewing the container
     * @param containerId Container identifier
     * @param items Items to populate the container with
     */
    void setContainerContents(UUID playerId, String containerId, List<ItemData> items);

    /**
     * Open a container view for a player.
     * 
     * @param playerId Player to show the container to
     * @param containerId Container identifier
     * @param title Container title to display
     * @param size Container size (number of slots)
     */
    void openContainer(UUID playerId, String containerId, String title, int size);

    /**
     * Close any open container for a player.
     * 
     * @param playerId Player to close container for
     */
    void closeContainer(UUID playerId);
    
    // ============================================================
    // Slot Blocking (SM-UI-050)
    // ============================================================
    
    /**
     * Register a filter to block item placement in specific hotbar slots.
     * 
     * <p>This allows mods to prevent players from placing items in locked
     * slots (e.g., for action-bound hotbar slots).
     * 
     * <p>The filter receives (playerId, slotIndex) and should return:
     * <ul>
     *   <li>{@code true} to BLOCK item placement</li>
     *   <li>{@code false} to ALLOW item placement</li>
     * </ul>
     * 
     * <h2>Usage Example</h2>
     * <pre>{@code
     * inventoryAccessor.registerHotbarSlotBlockFilter((playerId, slotIndex) -> {
     *     // Block slots 7,8,9 (indices 6,7,8) from item placement
     *     return isSlotLocked(playerId, slotIndex);
     * });
     * }</pre>
     * 
     * @param filter The filter function: (playerId, slotIndex) -> shouldBlock
     * @return Registration handle for unregistering, or null if not supported
     */
    default SlotBlockRegistration registerHotbarSlotBlockFilter(
            java.util.function.BiPredicate<UUID, Integer> filter) {
        // Default implementation does nothing (not all accessors support this)
        return null;
    }
    
    /**
     * Registration handle for slot block filters.
     */
    interface SlotBlockRegistration {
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
