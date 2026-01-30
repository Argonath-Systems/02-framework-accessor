package com.argonathsystems.framework.accessorapi.dto;

import com.argonathsystems.framework.accessorapi.data.DataValue;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/**
 * Platform-agnostic instance data representing an isolated world instance.
 * 
 * <p>Used for dungeons, raids, housing, and other instanced content.
 * 
 * @param instanceId Unique identifier for this instance
 * @param worldName The generated world name for this instance
 * @param instanceType Type identifier (e.g., "dungeon", "raid", "housing")
 * @param ownerId Owner of the instance (party leader, guild, etc.)
 * @param state Current instance state
 * @param playerIds UUIDs of players currently in the instance
 * @param maxPlayers Maximum allowed players
 * @param createdAt When the instance was created
 * @param expiresAt When the instance will auto-expire
 * @param spawnLocation Default spawn location within instance
 * @param returnLocation Location to return players when leaving
 * @param metadata Custom metadata storage
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.1.0
 */
public record InstanceData(
    UUID instanceId,
    String worldName,
    String instanceType,
    UUID ownerId,
    InstanceState state,
    Set<UUID> playerIds,
    int maxPlayers,
    Instant createdAt,
    Instant expiresAt,
    LocationData spawnLocation,
    LocationData returnLocation,
    Map<String, DataValue> metadata
) {
    /**
     * Canonical constructor with validation.
     */
    public InstanceData {
        Objects.requireNonNull(instanceId, "instanceId");
        Objects.requireNonNull(worldName, "worldName");
        Objects.requireNonNull(instanceType, "instanceType");
        Objects.requireNonNull(ownerId, "ownerId");
        Objects.requireNonNull(state, "state");
        Objects.requireNonNull(playerIds, "playerIds");
        Objects.requireNonNull(createdAt, "createdAt");
        Objects.requireNonNull(expiresAt, "expiresAt");
        Objects.requireNonNull(spawnLocation, "spawnLocation");
        Objects.requireNonNull(returnLocation, "returnLocation");
        Objects.requireNonNull(metadata, "metadata");
        
        // Defensive copy of mutable collections
        playerIds = Set.copyOf(playerIds);
        metadata = Map.copyOf(metadata);
    }

    /**
     * Check if the instance is active (not expired or destroyed).
     * 
     * @return true if instance is active
     */
    public boolean isActive() {
        return state == InstanceState.ACTIVE && !isExpired();
    }

    /**
     * Check if the instance has expired.
     * 
     * @return true if past expiration time
     */
    public boolean isExpired() {
        return Instant.now().isAfter(expiresAt);
    }

    /**
     * Check if a player is in this instance.
     * 
     * @param playerId Player UUID to check
     * @return true if player is in instance
     */
    public boolean hasPlayer(UUID playerId) {
        return playerIds.contains(playerId);
    }

    /**
     * Check if instance is at capacity.
     * 
     * @return true if instance is full
     */
    public boolean isFull() {
        return playerIds.size() >= maxPlayers;
    }

    /**
     * Get the number of players currently in instance.
     * 
     * @return Player count
     */
    public int playerCount() {
        return playerIds.size();
    }

    /**
     * Check if instance is empty (no players).
     * 
     * @return true if no players in instance
     */
    public boolean isEmpty() {
        return playerIds.isEmpty();
    }

    /**
     * Get metadata value as string.
     * 
     * @param key Metadata key
     * @return String value or null
     */
    public String getMetadataString(String key) {
        DataValue value = metadata.get(key);
        if (value instanceof DataValue.StringValue sv) {
            return sv.value();
        }
        return null;
    }

    /**
     * Get metadata value as integer.
     * 
     * @param key Metadata key
     * @param defaultValue Default value if not found
     * @return Integer value or default
     */
    public int getMetadataInt(String key, int defaultValue) {
        DataValue value = metadata.get(key);
        if (value instanceof DataValue.IntValue iv) {
            return iv.value();
        }
        return defaultValue;
    }

    /**
     * Instance lifecycle states.
     */
    public enum InstanceState {
        /**
         * Instance is being created/generated.
         */
        CREATING,
        
        /**
         * Instance is active and accepting players.
         */
        ACTIVE,
        
        /**
         * Instance is being destroyed/cleaned up.
         */
        DESTROYING,
        
        /**
         * Instance has been destroyed.
         */
        DESTROYED,
        
        /**
         * Instance is paused (no updates, players frozen).
         */
        PAUSED
    }
}
