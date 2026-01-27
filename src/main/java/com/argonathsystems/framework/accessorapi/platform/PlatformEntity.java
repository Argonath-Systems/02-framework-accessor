package com.argonathsystems.framework.accessorapi.platform;

import java.util.UUID;

/**
 * Marker interface for platform-specific entity objects.
 * 
 * <p>This interface should be implemented by wrapper classes that hold
 * platform-specific entity objects (e.g., Hytale's Entity or Player classes).
 * 
 * <p>This approach provides type safety while avoiding generic Object parameters.
 * 
 * <h3>Usage Example:</h3>
 * <pre>{@code
 * // Platform adapter creates wrapper
 * record HytaleEntityWrapper(com.hytale.api.entity.Entity entity)
 *     implements PlatformEntity {
 *     @Override
 *     public UUID getEntityId() {
 *         return entity.getUniqueId();
 *     }
 * }
 * 
 * // Then use in accessor
 * UUID playerId = playerAccessor.getPlayerId(new HytaleEntityWrapper(hytalePlayer));
 * }</pre>
 * 
 * @author Argonath Systems Team
 * @version 2.0.0
 * @since 2.0.0
 */
public interface PlatformEntity {
    
    /**
     * Gets the unique identifier of this entity.
     * 
     * @return The entity's UUID
     */
    UUID getEntityId();
}
