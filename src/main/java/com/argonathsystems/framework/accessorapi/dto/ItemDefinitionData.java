package com.argonathsystems.framework.accessorapi.dto;

import java.util.Set;

/**
 * Platform-agnostic item type definition.
 * 
 * @param itemId Unique item type identifier
 * @param displayName Human-readable name
 * @param description Item description/lore
 * @param maxStackSize Maximum stack size
 * @param rarity Item rarity tier
 * @param tags Tags/categories for the item
 */
public record ItemDefinitionData(
    String itemId,
    String displayName,
    String description,
    int maxStackSize,
    ItemRarity rarity,
    Set<String> tags
) {
    /**
     * Item rarity levels.
     */
    public enum ItemRarity {
        /** Common rarity. */
        COMMON,
        /** Uncommon rarity. */
        UNCOMMON,
        /** Rare rarity. */
        RARE,
        /** Epic rarity. */
        EPIC,
        /** Legendary rarity. */
        LEGENDARY,
        /** Unique rarity. */
        UNIQUE
    }

    /**
     * Check if the item has a specific tag.
     * 
     * @param tag Tag to check
     * @return true if the item has the tag
     */
    public boolean hasTag(String tag) {
        return tags.contains(tag);
    }

    /**
     * Check if the item is stackable.
     * 
     * @return true if max stack size is greater than 1
     */
    public boolean isStackable() {
        return maxStackSize > 1;
    }
}
