package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.dto.LocationData;

import java.util.UUID;

/**
 * Accessor for creating holographic displays/text in the world.
 */
public interface HologramAccessor {
    
    /**
     * Create a hologram.
     * @param location The location to spawn at.
     * @param lines The lines of text to display.
     * @return UUID of the created hologram
     */
    UUID createHologram(LocationData location, String... lines);
    
    /**
     * Update lines of an existing hologram.
     * @param hologramId The hologram UUID.
     * @param lines The new lines of text.
     */
    void updateHologram(UUID hologramId, String... lines);
    
    /**
     * Teleport a hologram.
     * @param hologramId The hologram UUID.
     * @param newLocation The new location.
     */
    void moveHologram(UUID hologramId, LocationData newLocation);
    
    /**
     * Remove a hologram.
     * @param hologramId The hologram UUID.
     */
    void removeHologram(UUID hologramId);
}
