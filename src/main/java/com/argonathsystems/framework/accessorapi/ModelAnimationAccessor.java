package com.argonathsystems.framework.accessorapi;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Accessor interface for model animation discovery.
 * 
 * <p>Implemented in the adapter layer to query Hytale's ModelAsset API
 * and retrieve animation metadata from model assets. This enables
 * auto-discovery of animations and their associated sound events.
 * 
 * <h2>Specification Reference</h2>
 * <ul>
 *   <li>SF-NPC-041: NPC Audio Integration</li>
 *   <li>IMPL-PLAN-2026-Q1-NPC-QUEST-ANIMATION: Phase 1</li>
 * </ul>
 * 
 * <h2>Hytale SDK Integration</h2>
 * <p>This accessor wraps the following Hytale SDK APIs:
 * <ul>
 *   <li>{@code ModelAsset.getAnimationSetMap()} → Map of animation sets</li>
 *   <li>{@code ModelAsset$AnimationSet.getAnimations()} → Individual animations</li>
 *   <li>{@code ModelAsset$Animation.getSoundEventId()} → Native sound pairing</li>
 * </ul>
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2026-01-30
 */
public interface ModelAnimationAccessor {
    
    /**
     * Retrieves all animation sets for a model asset.
     * 
     * <p>Animation sets group related animations (e.g., "idle", "combat", "social").
     * Most models have a "default" animation set containing all standard animations.
     * 
     * @param modelAssetId The model asset identifier (e.g., "model:humanoid_villager")
     * @return Map of animation set name to animation set details, empty if model not found
     */
    Map<String, AnimationSetInfo> getAnimationSets(String modelAssetId);
    
    /**
     * Gets all animations from a specific animation set.
     * 
     * @param modelAssetId The model asset identifier
     * @param animationSetName The name of the animation set (e.g., "default", "combat")
     * @return List of animations in the set, empty if not found
     */
    List<AnimationInfo> getAnimations(String modelAssetId, String animationSetName);
    
    /**
     * Gets the default animation set (usually "default" or the first set).
     * 
     * @param modelAssetId The model asset identifier
     * @return The default animation set, or empty if model has no animations
     */
    Optional<AnimationSetInfo> getDefaultAnimationSet(String modelAssetId);
    
    /**
     * Discovers all animations that have sound events attached.
     * 
     * <p>The Hytale SDK supports native animation-sound pairing at the model level.
     * This method returns all such pairings for easy discovery.
     * 
     * @param modelAssetId The model asset identifier
     * @return List of animation-sound pairs, may be empty
     */
    List<AnimationSoundPair> getAnimationsWithSounds(String modelAssetId);
    
    /**
     * Gets a specific animation by ID from any animation set.
     * 
     * @param modelAssetId The model asset identifier
     * @param animationId The animation identifier
     * @return Animation info, or empty if not found
     */
    Optional<AnimationInfo> getAnimation(String modelAssetId, String animationId);
    
    /**
     * Checks if a model asset has any animations.
     * 
     * @param modelAssetId The model asset identifier
     * @return true if the model has at least one animation
     */
    default boolean hasAnimations(String modelAssetId) {
        return !getAnimationSets(modelAssetId).isEmpty();
    }
    
    /**
     * Gets all animation IDs for a model (flattened from all sets).
     * 
     * @param modelAssetId The model asset identifier
     * @return List of all animation IDs
     */
    default List<String> getAllAnimationIds(String modelAssetId) {
        return getAnimationSets(modelAssetId).values().stream()
            .flatMap(set -> set.animations().stream())
            .map(AnimationInfo::animationId)
            .distinct()
            .toList();
    }
    
    // ========================================================================
    // Data Records
    // ========================================================================
    
    /**
     * Information about an animation set from a model asset.
     * 
     * <p>An animation set groups related animations that can be played together
     * or in sequence. Sets often have timing configuration for random playback.
     * 
     * @param name The animation set name (e.g., "default", "idle", "combat")
     * @param animations List of animations in this set
     * @param nextAnimationDelayMin Minimum delay before next random animation (seconds)
     * @param nextAnimationDelayMax Maximum delay before next random animation (seconds)
     */
    record AnimationSetInfo(
        String name,
        List<AnimationInfo> animations,
        float nextAnimationDelayMin,
        float nextAnimationDelayMax
    ) {
        /**
         * Creates a minimal animation set with just a name and animations.
         */
        public static AnimationSetInfo of(String name, List<AnimationInfo> animations) {
            return new AnimationSetInfo(name, animations, 0f, 0f);
        }
        
        /**
         * Gets an animation by ID from this set.
         */
        public Optional<AnimationInfo> getAnimation(String animationId) {
            return animations.stream()
                .filter(a -> a.animationId().equals(animationId))
                .findFirst();
        }
        
        /**
         * Gets all animations that have sound events.
         */
        public List<AnimationInfo> getAnimationsWithSounds() {
            return animations.stream()
                .filter(a -> a.soundEventId() != null && !a.soundEventId().isEmpty())
                .toList();
        }
    }
    
    /**
     * Information about a single animation from a model asset.
     * 
     * <p>Contains all metadata needed to play the animation and its associated
     * sound event (if any).
     * 
     * @param animationId The animation identifier (used in playAnimation calls)
     * @param soundEventId The associated sound event ID, or null if none
     * @param speed Animation playback speed multiplier (1.0 = normal)
     * @param blendingDuration Duration to blend into this animation (seconds)
     * @param looping Whether the animation loops continuously
     * @param weight Animation weight for blending with other animations
     * @param footstepIntervals Frame intervals for footstep sounds, may be null
     */
    record AnimationInfo(
        String animationId,
        String soundEventId,
        float speed,
        float blendingDuration,
        boolean looping,
        float weight,
        int[] footstepIntervals
    ) {
        /**
         * Creates a minimal animation info with just the ID.
         */
        public static AnimationInfo of(String animationId) {
            return new AnimationInfo(animationId, null, 1.0f, 0.1f, false, 1.0f, null);
        }
        
        /**
         * Creates animation info with a sound event.
         */
        public static AnimationInfo withSound(String animationId, String soundEventId) {
            return new AnimationInfo(animationId, soundEventId, 1.0f, 0.1f, false, 1.0f, null);
        }
        
        /**
         * Creates a looping animation.
         */
        public static AnimationInfo looping(String animationId) {
            return new AnimationInfo(animationId, null, 1.0f, 0.1f, true, 1.0f, null);
        }
        
        /**
         * Checks if this animation has an associated sound event.
         */
        public boolean hasSound() {
            return soundEventId != null && !soundEventId.isEmpty();
        }
        
        /**
         * Converts to an AnimationSoundPair if this animation has a sound.
         */
        public Optional<AnimationSoundPair> toSoundPair() {
            if (hasSound()) {
                return Optional.of(new AnimationSoundPair(animationId, soundEventId));
            }
            return Optional.empty();
        }
    }
    
    /**
     * A pairing of an animation with its associated sound event.
     * 
     * <p>Represents a native animation-sound pairing discovered from the model.
     * When the animation triggers, the sound should play simultaneously.
     * 
     * @param animationId The animation identifier
     * @param soundEventId The sound event identifier
     */
    record AnimationSoundPair(
        String animationId,
        String soundEventId
    ) {
        /**
         * Creates a pair from an animation info if it has a sound.
         */
        public static Optional<AnimationSoundPair> from(AnimationInfo info) {
            return info.toSoundPair();
        }
    }
}
