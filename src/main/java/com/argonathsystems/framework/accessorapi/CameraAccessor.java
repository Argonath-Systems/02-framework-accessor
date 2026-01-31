package com.argonathsystems.framework.accessorapi;

import java.util.UUID;

/**
 * Accessor interface for camera operations.
 * 
 * <p>Provides platform-agnostic camera control for cinematic sequences,
 * transitions, and visual effects. Implementations handle the actual
 * camera manipulation through the game engine's API.
 * 
 * <h2>Features</h2>
 * <ul>
 *   <li>Position and rotation control</li>
 *   <li>State save/restore</li>
 *   <li>Visual effects (shake, letterbox, depth of field)</li>
 *   <li>Cinematic mode toggle</li>
 * </ul>
 * 
 * <h2>Usage</h2>
 * <pre>{@code
 * // Get current state
 * CameraState state = cameraAccessor.getCameraState(playerId);
 * 
 * // Apply shake effect
 * cameraAccessor.applyShake(playerId, 0.5f, 1000);
 * 
 * // Enable letterbox for cutscene
 * cameraAccessor.setLetterboxMode(playerId, true);
 * }</pre>
 * 
 * <h2>Specification Reference</h2>
 * <ul>
 *   <li>SF-NPC-044: Dialogue Cinematic Camera</li>
 *   <li>IMPL-PLAN-2026-Q1-NPC-QUEST-ANIMATION: Phase 6</li>
 * </ul>
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2026-01-31
 * @see com.argonathsystems.framework.ui.cinematic.CinematicCameraService
 */
public interface CameraAccessor {
    
    // ========================================================================
    // State Management
    // ========================================================================
    
    /**
     * Gets the current camera state for a player.
     * 
     * @param playerId The player UUID
     * @return Current camera state, or null if not available
     */
    CameraState getCameraState(UUID playerId);
    
    /**
     * Sets the complete camera state for a player.
     * 
     * @param playerId The player UUID
     * @param state The state to apply
     */
    void setCameraState(UUID playerId, CameraState state);
    
    // ========================================================================
    // Position and Rotation
    // ========================================================================
    
    /**
     * Sets the camera position.
     * 
     * @param playerId The player UUID
     * @param position The position vector (x, y, z)
     */
    void setCameraPosition(UUID playerId, Vector3 position);
    
    /**
     * Sets the camera rotation.
     * 
     * @param playerId The player UUID
     * @param rotation The rotation vector (pitch, yaw)
     */
    void setCameraRotation(UUID playerId, Vector2 rotation);
    
    /**
     * Sets the camera to look at a specific position.
     * 
     * @param playerId The player UUID
     * @param target The target position to look at
     */
    default void lookAt(UUID playerId, Vector3 target) {
        CameraState state = getCameraState(playerId);
        if (state == null) return;
        
        Vector2 rotation = calculateLookAtRotation(state.position(), target);
        setCameraRotation(playerId, rotation);
    }
    
    // ========================================================================
    // Visual Effects
    // ========================================================================
    
    /**
     * Applies camera shake effect.
     * 
     * @param playerId The player UUID
     * @param intensity Shake intensity (0.0 to 1.0)
     * @param durationMs Duration in milliseconds
     */
    void applyShake(UUID playerId, float intensity, long durationMs);
    
    /**
     * Enables or disables letterbox mode (cinematic black bars).
     * 
     * @param playerId The player UUID
     * @param enabled Whether to enable letterbox
     */
    void setLetterboxMode(UUID playerId, boolean enabled);
    
    /**
     * Checks if letterbox mode is enabled.
     * 
     * @param playerId The player UUID
     * @return true if letterbox is enabled
     */
    boolean isLetterboxEnabled(UUID playerId);
    
    /**
     * Sets depth of field parameters.
     * 
     * @param playerId The player UUID
     * @param focalDistance Distance to the focus point
     * @param aperture Aperture size (smaller = more blur)
     */
    void setDepthOfField(UUID playerId, float focalDistance, float aperture);
    
    /**
     * Resets depth of field to default settings.
     * 
     * @param playerId The player UUID
     */
    void resetDepthOfField(UUID playerId);
    
    /**
     * Sets the field of view.
     * 
     * @param playerId The player UUID
     * @param fov Field of view in degrees
     */
    void setFieldOfView(UUID playerId, float fov);
    
    /**
     * Resets field of view to default.
     * 
     * @param playerId The player UUID
     */
    void resetFieldOfView(UUID playerId);
    
    // ========================================================================
    // Cinematic Mode
    // ========================================================================
    
    /**
     * Enables cinematic mode for the player.
     * 
     * <p>This detaches the camera from the player's control and
     * allows programmatic manipulation.
     * 
     * @param playerId The player UUID
     */
    void enableCinematicMode(UUID playerId);
    
    /**
     * Disables cinematic mode and returns to normal camera.
     * 
     * @param playerId The player UUID
     */
    void disableCinematicMode(UUID playerId);
    
    /**
     * Checks if cinematic mode is active.
     * 
     * @param playerId The player UUID
     * @return true if in cinematic mode
     */
    boolean isInCinematicMode(UUID playerId);
    
    // ========================================================================
    // Helper Methods
    // ========================================================================
    
    /**
     * Calculates rotation to look at a target from a position.
     * 
     * @param from The camera position
     * @param to The target position
     * @return The rotation (pitch, yaw) to face the target
     */
    default Vector2 calculateLookAtRotation(Vector3 from, Vector3 to) {
        double dx = to.x() - from.x();
        double dy = to.y() - from.y();
        double dz = to.z() - from.z();
        
        double yaw = Math.toDegrees(Math.atan2(dx, dz));
        double pitch = Math.toDegrees(Math.atan2(-dy, Math.sqrt(dx * dx + dz * dz)));
        
        return new Vector2((float) pitch, (float) yaw);
    }
    
    // ========================================================================
    // Data Types
    // ========================================================================
    
    /**
     * Complete camera state snapshot.
     */
    record CameraState(
        Vector3 position,
        Vector2 rotation,
        float fov,
        boolean letterbox,
        float dofFocalDistance,
        float dofAperture
    ) {
        /**
         * Creates a default camera state.
         */
        public static CameraState defaultState() {
            return new CameraState(
                new Vector3(0, 0, 0),
                new Vector2(0, 0),
                70.0f,
                false,
                10.0f,
                1.0f
            );
        }
    }
    
    /**
     * 3D position vector.
     */
    record Vector3(float x, float y, float z) {
        /**
         * Linear interpolation between two vectors.
         */
        public Vector3 lerp(Vector3 other, float t) {
            return new Vector3(
                x + (other.x - x) * t,
                y + (other.y - y) * t,
                z + (other.z - z) * t
            );
        }
        
        /**
         * Calculates distance to another vector.
         */
        public float distanceTo(Vector3 other) {
            float dx = other.x - x;
            float dy = other.y - y;
            float dz = other.z - z;
            return (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
        }
    }
    
    /**
     * 2D rotation vector (pitch, yaw).
     */
    record Vector2(float x, float y) {
        /**
         * Linear interpolation between two vectors.
         */
        public Vector2 lerp(Vector2 other, float t) {
            return new Vector2(
                x + (other.x - x) * t,
                y + (other.y - y) * t
            );
        }
    }
}
