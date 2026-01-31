package com.argonathsystems.framework.accessorapi.dto;

import com.argonathsystems.framework.accessorapi.data.DataValue;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Platform-agnostic world data representing a server world.
 * 
 * <p>Used for multi-world management operations including creation,
 * configuration, and queries.
 * 
 * @param uuid Unique identifier for this world
 * @param name The world's internal name (folder name)
 * @param displayName Human-readable display name
 * @param type World generation type
 * @param state Current world state
 * @param seed World generation seed
 * @param gameMode Default game mode for this world
 * @param spawnLocation Default spawn point
 * @param rules World rules/gamerules
 * @param playerCount Number of players currently in world
 * @param createdAt When the world was created
 * @param lastAccessedAt Last time a player was in the world
 * @param metadata Custom metadata storage
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.2.0
 */
public record WorldData(
    UUID uuid,
    String name,
    String displayName,
    WorldType type,
    WorldState state,
    long seed,
    String gameMode,
    LocationData spawnLocation,
    Map<String, Object> rules,
    int playerCount,
    Instant createdAt,
    Instant lastAccessedAt,
    Map<String, DataValue> metadata
) {
    /**
     * Canonical constructor with validation.
     */
    public WorldData {
        Objects.requireNonNull(uuid, "uuid");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(state, "state");
        Objects.requireNonNull(gameMode, "gameMode");
        Objects.requireNonNull(createdAt, "createdAt");
        
        displayName = displayName != null ? displayName : name;
        rules = rules != null ? Map.copyOf(rules) : Map.of();
        metadata = metadata != null ? Map.copyOf(metadata) : Map.of();
    }

    /**
     * Check if the world is currently loaded.
     * 
     * @return true if world is loaded and accessible
     */
    public boolean isLoaded() {
        return state == WorldState.ACTIVE || state == WorldState.READY;
    }

    /**
     * Check if the world has any players.
     * 
     * @return true if players are present
     */
    public boolean hasPlayers() {
        return playerCount > 0;
    }

    /**
     * Check if the world is empty (no players).
     * 
     * @return true if no players
     */
    public boolean isEmpty() {
        return playerCount == 0;
    }

    /**
     * Get a rule value with type casting.
     * 
     * @param key Rule key
     * @param type Expected type class
     * @param <T> Type parameter
     * @return The rule value or null if not found/wrong type
     */
    @SuppressWarnings("unchecked")
    public <T> T getRule(String key, Class<T> type) {
        Object value = rules.get(key);
        if (value != null && type.isInstance(value)) {
            return (T) value;
        }
        return null;
    }

    /**
     * Check if PvP is enabled in this world.
     * 
     * @return true if PvP is enabled
     */
    public boolean isPvpEnabled() {
        Boolean pvp = getRule("pvp_enabled", Boolean.class);
        return pvp != null && pvp;
    }

    /**
     * Check if mob spawning is enabled.
     * 
     * @return true if mob spawning is enabled
     */
    public boolean isMobSpawningEnabled() {
        Boolean spawning = getRule("mob_spawning", Boolean.class);
        return spawning == null || spawning; // Default true
    }

    /**
     * Create a builder for WorldData.
     * 
     * @param name World name
     * @return New builder instance
     */
    public static Builder builder(String name) {
        return new Builder(name);
    }

    /**
     * Builder for WorldData.
     */
    public static class Builder {
        private UUID uuid = UUID.randomUUID();
        private final String name;
        private String displayName;
        private WorldType type = WorldType.NORMAL;
        private WorldState state = WorldState.UNLOADED;
        private long seed = System.currentTimeMillis();
        private String gameMode = "SURVIVAL";
        private LocationData spawnLocation;
        private Map<String, Object> rules = Map.of();
        private int playerCount = 0;
        private Instant createdAt = Instant.now();
        private Instant lastAccessedAt;
        private Map<String, DataValue> metadata = Map.of();

        public Builder(String name) {
            this.name = Objects.requireNonNull(name);
        }

        public Builder uuid(UUID uuid) {
            this.uuid = uuid;
            return this;
        }

        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        public Builder type(WorldType type) {
            this.type = type;
            return this;
        }

        public Builder state(WorldState state) {
            this.state = state;
            return this;
        }

        public Builder seed(long seed) {
            this.seed = seed;
            return this;
        }

        public Builder gameMode(String gameMode) {
            this.gameMode = gameMode;
            return this;
        }

        public Builder spawnLocation(LocationData spawnLocation) {
            this.spawnLocation = spawnLocation;
            return this;
        }

        public Builder rules(Map<String, Object> rules) {
            this.rules = rules;
            return this;
        }

        public Builder playerCount(int playerCount) {
            this.playerCount = playerCount;
            return this;
        }

        public Builder createdAt(Instant createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder lastAccessedAt(Instant lastAccessedAt) {
            this.lastAccessedAt = lastAccessedAt;
            return this;
        }

        public Builder metadata(Map<String, DataValue> metadata) {
            this.metadata = metadata;
            return this;
        }

        public WorldData build() {
            return new WorldData(
                uuid, name, displayName, type, state, seed,
                gameMode, spawnLocation, rules, playerCount,
                createdAt, lastAccessedAt, metadata
            );
        }
    }
}
