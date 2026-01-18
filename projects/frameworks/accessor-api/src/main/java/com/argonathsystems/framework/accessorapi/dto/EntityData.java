package com.argonathsystems.framework.accessorapi.dto;

import java.util.UUID;

/**
 * Platform-agnostic entity data.
 * 
 * @param id Entity's unique identifier
 * @param type Entity type identifier
 * @param customName Entity's custom name (if any)
 * @param location Entity's location
 * @param health Current health
 * @param maxHealth Maximum health
 */
public record EntityData(
    UUID id,
    String type,
    String customName,
    LocationData location,
    int health,
    int maxHealth
) {
    /**
     * Check if the entity is dead.
     * 
     * @return true if health is 0 or less
     */
    public boolean isDead() {
        return health <= 0;
    }

    /**
     * Get health as a percentage.
     * 
     * @return Health percentage (0.0 to 1.0)
     */
    public double healthPercent() {
        if (maxHealth <= 0) return 0.0;
        return (double) health / maxHealth;
    }

    /**
     * Check if the entity has a custom name.
     * 
     * @return true if custom name is present
     */
    public boolean hasCustomName() {
        return customName != null && !customName.isBlank();
    }
}
