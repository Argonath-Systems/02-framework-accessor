package com.argonathsystems.framework.accessorapi.dto;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;

/**
 * Configuration for creating a new world.
 * 
 * <p>Immutable record containing all parameters needed to create
 * a new world via {@link com.argonathsystems.framework.accessorapi.MultiWorldAccessor}.
 * 
 * @param name World name (folder name, must be unique)
 * @param displayName Human-readable display name
 * @param type World generation type
 * @param seed World generation seed
 * @param gameMode Default game mode
 * @param generatorConfig JSON config for custom generators
 * @param rules World rules/gamerules
 * @param spawnLocation Initial spawn point
 * @param autoLoad Whether to auto-load on server start
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.2.0
 */
public record WorldCreateConfig(
    String name,
    String displayName,
    WorldType type,
    long seed,
    String gameMode,
    String generatorConfig,
    Map<String, Object> rules,
    LocationData spawnLocation,
    boolean autoLoad
) {
    /**
     * Canonical constructor with validation.
     */
    public WorldCreateConfig {
        Objects.requireNonNull(name, "name cannot be null");
        if (name.isBlank()) {
            throw new IllegalArgumentException("name cannot be blank");
        }
        if (!name.matches("^[a-zA-Z0-9_-]+$")) {
            throw new IllegalArgumentException(
                "name must contain only alphanumeric characters, underscores, and hyphens");
        }
        
        type = type != null ? type : WorldType.NORMAL;
        gameMode = gameMode != null ? gameMode : "SURVIVAL";
        rules = rules != null ? Map.copyOf(rules) : Map.of();
    }

    /**
     * Create a builder for WorldCreateConfig.
     * 
     * @param name World name (required)
     * @return New builder instance
     */
    public static Builder builder(String name) {
        return new Builder(name);
    }

    /**
     * Create a simple normal world config.
     * 
     * @param name World name
     * @return WorldCreateConfig with defaults
     */
    public static WorldCreateConfig normal(String name) {
        return builder(name).build();
    }

    /**
     * Create a flat world config.
     * 
     * @param name World name
     * @return WorldCreateConfig for flat world
     */
    public static WorldCreateConfig flat(String name) {
        return builder(name)
            .type(WorldType.FLAT)
            .gameMode("CREATIVE")
            .build();
    }

    /**
     * Create a void world config.
     * 
     * @param name World name
     * @return WorldCreateConfig for void world
     */
    public static WorldCreateConfig voidWorld(String name) {
        return builder(name)
            .type(WorldType.VOID)
            .gameMode("CREATIVE")
            .rule("mob_spawning", false)
            .rule("weather_enabled", false)
            .build();
    }

    /**
     * Builder for WorldCreateConfig.
     */
    public static class Builder {
        private final String name;
        private String displayName;
        private WorldType type = WorldType.NORMAL;
        private long seed = new Random().nextLong();
        private String gameMode = "SURVIVAL";
        private String generatorConfig;
        private final Map<String, Object> rules = new HashMap<>();
        private LocationData spawnLocation;
        private boolean autoLoad = true;

        public Builder(String name) {
            this.name = Objects.requireNonNull(name);
        }

        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        public Builder type(WorldType type) {
            this.type = type;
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

        public Builder generatorConfig(String generatorConfig) {
            this.generatorConfig = generatorConfig;
            return this;
        }

        public Builder rules(Map<String, Object> rules) {
            this.rules.clear();
            this.rules.putAll(rules);
            return this;
        }

        public Builder rule(String key, Object value) {
            this.rules.put(key, value);
            return this;
        }

        public Builder pvpEnabled(boolean enabled) {
            return rule("pvp_enabled", enabled);
        }

        public Builder fallDamageEnabled(boolean enabled) {
            return rule("fall_damage_enabled", enabled);
        }

        public Builder mobSpawning(boolean enabled) {
            return rule("mob_spawning", enabled);
        }

        public Builder weatherEnabled(boolean enabled) {
            return rule("weather_enabled", enabled);
        }

        public Builder keepInventory(boolean enabled) {
            return rule("keep_inventory", enabled);
        }

        public Builder spawnLocation(LocationData spawnLocation) {
            this.spawnLocation = spawnLocation;
            return this;
        }

        public Builder spawnLocation(double x, double y, double z) {
            this.spawnLocation = new LocationData(name, x, y, z, 0, 0);
            return this;
        }

        public Builder autoLoad(boolean autoLoad) {
            this.autoLoad = autoLoad;
            return this;
        }

        public WorldCreateConfig build() {
            return new WorldCreateConfig(
                name, displayName, type, seed, gameMode,
                generatorConfig, rules, spawnLocation, autoLoad
            );
        }
    }
}
