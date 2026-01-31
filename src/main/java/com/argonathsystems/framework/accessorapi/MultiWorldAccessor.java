package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.dto.LocationData;
import com.argonathsystems.framework.accessorapi.dto.TeleportResult;
import com.argonathsystems.framework.accessorapi.dto.WorldCreateConfig;
import com.argonathsystems.framework.accessorapi.dto.WorldData;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Accessor for multi-world management operations.
 * 
 * <p>Provides platform-agnostic operations for creating, managing, and navigating
 * between persistent worlds. Unlike {@link InstanceAccessor} which handles transient
 * isolated instances, this accessor manages permanent server worlds.
 * 
 * <p>This interface is separate from {@link WorldAccessor} which provides single-world
 * operations like block placement, biome queries, and chunk management.
 * 
 * <h2>Key Features</h2>
 * <ul>
 *   <li>World creation with configurable generators (normal, flat, void)</li>
 *   <li>World loading/unloading for resource management</li>
 *   <li>Cross-world player teleportation</li>
 *   <li>Per-world game rules and configuration</li>
 * </ul>
 * 
 * <h2>Specification Reference</h2>
 * <ul>
 *   <li>SF-WORLD-050: World Manager Framework</li>
 *   <li>WM-L3-001: MultiWorldAccessor Interface</li>
 * </ul>
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.2.0
 * @see WorldAccessor for single-world operations
 * @see InstanceAccessor for transient instance management
 */
public interface MultiWorldAccessor {

    // ==================== World Lifecycle ====================

    /**
     * Create a new persistent world with the specified configuration.
     * 
     * <p>This operation is asynchronous as it involves world generation.
     * The returned CompletableFuture completes when the world is ready for players.
     * 
     * @param config Configuration for the new world
     * @return CompletableFuture containing the world data if successful
     * @throws IllegalArgumentException if world name already exists
     */
    CompletableFuture<WorldData> createWorld(WorldCreateConfig config);

    /**
     * Remove a world from the server.
     * 
     * <p>All players will be teleported to the hub/default world before removal.
     * This operation is irreversible when deleteFiles is true.
     * 
     * @param worldName The name of the world to remove
     * @param deleteFiles Whether to delete world files from disk
     * @return CompletableFuture completing when world is removed
     * @throws IllegalArgumentException if world is the default world
     */
    CompletableFuture<Void> removeWorld(String worldName, boolean deleteFiles);

    /**
     * Load an existing world from disk.
     * 
     * @param worldName The name of the world to load
     * @return CompletableFuture containing the world data
     * @throws IllegalStateException if world is already loaded
     */
    CompletableFuture<WorldData> loadWorld(String worldName);

    /**
     * Unload a world from memory.
     * 
     * <p>All players will be teleported to the default world before unloading.
     * 
     * @param worldName The name of the world to unload
     * @param save Whether to save world data before unloading
     * @return CompletableFuture completing when world is unloaded
     * @throws IllegalArgumentException if world is the default world
     */
    CompletableFuture<Void> unloadWorld(String worldName, boolean save);

    // ==================== World Query ====================

    /**
     * Get all worlds (loaded and unloaded).
     * 
     * @return Collection of all world data
     */
    Collection<WorldData> getWorlds();

    /**
     * Get only currently loaded worlds.
     * 
     * @return Collection of loaded world data
     */
    Collection<WorldData> getLoadedWorlds();

    /**
     * Get world data by name.
     * 
     * @param name The world name
     * @return Optional containing world data if exists
     */
    Optional<WorldData> getWorld(String name);

    /**
     * Get world data by UUID.
     * 
     * @param uuid The world UUID
     * @return Optional containing world data if exists
     */
    Optional<WorldData> getWorldByUuid(UUID uuid);

    /**
     * Check if a world is currently loaded.
     * 
     * @param name The world name
     * @return true if world is loaded
     */
    boolean isWorldLoaded(String name);

    /**
     * Check if a world exists (on disk or in memory).
     * 
     * @param name The world name
     * @return true if world exists
     */
    boolean worldExists(String name);

    /**
     * Get the default/hub world name.
     * 
     * @return The default world name
     */
    String getDefaultWorldName();

    // ==================== World Configuration ====================

    /**
     * Set a world rule/setting.
     * 
     * <p>Common rules include:
     * <ul>
     *   <li>{@code pvp_enabled} - boolean</li>
     *   <li>{@code fall_damage_enabled} - boolean</li>
     *   <li>{@code mob_spawning} - boolean</li>
     *   <li>{@code block_ticking} - boolean</li>
     *   <li>{@code weather_enabled} - boolean</li>
     *   <li>{@code game_time_paused} - boolean</li>
     * </ul>
     * 
     * @param worldName The world name
     * @param rule The rule key
     * @param value The rule value
     */
    void setWorldRule(String worldName, String rule, Object value);

    /**
     * Get a world rule/setting.
     * 
     * @param worldName The world name
     * @param rule The rule key
     * @return Optional containing the rule value if set
     */
    Optional<Object> getWorldRule(String worldName, String rule);

    /**
     * Get all rules for a world.
     * 
     * @param worldName The world name
     * @return Map of rule keys to values
     */
    Map<String, Object> getWorldRules(String worldName);

    /**
     * Set the spawn location for a world.
     * 
     * @param worldName The world name
     * @param location The spawn location
     */
    void setSpawnLocation(String worldName, LocationData location);

    /**
     * Get the spawn location for a world.
     * 
     * @param worldName The world name
     * @return Optional containing spawn location if set
     */
    Optional<LocationData> getSpawnLocation(String worldName);

    /**
     * Set the game mode for a world.
     * 
     * @param worldName The world name
     * @param gameMode The game mode (SURVIVAL, CREATIVE, ADVENTURE, SPECTATOR)
     */
    void setGameMode(String worldName, GameModeType gameMode);

    /**
     * Get the game mode for a world.
     * 
     * @param worldName The world name
     * @return The game mode
     */
    GameModeType getGameMode(String worldName);

    // ==================== Player Teleportation ====================

    /**
     * Teleport a player to a specific location in a world.
     * 
     * @param playerId The UUID of the player
     * @param worldName The target world name
     * @param location The target location (null for world spawn)
     * @return CompletableFuture containing the teleport result
     */
    CompletableFuture<TeleportResult> teleportToWorld(
        UUID playerId,
        String worldName,
        LocationData location
    );

    /**
     * Teleport a player to a world's spawn point.
     * 
     * @param playerId The UUID of the player
     * @param worldName The target world name
     * @return CompletableFuture containing the teleport result
     */
    default CompletableFuture<TeleportResult> teleportToSpawn(UUID playerId, String worldName) {
        return teleportToWorld(playerId, worldName, null);
    }

    /**
     * Get the world a player is currently in.
     * 
     * @param playerId The UUID of the player
     * @return Optional containing world name if player is online
     */
    Optional<String> getPlayerWorld(UUID playerId);

    /**
     * Get all players in a specific world.
     * 
     * @param worldName The world name
     * @return Collection of player UUIDs in the world
     */
    Collection<UUID> getWorldPlayers(String worldName);

    /**
     * Get the player count in a specific world.
     * 
     * @param worldName The world name
     * @return Number of players in the world
     */
    default int getWorldPlayerCount(String worldName) {
        return getWorldPlayers(worldName).size();
    }

    // ==================== World Types ====================

    /**
     * Game mode types for worlds.
     */
    enum GameModeType {
        SURVIVAL,
        CREATIVE,
        ADVENTURE,
        SPECTATOR
    }
}
