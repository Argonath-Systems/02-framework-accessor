package com.argonathsystems.framework.accessorapi.dto;

import java.util.UUID;

/**
 * Platform-agnostic player data.
 * 
 * @param id Player's unique identifier
 * @param name Player's display name
 * @param health Current health
 * @param maxHealth Maximum health
 */
public record PlayerData(
    UUID id,
    String name,
    int health,
    int maxHealth
) {
    /**
     * Check if the player is at full health.
     * 
     * @return true if health equals max health
     */
    public boolean isFullHealth() {
        return health >= maxHealth;
    }

    /**
     * Check if the player is dead.
     * 
     * @return true if health is 0 or less
     */
    public boolean isDead() {
        return health <= 0;
    }

    /**
     * Get health as a percentage (0.0 to 1.0).
     * 
     * @return Health percentage
     */
    public double healthPercent() {
        if (maxHealth <= 0) return 0.0;
        return (double) health / maxHealth;
    }
}
