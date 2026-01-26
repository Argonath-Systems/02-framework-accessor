package com.argonathsystems.framework.accessorapi;

import java.util.UUID;

/**
 * Accessor for 3D model and animation operations.
 * Used for testing model-related game features.
 */
public interface ModelAccessor {
    
    /**
     * Spawns a model at a location.
     * 
     * @param modelId The model identifier
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @return The spawned model's UUID
     */
    UUID spawnModel(String modelId, double x, double y, double z); // modelId should be UUID, is it modelname (ex my_mod:toto)?
    
    /**
     * Removes a model from the world.
     * 
     * @param modelId The model UUID
     */
    void removeModel(UUID modelId);
    
    /**
     * Plays an animation on a model.
     * 
     * @param modelId The model UUID
     * @param animationId The animation identifier
     */
    void playAnimation(UUID modelId, String animationId);
}
