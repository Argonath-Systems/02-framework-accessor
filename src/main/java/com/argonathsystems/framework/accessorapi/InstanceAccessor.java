package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.data.DataValue;
import com.argonathsystems.framework.accessorapi.dto.InstanceData;
import com.argonathsystems.framework.accessorapi.dto.LocationData;

import java.time.Duration;
import java.time.Instant;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Accessor for instanced world management.
 * 
 * <p>Provides platform-agnostic operations for creating, managing, and destroying
 * isolated world instances for dungeons, raids, housing, and other instanced content.
 * 
 * <h2>Instance Lifecycle</h2>
 * <ol>
 *   <li>{@link #createInstance(InstanceConfig)} - Create a new isolated world instance</li>
 *   <li>{@link #teleportToInstance(UUID, UUID)} - Teleport players into the instance</li>
 *   <li>{@link #teleportFromInstance(UUID)} - Remove players from instance</li>
 *   <li>{@link #destroyInstance(UUID)} - Cleanup and unload the instance</li>
 * </ol>
 * 
 * <h2>Specification Reference</h2>
 * <ul>
 *   <li>DRS-L1-001: Instanced Content Engine</li>
 *   <li>DRS-L3-001: Instance Lifecycle Manager</li>
 *   <li>HLR-WORK-020: Housing Instances</li>
 * </ul>
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.1.0
 */
public interface InstanceAccessor {

    // ==================== Instance Lifecycle ====================

    /**
     * Create a new isolated world instance.
     * 
     * <p>This operation is asynchronous as it may involve world generation or copying.
     * The returned CompletableFuture completes when the instance is ready for players.
     * 
     * @param config Configuration for the new instance
     * @return CompletableFuture containing the instance data if successful
     */
    CompletableFuture<Optional<InstanceData>> createInstance(InstanceConfig config);

    /**
     * Destroy and cleanup an instance.
     * 
     * <p>All players will be teleported to their return locations before destruction.
     * This operation is asynchronous and irreversible.
     * 
     * @param instanceId The UUID of the instance to destroy
     * @return CompletableFuture completing when instance is fully destroyed
     */
    CompletableFuture<Void> destroyInstance(UUID instanceId);

    /**
     * Get instance data by ID.
     * 
     * @param instanceId The UUID of the instance
     * @return Optional containing instance data if exists
     */
    Optional<InstanceData> getInstance(UUID instanceId);

    /**
     * Get all active instances.
     * 
     * @return Collection of all active instance data
     */
    Collection<InstanceData> getAllInstances();

    /**
     * Get all instances of a specific type.
     * 
     * @param instanceType The instance type (e.g., "dungeon", "raid", "housing")
     * @return Collection of instances matching the type
     */
    Collection<InstanceData> getInstancesByType(String instanceType);

    // ==================== Player Management ====================

    /**
     * Teleport a player into an instance.
     * 
     * <p>The player's current location is saved as their return location.
     * 
     * @param playerId The UUID of the player
     * @param instanceId The UUID of the instance
     * @return true if teleportation succeeded
     */
    boolean teleportToInstance(UUID playerId, UUID instanceId);

    /**
     * Teleport a player into an instance at a specific location.
     * 
     * @param playerId The UUID of the player
     * @param instanceId The UUID of the instance
     * @param spawnLocation The location within the instance to spawn at
     * @return true if teleportation succeeded
     */
    boolean teleportToInstance(UUID playerId, UUID instanceId, LocationData spawnLocation);

    /**
     * Remove a player from their current instance.
     * 
     * <p>The player is teleported to their saved return location.
     * 
     * @param playerId The UUID of the player
     * @return true if the player was in an instance and removed
     */
    boolean teleportFromInstance(UUID playerId);

    /**
     * Check if a player is currently in an instance.
     * 
     * @param playerId The UUID of the player
     * @return true if the player is in an instance
     */
    boolean isInInstance(UUID playerId);

    /**
     * Get the instance a player is currently in.
     * 
     * @param playerId The UUID of the player
     * @return Optional containing instance ID if in an instance
     */
    Optional<UUID> getPlayerInstance(UUID playerId);

    /**
     * Get all players in an instance.
     * 
     * @param instanceId The UUID of the instance
     * @return Collection of player UUIDs in the instance
     */
    Collection<UUID> getInstancePlayers(UUID instanceId);

    // ==================== Instance State ====================

    /**
     * Set metadata on an instance.
     * 
     * @param instanceId The UUID of the instance
     * @param key The metadata key
     * @param value The metadata value
     */
    void setInstanceMetadata(UUID instanceId, String key, DataValue value);

    /**
     * Get metadata from an instance.
     * 
     * @param instanceId The UUID of the instance
     * @param key The metadata key
     * @return Optional containing the value if present
     */
    Optional<DataValue> getInstanceMetadata(UUID instanceId, String key);

    /**
     * Get all metadata for an instance.
     * 
     * @param instanceId The UUID of the instance
     * @return Map of all metadata key-value pairs
     */
    Map<String, DataValue> getAllInstanceMetadata(UUID instanceId);

    /**
     * Extend the instance duration.
     * 
     * @param instanceId The UUID of the instance
     * @param additionalTime Additional time to add to instance lifetime
     */
    void extendInstanceDuration(UUID instanceId, Duration additionalTime);

    /**
     * Get the remaining lifetime of an instance.
     * 
     * @param instanceId The UUID of the instance
     * @return Duration until instance expires, or empty if instance doesn't exist
     */
    Optional<Duration> getRemainingDuration(UUID instanceId);

    // ==================== Configuration ====================

    /**
     * Configuration for creating a new instance.
     * 
     * @param templateWorld The world template to copy (or "VOID" for empty)
     * @param instanceType Type identifier (e.g., "dungeon", "raid", "housing")
     * @param ownerId Owner of the instance (party leader, guild, etc.)
     * @param maxPlayers Maximum players allowed in instance
     * @param duration Maximum instance lifetime
     * @param spawnLocation Default spawn location relative to world origin
     * @param returnLocation Location to return players when leaving
     * @param metadata Initial metadata for the instance
     */
    record InstanceConfig(
        String templateWorld,
        String instanceType,
        UUID ownerId,
        int maxPlayers,
        Duration duration,
        LocationData spawnLocation,
        LocationData returnLocation,
        Map<String, DataValue> metadata
    ) {
        /**
         * Create a minimal instance configuration.
         * 
         * @param templateWorld World template name
         * @param instanceType Instance type
         * @param ownerId Owner UUID
         * @return Builder for additional configuration
         */
        public static Builder builder(String templateWorld, String instanceType, UUID ownerId) {
            return new Builder(templateWorld, instanceType, ownerId);
        }

        /**
         * Builder for InstanceConfig.
         */
        public static final class Builder {
            private final String templateWorld;
            private final String instanceType;
            private final UUID ownerId;
            private int maxPlayers = 5;
            private Duration duration = Duration.ofHours(2);
            private LocationData spawnLocation = new LocationData("", 0, 64, 0);
            private LocationData returnLocation = new LocationData("world", 0, 64, 0);
            private Map<String, DataValue> metadata = Map.of();

            private Builder(String templateWorld, String instanceType, UUID ownerId) {
                this.templateWorld = templateWorld;
                this.instanceType = instanceType;
                this.ownerId = ownerId;
            }

            public Builder maxPlayers(int maxPlayers) {
                this.maxPlayers = maxPlayers;
                return this;
            }

            public Builder duration(Duration duration) {
                this.duration = duration;
                return this;
            }

            public Builder spawnLocation(LocationData spawnLocation) {
                this.spawnLocation = spawnLocation;
                return this;
            }

            public Builder returnLocation(LocationData returnLocation) {
                this.returnLocation = returnLocation;
                return this;
            }

            public Builder metadata(Map<String, DataValue> metadata) {
                this.metadata = metadata;
                return this;
            }

            public InstanceConfig build() {
                return new InstanceConfig(
                    templateWorld, instanceType, ownerId, maxPlayers,
                    duration, spawnLocation, returnLocation, metadata
                );
            }
        }
    }
}
