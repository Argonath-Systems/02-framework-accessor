package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.dto.LocationData;

import java.util.Optional;

/**
 * Accessor for world-related operations.
 * 
 * <p>Provides platform-agnostic access to world, biome, and zone information.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 */
public interface WorldAccessor {

    /**
     * Get the current world name.
     * 
     * @return World name
     */
    String getWorldName();

    /**
     * Get the biome at a location.
     * 
     * @param location Location to check
     * @return Biome identifier
     */
    String getBiome(LocationData location);

    /**
     * Get the zone/region at a location.
     * 
     * @param location Location to check
     * @return Optional zone identifier, empty if no zone
     */
    Optional<String> getZone(LocationData location);

    /**
     * Get the current world time.
     * 
     * @return World time in ticks
     */
    long getWorldTime();

    /**
     * Check if it's daytime.
     * 
     * @return true if daytime
     */
    boolean isDaytime();

    /**
     * Check if it's currently raining/storming.
     * 
     * @return true if weather is active
     */
    boolean hasWeather();

    /**
     * Get the block type at a location.
     * 
     * @param location Location to check
     * @return Block type identifier
     */
    String getBlockType(LocationData location);

    /**
     * Check if a location is safe for spawning.
     * 
     * @param location Location to check
     * @return true if the location is safe
     */
    default boolean isSafeLocation(LocationData location) {
        // Default implementation - platforms may override
        return true;
    }

    /**
     * Find a safe spawn location near a point.
     * 
     * @param near Location to search near
     * @param radius Search radius
     * @return Optional safe location
     */
    Optional<LocationData> findSafeLocation(LocationData near, int radius);

    /**
     * Generate a chunk at the specified coordinates.
     * 
     * @param x Chunk X coordinate
     * @param z Chunk Z coordinate
     * @return A completion stage that completes when generation is finished.
     */
    java.util.concurrent.CompletableFuture<Boolean> generateChunk(int x, int z);

    /**
     * Unload a chunk at the specified coordinates.
     * 
     * @param x Chunk X coordinate
     * @param z Chunk Z coordinate
     * @return true if successful
     */
    boolean unloadChunk(int x, int z);

    /**
     * Set a block at the specified coordinates.
     * 
     * @param world World object (platform specific)
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @param blockId Block identifier
     */
    void setBlock(Object world, int x, int y, int z, String blockId);
}
