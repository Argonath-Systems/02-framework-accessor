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
}