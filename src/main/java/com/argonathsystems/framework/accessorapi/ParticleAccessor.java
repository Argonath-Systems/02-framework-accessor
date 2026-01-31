package com.argonathsystems.framework.accessorapi;

import java.util.UUID;

/**
 * Accessor for particle effects.
 * 
 * <p>Provides platform-agnostic particle spawning for visual effects.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 */
public interface ParticleAccessor {

    /**
     * Spawn particles at a location for everyone nearby.
     * 
     * @param particleId Particle type identifier
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @param count Number of particles to spawn
     * @param offsetX X spread/offset
     * @param offsetY Y spread/offset
     * @param offsetZ Z spread/offset
     * @param speed Particle speed
     */
    void spawnParticle(String particleId, double x, double y, double z,
                       int count, double offsetX, double offsetY, double offsetZ, double speed);

    /**
     * Spawn particles at a location for everyone nearby with custom color.
     * 
     * @param particleId Particle type identifier
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @param count Number of particles to spawn
     * @param offsetX X spread/offset
     * @param offsetY Y spread/offset
     * @param offsetZ Z spread/offset
     * @param speed Particle speed
     * @param color Hex color string (e.g., "#ffd700")
     */
    void spawnParticle(String particleId, double x, double y, double z,
                       int count, double offsetX, double offsetY, double offsetZ, double speed,
                       String color);

    /**
     * Spawn particles visible only to a specific player.
     * 
     * @param playerId Player to show particles to
     * @param particleId Particle type identifier
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @param count Number of particles to spawn
     * @param offsetX X spread/offset
     * @param offsetY Y spread/offset
     * @param offsetZ Z spread/offset
     * @param speed Particle speed
     */
    void spawnParticle(UUID playerId, String particleId, double x, double y, double z,
                       int count, double offsetX, double offsetY, double offsetZ, double speed);

    /**
     * Spawn particles visible only to a specific player with custom color.
     * 
     * @param playerId Player to show particles to
     * @param particleId Particle type identifier
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     * @param count Number of particles to spawn
     * @param offsetX X spread/offset
     * @param offsetY Y spread/offset
     * @param offsetZ Z spread/offset
     * @param speed Particle speed
     * @param color Hex color string (e.g., "#ffd700")
     */
    void spawnParticle(UUID playerId, String particleId, double x, double y, double z,
                       int count, double offsetX, double offsetY, double offsetZ, double speed,
                       String color);

    /**
     * Spawn a trail of particles between two points.
     * 
     * @param playerId Player to show to (null for everyone)
     * @param particleId Particle type identifier
     * @param x1 Start X
     * @param y1 Start Y
     * @param z1 Start Z
     * @param x2 End X
     * @param y2 End Y
     * @param z2 End Z
     * @param density Particles per block distance
     */
    void spawnParticleLine(UUID playerId, String particleId,
                           double x1, double y1, double z1,
                           double x2, double y2, double z2,
                           double density);
}
