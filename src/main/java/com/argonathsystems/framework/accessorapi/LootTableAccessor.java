package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.dto.LocationData;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Accessor for loot table operations.
 * 
 * <p>Provides platform-agnostic access to loot table resolution.
 * Implementations translate to the game engine's loot system.
 * 
 * <p>Loot tables can be:
 * <ul>
 *   <li><b>Global:</b> Shared tables (e.g., "loot:common_mob_drops")</li>
 *   <li><b>Entity-specific:</b> Per-entity tables (e.g., "loot:goblin_warrior")</li>
 *   <li><b>Contextual:</b> Tables with modifiers based on context</li>
 * </ul>
 * 
 * @author Argonath Systems
 * @since 1.1.0
 */
public interface LootTableAccessor {
    
    /**
     * Rolls a loot table and returns the results.
     * 
     * @param lootTableId The loot table identifier
     * @return List of loot drops
     */
    List<LootDrop> rollLoot(String lootTableId);
    
    /**
     * Rolls a loot table with context modifiers.
     * 
     * @param lootTableId The loot table identifier
     * @param context Contextual modifiers (luck, wealth level, etc.)
     * @return List of loot drops
     */
    List<LootDrop> rollLoot(String lootTableId, LootContext context);
    
    /**
     * Drops loot at a location in the world.
     * 
     * @param lootTableId The loot table identifier
     * @param location Where to drop the items
     * @return List of dropped item entity IDs
     */
    List<UUID> dropLoot(String lootTableId, LocationData location);
    
    /**
     * Drops loot at a location with context.
     * 
     * @param lootTableId The loot table identifier
     * @param location Where to drop the items
     * @param context Contextual modifiers
     * @return List of dropped item entity IDs
     */
    List<UUID> dropLoot(String lootTableId, LocationData location, LootContext context);
    
    /**
     * Gives loot directly to a player's inventory.
     * Items that don't fit are dropped at the player's location.
     * 
     * @param lootTableId The loot table identifier
     * @param playerId Target player
     * @return List of loot drops (with flags for inventory vs dropped)
     */
    List<LootDrop> giveLoot(String lootTableId, UUID playerId);
    
    /**
     * Gives loot directly to a player with context.
     * 
     * @param lootTableId The loot table identifier
     * @param playerId Target player
     * @param context Contextual modifiers
     * @return List of loot drops
     */
    List<LootDrop> giveLoot(String lootTableId, UUID playerId, LootContext context);
    
    /**
     * Checks if a loot table exists.
     * 
     * @param lootTableId The loot table identifier
     * @return true if the table exists
     */
    boolean exists(String lootTableId);
    
    /**
     * Gets the expected/preview contents of a loot table.
     * Useful for tooltips and UI display.
     * 
     * @param lootTableId The loot table identifier
     * @return List of possible drops with probabilities
     */
    List<LootPreview> preview(String lootTableId);
    
    /**
     * Represents a single loot drop result.
     */
    record LootDrop(
        String itemId,
        int quantity,
        Map<String, Object> itemData,
        boolean addedToInventory
    ) {
        public static LootDrop of(String itemId, int quantity) {
            return new LootDrop(itemId, quantity, Map.of(), false);
        }
        
        public static LootDrop inInventory(String itemId, int quantity) {
            return new LootDrop(itemId, quantity, Map.of(), true);
        }
    }
    
    /**
     * Context for loot generation.
     */
    record LootContext(
        float luckModifier,
        int wealthLevel,
        UUID killerId,
        Map<String, Object> additionalData
    ) {
        public static LootContext defaults() {
            return new LootContext(1.0f, 0, null, Map.of());
        }
        
        public static LootContext withLuck(float luck) {
            return new LootContext(luck, 0, null, Map.of());
        }
        
        public static LootContext forKiller(UUID killerId, int wealthLevel) {
            return new LootContext(1.0f, wealthLevel, killerId, Map.of());
        }
        
        public LootContext withWealth(int wealth) {
            return new LootContext(luckModifier, wealth, killerId, additionalData);
        }
    }
    
    /**
     * Preview of possible loot for display purposes.
     */
    record LootPreview(
        String itemId,
        int minQuantity,
        int maxQuantity,
        float dropChance,
        String rarity
    ) {}
}
