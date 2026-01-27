package com.argonathsystems.framework.accessorapi.dto;

import com.argonathsystems.framework.accessorapi.data.DataValue;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Platform-agnostic item instance data.
 * 
 * @param instanceId Unique instance identifier (for tracking specific items)
 * @param itemId Item type identifier
 * @param amount Stack size
 * @param durability Current durability (-1 if not applicable)
 * @param maxDurability Maximum durability (-1 if not applicable)
 * @param customData Custom NBT/metadata as key-value pairs (type-safe)
 * 
 * @version 2.0.0 - Changed customData from Map<String, Object> to Map<String, DataValue>
 */
public record ItemData(
    UUID instanceId,
    String itemId,
    int amount,
    int durability,
    int maxDurability,
    Map<String, DataValue> customData
) {
    /**
     * Create a simple item with no durability or custom data.
     * 
     * @param itemId Item type identifier
     * @param amount Stack size
     */
    public ItemData(String itemId, int amount) {
        this(UUID.randomUUID(), itemId, amount, -1, -1, Map.of());
    }

    /**
     * Check if this item has durability.
     * 
     * @return true if the item has durability
     */
    public boolean hasDurability() {
        return maxDurability > 0;
    }

    /**
     * Check if this item is damaged.
     * 
     * @return true if durability is less than max
     */
    public boolean isDamaged() {
        return hasDurability() && durability < maxDurability;
    }

    /**
     * Get durability as a percentage (0.0 to 1.0).
     * 
     * @return Durability percentage, or 1.0 if no durability
     */
    public double durabilityPercent() {
        if (!hasDurability()) return 1.0;
        return (double) durability / maxDurability;
    }

    /**
     * Check if the item type matches.
     * 
     * @param otherItemId Item ID to compare
     * @return true if item IDs match
     */
    public boolean isType(String otherItemId) {
        return itemId.equals(otherItemId);
    }

    /**
     * Create a copy with a different amount.
     * 
     * @param newAmount New stack size
     * @return New item data
     */
    public ItemData withAmount(int newAmount) {
        return new ItemData(instanceId, itemId, newAmount, durability, maxDurability, customData);
    }
    
    /**
     * Get string custom data value.
     */
    public Optional<String> getCustomString(String key) {
        DataValue value = customData.get(key);
        return value != null ? value.asString() : Optional.empty();
    }
    
    /**
     * Get integer custom data value.
     */
    public Optional<Integer> getCustomInt(String key) {
        DataValue value = customData.get(key);
        return value != null ? value.asInt() : Optional.empty();
    }
    
    /**
     * Get boolean custom data value.
     */
    public Optional<Boolean> getCustomBool(String key) {
        DataValue value = customData.get(key);
        return value != null ? value.asBool() : Optional.empty();
    }
}
