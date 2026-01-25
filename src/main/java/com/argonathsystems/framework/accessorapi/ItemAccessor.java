package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.dto.ItemData;
import com.argonathsystems.framework.accessorapi.dto.ItemDefinitionData;

import java.util.Collection;
import java.util.Optional;
import java.util.Set;

/**
 * Accessor for item-related operations.
 * 
 * <p>Provides platform-agnostic access to item definitions and manipulation.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 */
public interface ItemAccessor {

    /**
     * Get an item definition by ID.
     * 
     * @param itemId Item type identifier
     * @return Optional containing the item definition if it exists
     */
    Optional<ItemDefinitionData> getItemDefinition(String itemId);

    /**
     * Get all registered item definitions.
     * 
     * @return Collection of all item definitions
     */
    Collection<ItemDefinitionData> getAllItemDefinitions();

    /**
     * Get items matching a tag.
     * 
     * @param tag Item tag to filter by
     * @return Collection of items with the specified tag
     */
    Collection<ItemDefinitionData> getItemsByTag(String tag);

    /**
     * Get all tags for an item.
     * 
     * @param itemId Item type identifier
     * @return Set of tags on the item
     */
    Set<String> getItemTags(String itemId);

    /**
     * Check if an item exists.
     * 
     * @param itemId Item type identifier
     * @return true if the item type exists
     */
    default boolean itemExists(String itemId) {
        return getItemDefinition(itemId).isPresent();
    }

    /**
     * Create a new item instance.
     * 
     * @param itemId Item type identifier
     * @param amount Stack size
     * @return New item data instance
     */
    ItemData createItem(String itemId, int amount);

    /**
     * Create a new item instance with default amount of 1.
     * 
     * @param itemId Item type identifier
     * @return New item data instance
     */
    default ItemData createItem(String itemId) {
        return createItem(itemId, 1);
    }
}
