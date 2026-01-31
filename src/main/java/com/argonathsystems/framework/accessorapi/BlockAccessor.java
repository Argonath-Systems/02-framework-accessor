package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.dto.LocationData;

import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Accessor for block/voxel operations.
 * 
 * <p>Provides platform-agnostic access to block information and manipulation.
 * Used for detecting container types, block states, and world block operations.
 * 
 * @author Argonath Systems Team
 * @version 2.0.0
 */
public interface BlockAccessor {
    
    /**
     * Gets the block type at a location.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @return The block type ID
     */
    String getBlockType(int x, int y, int z);

    /**
     * Get the block type at a location in a specific world.
     * 
     * @param worldId World identifier
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @return Block type identifier (e.g., "chest", "barrel", "stone")
     */
    String getBlockType(String worldId, int x, int y, int z);

    /**
     * Get the block type at a location.
     * 
     * @param location The location
     * @return Block type identifier
     */
    default String getBlockType(LocationData location) {
        return getBlockType(location.world(), (int) location.x(), (int) location.y(), (int) location.z());
    }
    
    /**
     * Sets the block type at a location.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @param blockType The block type ID
     */
    void setBlockType(int x, int y, int z, String blockType);

    /**
     * Set the block at a location in a specific world.
     * 
     * @param worldId World identifier
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @param blockType Block type to set
     * @return true if successful
     */
    boolean setBlock(String worldId, int x, int y, int z, String blockType);
    
    /**
     * Breaks a block at a location.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     */
    void breakBlock(int x, int y, int z);

    // ============================================================
    // Container Operations (for instanced loot)
    // ============================================================

    /**
     * Check if a block at the location is a container.
     * 
     * @param worldId World identifier
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @return true if the block is a container (chest, barrel, etc.)
     */
    boolean isContainer(String worldId, int x, int y, int z);

    /**
     * Check if a block at the location is a container.
     * 
     * @param location The location
     * @return true if the block is a container
     */
    default boolean isContainer(LocationData location) {
        return isContainer(location.world(), (int) location.x(), (int) location.y(), (int) location.z());
    }

    /**
     * Get the container type at a location.
     * 
     * @param worldId World identifier
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @return Container type (e.g., "chest", "barrel", "shulker_box"), or empty if not a container
     */
    Optional<String> getContainerType(String worldId, int x, int y, int z);

    /**
     * Get the container type at a location.
     * 
     * @param location The location
     * @return Container type, or empty if not a container
     */
    default Optional<String> getContainerType(LocationData location) {
        return getContainerType(location.world(), (int) location.x(), (int) location.y(), (int) location.z());
    }

    /**
     * Get the container size (number of slots) at a location.
     * 
     * @param worldId World identifier
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @return Number of slots, or 0 if not a container
     */
    int getContainerSize(String worldId, int x, int y, int z);

    /**
     * Get all container locations within a chunk.
     * 
     * @param worldId World identifier
     * @param chunkX Chunk X coordinate
     * @param chunkZ Chunk Z coordinate
     * @return List of container locations in the chunk
     */
    List<LocationData> getContainersInChunk(String worldId, int chunkX, int chunkZ);

    /**
     * Get all container locations within a radius of a point.
     * 
     * @param worldId World identifier
     * @param centerX Center X coordinate
     * @param centerY Center Y coordinate
     * @param centerZ Center Z coordinate
     * @param radius Search radius in blocks
     * @return List of container locations within radius
     */
    List<LocationData> getContainersInRadius(String worldId, int centerX, int centerY, int centerZ, int radius);

    /**
     * Get the set of known container block types.
     * 
     * @return Set of container type identifiers
     */
    Set<String> getContainerTypes();

    /**
     * Check if a block is air/empty.
     * 
     * @param worldId World identifier
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @return true if the block is air
     */
    boolean isAir(String worldId, int x, int y, int z);

    /**
     * Check if a block is solid (can be walked on).
     * 
     * @param worldId World identifier
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @return true if the block is solid
     */
    boolean isSolid(String worldId, int x, int y, int z);
}
