package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.dto.EntityData;
import com.argonathsystems.framework.accessorapi.dto.LocationData;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * Accessor for entity-related operations.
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
}
