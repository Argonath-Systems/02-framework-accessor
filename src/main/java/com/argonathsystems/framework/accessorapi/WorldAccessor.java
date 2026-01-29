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
    
    // ==================== ECS-AWARE CONTEXT PATTERNS (MIGRATION-001) ====================
    
    /**
     * Execute operation in world context (ECS thread-safe).
     * 
     * <p><b>MIGRATION-001</b>: This ensures operations execute on the correct world thread
     * with proper ECS access to entity stores and component systems.</p>
     * 
     * @param operation Operation to execute in world context
     * @since MIGRATION-001
     */
    default void execute(Runnable operation) {
        // Default: execute directly (not thread-safe)
        // Platform implementations should override with proper world thread execution
        operation.run();
    }
    
    /**
     * Execute async operation with world context.
     * 
     * @param operation Operation that returns a value
     * @return CompletableFuture with the result
     * @since MIGRATION-001
     */
    default <T> java.util.concurrent.CompletableFuture<T> executeAsync(
            java.util.function.Supplier<T> operation) {
        return java.util.concurrent.CompletableFuture.supplyAsync(operation);
    }
    
    /**
     * Execute operation with world context.
     * 
     * @param operation Operation with world context parameter
     * @since MIGRATION-001
     */
    default void withWorld(java.util.function.Consumer<WorldContext> operation) {
        operation.accept(new DefaultWorldContext(this));
    }
    
    /**
     * Context for ECS-safe world operations.
     * 
     * <p>Provides access to world operations within the correct execution context.</p>
     * 
     * @since MIGRATION-001
     */
    interface WorldContext {
        /**
         * Spawn an entity at a location.
         * @param entityType Entity type identifier
         * @param location Spawn location
         */
        void spawnEntity(String entityType, LocationData location);
        
        /**
         * Set a block at a location.
         * @param location Block location
         * @param blockType Block type identifier
         */
        void setBlock(LocationData location, String blockType);
        
        /**
         * Get block type at location.
         * @param location Location to check
         * @return Block type identifier
         */
        String getBlockType(LocationData location);
        
        /**
         * Get biome at location.
         * @param location Location to check
         * @return Biome identifier
         */
        String getBiome(LocationData location);
    }
    
    /**
     * Default implementation of WorldContext.
     */
    record DefaultWorldContext(WorldAccessor accessor) implements WorldContext {
        @Override
        public void spawnEntity(String entityType, LocationData location) {
            throw new UnsupportedOperationException(
                "Not yet implemented: spawnEntity() requires platform-specific implementation"
            );
        }
        
        @Override
        public void setBlock(LocationData location, String blockType) {
            // Cannot call setBlock without world object in current API
            throw new UnsupportedOperationException(
                "Not yet implemented: setBlock() requires refactored API without Object world parameter"
            );
        }
        
        @Override
        public String getBlockType(LocationData location) {
            return accessor.getBlockType(location);
        }
        
        @Override
        public String getBiome(LocationData location) {
            return accessor.getBiome(location);
        }
    }
}
