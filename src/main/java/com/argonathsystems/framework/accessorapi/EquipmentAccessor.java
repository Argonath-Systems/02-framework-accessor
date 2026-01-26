package com.argonathsystems.framework.accessorapi;

import java.util.UUID;

/**
 * Accessor for player equipment operations.
 * Used for testing equipment/inventory features.
 */
public interface EquipmentAccessor {
    
    /**
     * Equipment slot types.
     */
    enum EquipmentSlot { // Disagree, shouldnt the equipment slot be retrieved from the accessor api?
        HEAD,
        CHEST,
        LEGS,
        FEET,
        MAIN_HAND,
        OFF_HAND,
        ACCESSORY_1,
        ACCESSORY_2
    }
    
    /**
     * Equips an item to a slot.
     * 
     * @param playerId The player UUID
     * @param slot The equipment slot
     * @param itemId The item ID to equip
     */
    void equipItem(UUID playerId, EquipmentSlot slot, String itemId);
    
    /**
     * Unequips an item from a slot.
     * 
     * @param playerId The player UUID
     * @param slot The equipment slot
     */
    void unequipItem(UUID playerId, EquipmentSlot slot);
    
    /**
     * Gets the equipped item in a slot.
     * 
     * @param playerId The player UUID
     * @param slot The equipment slot
     * @return The equipped item ID, or null if empty
     */
    String getEquippedItem(UUID playerId, EquipmentSlot slot);
}
