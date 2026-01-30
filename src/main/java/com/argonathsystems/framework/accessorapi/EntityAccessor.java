package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.data.DataValue;
import com.argonathsystems.framework.accessorapi.dto.EntityData;
import com.argonathsystems.framework.accessorapi.dto.LocationData;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * Accessor for entity-related operations.
 * 
 * @version 2.0.0 - Updated metadata methods to use DataValue
 */
public interface EntityAccessor {
    
    /**
     * Get entity data by UUID.
     * @param entityId The UUID of the entity.
     * @return Optional entity data.
     */
    Optional<EntityData> getEntity(UUID entityId);
    
    /**
     * Get all entities in a world/zone.
     * @param worldName The world name.
     * @return Collection of entity data.
     */
    Collection<EntityData> getEntities(String worldName);

    /**
     * Get entities near a location.
     * @param location The center location.
     * @param radius The radius to search.
     * @return Collection of entity data.
     */
    Collection<EntityData> getEntitiesNear(LocationData location, double radius);
    
    /**
     * Spawn an entity at a location.
     * @param type The entity type identifier.
     * @param location The spawn location.
     * @return Optional entity data if spawned successfully.
     */
    Optional<EntityData> spawnEntity(String type, LocationData location);
    
    /**
     * Remove/despawn an entity.
     * @param entityId The UUID of the entity to remove.
     */
    void removeEntity(UUID entityId);
    
    /**
     * Damage an entity.
     * @param entityId The UUID of the entity.
     * @param amount The amount of damage.
     */
    void damage(UUID entityId, int amount);
    
    /**
     * Heal an entity.
     * @param entityId The UUID of the entity.
     * @param amount The amount to heal.
     */
    void heal(UUID entityId, int amount);
    
    /**
     * Navigate an entity to a target location.
     * @param entityId The UUID of the entity.
     * @param target The target location.
     */
    void navigateTo(UUID entityId, LocationData target);
    
    /**
     * Teleport an entity to a location instantly.
     * @param entityId The UUID of the entity.
     * @param target The target location.
     */
    void teleport(UUID entityId, LocationData target);
    
    /**
     * Remove/despawn an entity by UUID.
     * This is an alias for removeEntity.
     * @param entityId The UUID of the entity.
     */
    default void remove(UUID entityId) {
        removeEntity(entityId);
    }
    
    /**
     * Set metadata on an entity.
     * @param entityId The UUID of the entity.
     * @param key The metadata key.
     * @param value The metadata value (type-safe).
     */
    void setMetadata(UUID entityId, String key, DataValue value);
    
    /**
     * Get metadata from an entity.
     * @param entityId The UUID of the entity.
     * @param key The metadata key.
     * @return Optional metadata value.
     */
    Optional<DataValue> getMetadata(UUID entityId, String key);
    
    // Convenience methods for common types
    
    /**
     * Set string metadata.
     */
    default void setMetadataString(UUID entityId, String key, String value) {
        setMetadata(entityId, key, DataValue.of(value));
    }
    
    /**
     * Get string metadata.
     */
    default Optional<String> getMetadataString(UUID entityId, String key) {
        return getMetadata(entityId, key).flatMap(DataValue::asString);
    }
    
    /**
     * Set integer metadata.
     */
    default void setMetadataInt(UUID entityId, String key, int value) {
        setMetadata(entityId, key, DataValue.of(value));
    }
    
    /**
     * Get integer metadata.
     */
    default Optional<Integer> getMetadataInt(UUID entityId, String key) {
        return getMetadata(entityId, key).flatMap(DataValue::asInt);
    }
    
    /**
     * Set boolean metadata.
     */
    default void setMetadataBool(UUID entityId, String key, boolean value) {
        setMetadata(entityId, key, DataValue.of(value));
    }
    
    /**
     * Get boolean metadata.
     */
    default Optional<Boolean> getMetadataBool(UUID entityId, String key) {
        return getMetadata(entityId, key).flatMap(DataValue::asBool);
    }
    
    // ========================================================================
    // Mount/Riding Operations
    // ========================================================================
    
    /**
     * Mount an entity onto another entity (rider mounts the mount).
     * 
     * @param riderId The UUID of the entity to be the rider (e.g., player)
     * @param mountId The UUID of the entity to be mounted (e.g., horse)
     * @return true if mounting was successful, false otherwise
     */
    boolean mountEntity(UUID riderId, UUID mountId);
    
    /**
     * Dismount a rider from their current mount.
     * 
     * @param riderId The UUID of the entity currently riding
     * @return true if dismounting was successful, false if not mounted
     */
    boolean dismountEntity(UUID riderId);
    
    /**
     * Get the entity that the specified entity is currently riding.
     * 
     * @param riderId The UUID of the rider entity
     * @return Optional containing the mount's UUID, empty if not riding
     */
    Optional<UUID> getMountedEntity(UUID riderId);
    
    /**
     * Get all passengers currently riding a mount entity.
     * 
     * @param mountId The UUID of the mount entity
     * @return Collection of rider UUIDs, empty if no passengers
     */
    Collection<UUID> getPassengers(UUID mountId);
    
    /**
     * Check if an entity is currently mounted/riding another entity.
     * 
     * @param entityId The UUID of the entity to check
     * @return true if the entity is mounted, false otherwise
     */
    default boolean isMounted(UUID entityId) {
        return getMountedEntity(entityId).isPresent();
    }
    
    /**
     * Check if an entity has any passengers (is being ridden).
     * 
     * @param entityId The UUID of the entity to check
     * @return true if the entity has passengers, false otherwise
     */
    default boolean hasPassengers(UUID entityId) {
        return !getPassengers(entityId).isEmpty();
    }
}
