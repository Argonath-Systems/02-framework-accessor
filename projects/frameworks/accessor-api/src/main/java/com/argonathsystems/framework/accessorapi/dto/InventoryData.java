package com.argonathsystems.framework.accessorapi.dto;

import java.util.List;
import java.util.Optional;

/**
 * Platform-agnostic inventory data.
 * 
 * @param title Inventory title
 * @param size Number of slots
 * @param contents Items in the inventory (sparse list or full list)
 */
public record InventoryData(
    String title,
    int size,
    List<ItemData> contents
) {
    /**
     * Check if the inventory is full.
     * 
     * @return true if no empty slots remain (assuming simple count)
     */
    public boolean isFull() {
        return contents.size() >= size;
    }

    /**
     * Get item at a specific index if the list supports it or find it.
     * Note: This implementation depends on how contents are populated.
     * 
     * @param index Slot index
     * @return Optional item
     */
    public Optional<ItemData> getItem(int index) {
        if (index >= 0 && index < contents.size()) {
            return Optional.ofNullable(contents.get(index));
        }
        return Optional.empty();
    }
}
