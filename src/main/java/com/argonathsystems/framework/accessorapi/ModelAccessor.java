package com.argonathsystems.framework.accessorapi;

import java.util.UUID;

/**
 * Accessor for entity model, animation, and appearance operations.
 * 
 * <p>Provides platform-agnostic control over entity visuals including:
 * <ul>
 *   <li>Model/skin changes</li>
 *   <li>Animation playback</li>
 *   <li>Equipment visualization</li>
 *   <li>Visual effects (glow, scale)</li>
 * </ul>
 * 
 * @author Argonath Systems
 * @since 1.1.0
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
    UUID spawnModel(String modelId, double x, double y, double z);
    
    /**
     * Removes a model from the world.
     * 
     * @param modelId The model UUID
     */
    void removeModel(UUID modelId);
    
    /**
     * Plays an animation on an entity.
     * 
     * @param entityId The entity UUID
     * @param animationId The animation identifier
     */
    void playAnimation(UUID entityId, String animationId);
    
    /**
     * Plays an animation on an entity with loop control.
     * 
     * @param entityId The entity UUID
     * @param animationId The animation identifier
     * @param loop Whether to loop the animation
     */
    default void playAnimation(UUID entityId, String animationId, boolean loop) {
        playAnimation(entityId, animationId);
    }
    
    /**
     * Stops a specific animation on an entity.
     * 
     * @param entityId The entity UUID
     * @param animationId The animation to stop
     */
    default void stopAnimation(UUID entityId, String animationId) {
        // Default no-op for backward compatibility
    }
    
    /**
     * Stops all animations on an entity.
     * 
     * @param entityId The entity UUID
     */
    default void stopAllAnimations(UUID entityId) {
        // Default no-op for backward compatibility
    }
    
    /**
     * Sets the model for an entity.
     * 
     * @param entityId The entity UUID
     * @param modelId The model identifier
     */
    default void setModel(UUID entityId, String modelId) {
        // Default no-op for backward compatibility
    }
    
    /**
     * Sets the skin/texture for an entity.
     * 
     * @param entityId The entity UUID
     * @param skinId The skin identifier
     */
    default void setSkin(UUID entityId, String skinId) {
        // Default no-op for backward compatibility
    }
    
    /**
     * Sets the model variant (body type, etc.).
     * 
     * @param entityId The entity UUID
     * @param variantId The variant identifier
     */
    default void setModelVariant(UUID entityId, String variantId) {
        // Default no-op for backward compatibility
    }
    
    /**
     * Sets equipment in a slot for visual display.
     * 
     * @param entityId The entity UUID
     * @param slot The equipment slot (mainhand, offhand, head, chest, legs, feet)
     * @param itemId The item identifier to display
     */
    default void setEquipment(UUID entityId, String slot, String itemId) {
        // Default no-op for backward compatibility
    }
    
    /**
     * Clears equipment from a slot.
     * 
     * @param entityId The entity UUID
     * @param slot The equipment slot to clear
     */
    default void clearEquipment(UUID entityId, String slot) {
        // Default no-op for backward compatibility
    }
    
    /**
     * Sets the scale of an entity.
     * 
     * @param entityId The entity UUID
     * @param scale Scale multiplier (1.0 = normal size)
     */
    default void setScale(UUID entityId, float scale) {
        // Default no-op for backward compatibility
    }
    
    /**
     * Sets whether an entity has a glow effect.
     * 
     * @param entityId The entity UUID
     * @param glowing Whether to show glow
     */
    default void setGlowing(UUID entityId, boolean glowing) {
        // Default no-op for backward compatibility
    }
    
    /**
     * Sets the glow color for an entity.
     * 
     * @param entityId The entity UUID
     * @param color RGB color value
     */
    default void setGlowColor(UUID entityId, int color) {
        // Default no-op for backward compatibility
    }
}

