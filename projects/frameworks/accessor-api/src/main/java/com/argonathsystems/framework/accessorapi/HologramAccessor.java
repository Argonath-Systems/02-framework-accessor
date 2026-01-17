package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.dto.LocationData;

import java.util.UUID;

/**
 * Accessor for creating holographic displays/text in the world.
 */
public interface HologramAccessor {
    
    /**
     * Create a hologram.
     * @return UUID of the created hologram
     */
    UUID createHologram(LocationData location, String... lines);
    
    /**
     * Update lines of an existing hologram.
     */
    void updateHologram(UUID hologramId, String... lines);
    
    /**
     * Teleport a hologram.
     */
    void moveHologram(UUID hologramId, LocationData newLocation);
    
    /**
     * Remove a hologram.
     */
    void removeHologram(UUID hologramId);
}
