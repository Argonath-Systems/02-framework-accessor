package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.dto.LocationData;
import com.argonathsystems.framework.accessorapi.dto.PlayerData;
import com.argonathsystems.framework.accessorapi.platform.PlatformEntity;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * Accessor for player-related operations.
 * 
 * <p>Provides platform-agnostic access to player information and actions.
 * Implementations convert between platform types and DTOs.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 */
public interface PlayerAccessor {

    /**
     * Get player data by UUID.
     * 
     * @param playerId Player's unique identifier
     * @return Optional containing player data if online, empty otherwise
     */
    Optional<PlayerData> getPlayer(UUID playerId);

    /**
     * Get all online players.
     * 
     * @return Collection of all online player data
     */
    Collection<PlayerData> getOnlinePlayers();

    /**
     * Check if a player is online.
     * 
     * @param playerId Player's unique identifier
     * @return true if the player is online
     */
    default boolean isOnline(UUID playerId) {
        return getPlayer(playerId).isPresent();
    }

    /**
     * Teleport a player to a location.
     * 
     * @param playerId Player's unique identifier
     * @param location Destination location
     */
    void teleport(UUID playerId, LocationData location);

    /**
     * Send a message to a player.
     * 
     * @param playerId Player's unique identifier
     * @param message Message to send
     */
    void sendMessage(UUID playerId, String message);

    /**
     * Send an action bar message to a player.
     * 
     * @param playerId Player's unique identifier
     * @param message Action bar message
     */
    default void sendActionBar(UUID playerId, String message) {
        // Default implementation does nothing
    }

    /**
     * Send a title to a player.
     * 
     * @param playerId Player's unique identifier
     * @param title Main title text
     * @param subtitle Subtitle text
     * @param fadeIn Fade in time in ticks
     * @param stay Stay time in ticks
     * @param fadeOut Fade out time in ticks
     */
    default void sendTitle(UUID playerId, String title, String subtitle, 
                          int fadeIn, int stay, int fadeOut) {
        // Default implementation does nothing
    }

    /**
     * Get the player's current location.
     * 
     * @param playerId Player's unique identifier
     * @return Optional containing location if player is online
     */
    Optional<LocationData> getLocation(UUID playerId);

    /**
     * Get the player's current health.
     * 
     * @param playerId Player's unique identifier
     * @return Current health value, or 0 if not online
     */
    default int getHealth(UUID playerId) {
        return getPlayer(playerId).map(PlayerData::health).orElse(0);
    }

    /**
     * Set the player's health.
     * 
     * @param playerId Player's unique identifier
     * @param health New health value
     */
    void setHealth(UUID playerId, int health);
    
    /**
     * Check if a player has a permission.
     * 
     * @param playerId Player's unique identifier
     * @param permission Permission node to check
     * @return true if the player has the permission
     */
    boolean hasPermission(UUID playerId, String permission);

    /**
     * Heal the player by an amount.
     * 
     * @param playerId Player's unique identifier
     * @param amount Amount to heal
     */
    default void heal(UUID playerId, int amount) {
        getPlayer(playerId).ifPresent(player -> {
            int newHealth = Math.min(player.health() + amount, player.maxHealth());
            setHealth(playerId, newHealth);
        });
    }

    /**
     * Damage the player by an amount.
     * 
     * @param playerId Player's unique identifier
     * @param amount Amount of damage
     */
    default void damage(UUID playerId, int amount) {
        getPlayer(playerId).ifPresent(player -> {
            int newHealth = Math.max(player.health() - amount, 0);
            setHealth(playerId, newHealth);
        });
    }
    
    /**
     * Block or unblock player input controls.
     * 
     * <p>Used during cinematics, dialogues, or other sequences where
     * player movement/actions should be disabled.</p>
     * 
     * @param playerId Player's unique identifier
     * @param blocked true to block input, false to restore input
     */
    default void setInputBlocked(UUID playerId, boolean blocked) {
        // Default implementation does nothing - platform adapters should override
    }
    
