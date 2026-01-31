package com.argonathsystems.framework.accessorapi;

import java.util.Map;
import java.util.UUID;

/**
 * Accessor for 3D rendering operations in UI contexts.
 * 
 * <p>Provides platform-agnostic control over 3D entity previews,
 * typically used in character creation screens, item previews,
 * and other UI elements that display 3D models.
 * 
 * <p>This accessor is distinct from {@link ModelAccessor} which handles
 * world-space entity models. RenderAccessor handles UI-space 3D renders.
 * 
 * <h2>Usage Example</h2>
 * <pre>{@code
 * RenderAccessor render = AccessorRegistry.getProvider().getRenderAccessor();
 * 
 * // Show a character preview in the creation UI
 * Map<String, Object> data = Map.of(
 *     "model", "models/races/human.hym",
 *     "scale", 1.0f
 * );
 * render.showEntityPreview(playerId, "character_preview", data);
 * 
 * // Rotate the preview
 * render.setPreviewRotation(playerId, "character_preview", 45.0f);
 * 
 * // Update equipment on preview
 * render.setPreviewEquipment(playerId, "character_preview", 
 *     Map.of("chest", "leather_armor", "weapon", "iron_sword"));
 * 
 * // Hide when done
 * render.hideEntityPreview(playerId, "character_preview");
 * }</pre>
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2026-01-31
 */
public interface RenderAccessor {
    
    /**
     * Shows a 3D entity preview for a player in a UI context.
     * 
     * <p>The preview is displayed in a designated UI viewport, not in the game world.
     * Multiple previews can be active simultaneously with different preview IDs.
     * 
     * @param playerId The player to show the preview to
     * @param previewId Unique identifier for this preview (e.g., "character_preview")
     * @param previewData Configuration data for the preview including:
     *   <ul>
     *     <li>{@code model} - Path to the model asset</li>
     *     <li>{@code skin} - Path to the texture/skin</li>
     *     <li>{@code scale} - Scale multiplier (1.0 = normal)</li>
     *     <li>{@code animations} - Array of animation IDs to cycle</li>
     *     <li>{@code equipment} - Map of slot to item ID</li>
     *     <li>{@code pose} - Initial pose/animation to display</li>
     *   </ul>
     */
    void showEntityPreview(UUID playerId, String previewId, Map<String, Object> previewData);
    
    /**
     * Updates an existing entity preview with new data.
     * 
     * <p>Use this to change the model, skin, or other properties without
     * destroying and recreating the preview.
     * 
     * @param playerId The player whose preview to update
     * @param previewId The preview identifier
     * @param previewData New configuration data (replaces existing)
     */
    void updateEntityPreview(UUID playerId, String previewId, Map<String, Object> previewData);
    
    /**
     * Hides and removes an entity preview.
     * 
     * @param playerId The player whose preview to hide
     * @param previewId The preview identifier
     */
    void hideEntityPreview(UUID playerId, String previewId);
    
    /**
     * Sets the rotation of a preview entity.
     * 
     * <p>This is typically called in response to mouse drag events
     * to allow the player to rotate and view the model from different angles.
     * 
     * @param playerId The player whose preview to rotate
     * @param previewId The preview identifier
     * @param rotationDegrees Rotation in degrees (0-360)
     */
    void setPreviewRotation(UUID playerId, String previewId, float rotationDegrees);
    
    /**
     * Sets equipment on a preview entity for visualization.
     * 
     * <p>Equipment is displayed on the model without affecting any game state.
     * Common slots include: mainhand, offhand, head, chest, legs, feet.
     * 
     * @param playerId The player whose preview to update
     * @param previewId The preview identifier
     * @param equipment Map of slot name to item identifier
     */
    void setPreviewEquipment(UUID playerId, String previewId, Map<String, String> equipment);
    
    /**
     * Sets the animation playing on a preview entity.
     * 
     * @param playerId The player whose preview to update
     * @param previewId The preview identifier
     * @param animationId The animation to play
     * @param loop Whether to loop the animation
     */
    default void setPreviewAnimation(UUID playerId, String previewId, String animationId, boolean loop) {
        // Default no-op for implementations that don't support animation control
    }
    
    /**
     * Sets the scale of a preview entity.
     * 
     * @param playerId The player whose preview to update
     * @param previewId The preview identifier
     * @param scale Scale multiplier (1.0 = normal size)
     */
    default void setPreviewScale(UUID playerId, String previewId, float scale) {
        // Default no-op for implementations that don't support scale control
    }
    
    /**
     * Checks if a player has an active preview.
     * 
     * @param playerId The player to check
     * @param previewId The preview identifier
     * @return true if the preview is currently active
     */
    default boolean hasActivePreview(UUID playerId, String previewId) {
        return false;
    }
    
    /**
     * Sets the lighting for a preview.
     * 
     * @param playerId The player whose preview to update
     * @param previewId The preview identifier
     * @param lightingPreset Lighting preset name (e.g., "standard", "dramatic", "soft")
     */
    default void setPreviewLighting(UUID playerId, String previewId, String lightingPreset) {
        // Default no-op for implementations that don't support lighting control
    }
    
    /**
     * Sets the background for a preview viewport.
     * 
     * @param playerId The player whose preview to update
     * @param previewId The preview identifier
     * @param backgroundId Background identifier or path
     */
    default void setPreviewBackground(UUID playerId, String previewId, String backgroundId) {
        // Default no-op for implementations that don't support background control
    }
}
