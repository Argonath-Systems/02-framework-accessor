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
}