    /**
     * Get the block the player is looking at (raycasting).
     * 
     * @param playerId Player's unique identifier
     * @param maxDistance Maximum raycast distance in blocks
     * @return Optional containing the target block location, or empty if not targeting a block
     */
    default Optional<LocationData> getTargetBlock(UUID playerId, int maxDistance) {
        // Default implementation returns empty - platform adapters should override
        return Optional.empty();
    }

    /**
     * Get the player ID from a platform-specific entity object.
     * 
     * <p>This method uses the {@link PlatformEntity} interface to provide
     * type safety instead of accepting generic Object parameters.
     * 
     * @param platformEntity Platform-specific entity wrapper
     * @return UUID of the player
     * @see PlatformEntity
     */
    UUID getPlayerId(PlatformEntity platformEntity);
    
    // ==================== ECS-AWARE CONTEXT PATTERNS (MIGRATION-001) ====================
    
    /**
     * Execute operation with player context (ECS-safe).
     * 
     * <p><b>MIGRATION-001</b>: This is the ECS-safe way to interact with players.
     * The context ensures operations happen in the correct thread/world context.</p>
     * 
     * <h2>Usage Example:</h2>
     * <pre>{@code
     * playerAccessor.withPlayer(playerId, ctx -> {
     *     ctx.sendMessage("Hello!");
     *     ctx.teleport(spawnLocation);
     * });
     * }</pre>
     * 
     * @param playerId Player's unique identifier
     * @param operation Operation to execute with player context
     * @since MIGRATION-001
     */
    default void withPlayer(UUID playerId, java.util.function.Consumer<PlayerContext> operation) {
        // Default implementation: execute directly without context
        // Implementations should override with proper ECS context handling
        operation.accept(new DefaultPlayerContext(playerId, this));
    }
    
    /**
     * Context for ECS-safe player operations.
     * 
     * <p>Provides access to player operations within the correct execution context
     * (world thread, entity store access, etc.).</p>
     * 
     * @since MIGRATION-001
     */
    interface PlayerContext {
        /**
         * Get the player's UUID.
         * @return Player UUID
         */
        UUID getPlayerId();
        
        /**
         * Send a message to the player.
         * @param message Message text
         */
        void sendMessage(String message);
        
        /**
         * Send a styled message to the player.
         * @param styledText Styled text (implementation-specific format)
         */
        default void sendStyledMessage(Object styledText) {
            sendMessage(styledText.toString());
        }
        
        /**
         * Teleport the player.
         * @param location Destination location
         */
        void teleport(LocationData location);
        
        /**
         * Check if player has permission.
         * @param permission Permission node
         * @return true if player has permission
         */
        default boolean hasPermission(String permission) {
            return false; // Default: no permissions
        }
        
        /**
         * Get player's current location.
         * @return Current location
         */
        Optional<LocationData> getLocation();
        
        /**
         * Set player's health.
         * @param health New health value
         */
        void setHealth(int health);
        
        /**
         * Get player's health.
         * @return Current health
         */
        int getHealth();
    }
    
    /**
     * Default implementation of PlayerContext that delegates to accessor methods.
     * Platform adapters should provide optimized implementations.
     */
    record DefaultPlayerContext(UUID playerId, PlayerAccessor accessor) implements PlayerContext {
        @Override
        public UUID getPlayerId() {
            return playerId;
        }
        
        @Override
        public void sendMessage(String message) {
            accessor.sendMessage(playerId, message);
        }
        
        @Override
        public void teleport(LocationData location) {
            accessor.teleport(playerId, location);
        }
        
        @Override
        public Optional<LocationData> getLocation() {
            return accessor.getLocation(playerId);
        }
        
        @Override
        public void setHealth(int health) {
            accessor.setHealth(playerId, health);
        }
        
        @Override
        public int getHealth() {
            return accessor.getHealth(playerId);
        }
    }
}