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
     */
    Optional<EntityData> getEntity(UUID entityId);
    
    /**
     * Get all entities in a world/zone.
     */
    Collection<EntityData> getEntities(String worldName);

    /**
     * Get entities near a location.
     */
    Collection<EntityData> getEntitiesNear(LocationData location, double radius);
    
    /**
     * Spawn an entity at a location.
     */
    Optional<EntityData> spawnEntity(String type, LocationData location);
    
    /**
     * Remove/despawn an entity.
     */
    void removeEntity(UUID entityId);
    
    /**
     * Damage an entity.
     */
    void damage(UUID entityId, int amount);
    
    /**
     * Heal an entity.
     */
    void heal(UUID entityId, int amount);
}
