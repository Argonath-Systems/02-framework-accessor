package com.argonathsystems.framework.accessorapi;

/**
 * Accessor for block/voxel operations.
 * Used for testing world manipulation features.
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
     * Sets the block type at a location.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @param blockType The block type ID
     */
    void setBlockType(int x, int y, int z, String blockType);
    
    /**
     * Breaks a block at a location.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     */
    void breakBlock(int x, int y, int z);
}
