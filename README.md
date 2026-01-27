# Accessor API

> **Platform-agnostic interfaces for game engine interaction**

[![GitHub](https://img.shields.io/badge/GitHub-Argonath--Systems-181717?logo=github)](https://github.com/Argonath-Systems/02-framework-accessor)
[![Maven](https://img.shields.io/badge/Maven-Central-C71A36?logo=apache-maven)](https://maven.apache.org/)
[![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)](https://openjdk.org/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](../LICENSE)
[![Website](https://img.shields.io/badge/Docs-argonath--systems.github.io-blue)](https://argonath-systems.github.io/00-Argonath-Wiki)

---

## 🚨 Critical Architecture Rule

**ZERO Hytale imports allowed in this module.**

This is the abstraction boundary between business logic and the Hytale engine. If ANY framework or mod imports Hytale classes directly, the architecture is violated.

## C4 Component Diagram

![Component Diagram for Accessor API](https://argonath-systems.github.io/00-Argonath-Wiki/diagrams/02-framework-accessor_plantuml_1.png)

## Specification

# SF-01: Accessor API

> [!abstract] Product Overview
> A platform-agnostic API layer that defines all interfaces for game engine interaction. **ZERO Hytale imports allowed.** All standalone mods depend on this module for player, item, world, and event access without coupling to the game engine.

> [!danger] Critical Architecture Requirement
> This module is the **ONLY** abstraction boundary between business logic and the Hytale engine. If ANY standalone mod imports Hytale classes directly, the architecture is violated.

## Product Identity

| Attribute | Value |
|-----------|-------|
| **Mod ID** | `sf-accessor-api` |
| **Maven Artifact** | `com.lordofthetales.framework:accessor-api` |
| **License** | MIT (free, open source) |
| **Monetization** | Free (foundation requirement) |
| **Target Audience** | All standalone mod developers |
| **Dependencies** | None (zero dependencies) |

---

## Value Proposition

### Problem Statement
- Hytale is in Alpha/Pre-release - API will change
- Direct coupling to Hytale types makes code fragile
- Unit testing requires running the full game engine
- Business logic mixed with platform code is unmaintainable

### Solution
A clean abstraction layer that:
- Defines platform-agnostic interfaces for all game interactions
- Uses Data Transfer Objects (DTOs) instead of engine types
- Enables mock implementations for testing
- Isolates all Hytale-specific code to a single adapter module
- Allows potential portability to other platforms

---

## Architecture Principles

### AA-001: Zero Platform Imports Rule

```java
// ❌ FORBIDDEN in sm-accessor-api
import com.hytale.api.Player;
import com.hytale.api.ItemStack;
import com.hytale.api.World;

// ✅ ALLOWED - Only standard Java
import java.util.UUID;
import java.util.Optional;
import java.util.Map;
import java.time.Instant;
```

### AA-002: Interface-Only Module

This module contains:
- Interfaces (Accessors)
- Records/DTOs (Data classes)
- Enums (Type definitions)
- Exceptions (Error types)

**NO implementations** - those go in `sm-hytale-adapter`.

### AA-003: Dependency Injection Pattern

All mods receive accessor implementations via dependency injection:

```java
// Mod initialization
public class MyMod {
    private final PlayerAccessor playerAccessor;
    private final ItemAccessor itemAccessor;
    
    // Injected at runtime by adapter
    public MyMod(AccessorProvider provider) {
        this.playerAccessor = provider.getPlayerAccessor();
        this.itemAccessor = provider.getItemAccessor();
    }
}
```

---

## Feature Specification

### AA-010: Accessor Provider

```java
/**
 * Central provider for all accessor instances.
 * Implementations are provided by platform adapters.
 */
public interface AccessorProvider {
    
    // === Core Accessors ===
    PlayerAccessor getPlayerAccessor();
    EntityAccessor getEntityAccessor();
    ItemAccessor getItemAccessor();
    InventoryAccessor getInventoryAccessor();
    WorldAccessor getWorldAccessor();
    EventAccessor getEventAccessor();
    SchedulerAccessor getSchedulerAccessor();
    StorageAccessor getStorageAccessor();
    UIAccessor getUIAccessor();
    
    // === NEW: Additional Accessors (Hytale-specific patterns) ===
    SoundAccessor getSoundAccessor();
    NotificationAccessor getNotificationAccessor();
    HologramAccessor getHologramAccessor();
    
    // === NEW: Thread Safety (Critical for Hytale ECS) ===
    WorldExecutor getWorldExecutor();
    
    /**
     * Check if running on a specific platform.
     */
    String getPlatformId();
    
    /**
     * Check if a capability is supported.
     */
    boolean supports(Capability capability);
    
    enum Capability {
        CUSTOM_UI,
        PARTICLE_EFFECTS,
        CUSTOM_SOUNDS,
        PERSISTENT_STORAGE,
        NETWORK_SYNC,
        // NEW capabilities discovered from Hytale API
        HOLOGRAMS,
        NOTIFICATIONS,
        PACKET_INTERCEPTION,
        WORLD_GENERATION
    }
}
```

---

### AA-020: Player Accessor

```java
/**
 * Platform-agnostic player operations.
 * No Hytale types exposed.
 */
public interface PlayerAccessor {
    
    // === Query ===
    
    /**
     * Get player data by UUID.
     */
    Optional<PlayerData> getPlayer(UUID playerId);
    
    /**
     * Get player by name.
     */
    Optional<PlayerData> getPlayerByName(String name);
    
    /**
     * Get all online players.
     */
    List<PlayerData> getOnlinePlayers();
    
    /**
     * Check if player is online.
     */
    boolean isOnline(UUID playerId);
    
    // === Properties ===
    
    /**
     * Get player's current level.
     */
    int getLevel(UUID playerId);
    
    /**
     * Get player's current location.
     */
    LocationData getLocation(UUID playerId);
    
    /**
     * Get player's current health.
     */
    double getHealth(UUID playerId);
    
    /**
     * Get player's maximum health.
     */
    double getMaxHealth(UUID playerId);
    
    /**
     * Get player's current mana/energy.
     */
    double getMana(UUID playerId);
    
    /**
     * Get player's maximum mana/energy.
     */
    double getMaxMana(UUID playerId);
    
    // === Permissions ===
    
    /**
     * Check if player has permission.
     */
    boolean hasPermission(UUID playerId, String permission);
    
    /**
     * Get all permissions for player.
     */
    Set<String> getPermissions(UUID playerId);
    
    /**
     * Get player's permission groups.
     */
    Set<String> getGroups(UUID playerId);
    
    // === Flags/State ===
    
    /**
     * Get a player flag value.
     */
    <T> Optional<T> getFlag(UUID playerId, String flagKey, Class<T> type);
    
    /**
     * Set a player flag value.
     */
    void setFlag(UUID playerId, String flagKey, Object value);
    
    /**
     * Check if player has a flag.
     */
    boolean hasFlag(UUID playerId, String flagKey);
    
    /**
     * Get all flags for player.
     */
    Map<String, Object> getAllFlags(UUID playerId);
    
    // === Actions ===
    
    /**
     * Teleport player to location.
     */
    void teleport(UUID playerId, LocationData destination);
    
    /**
     * Send message to player.
     */
    void sendMessage(UUID playerId, String message);
    
    /**
     * Send formatted message to player.
     */
    void sendMessage(UUID playerId, MessageData message);
    
    /**
     * Play sound for player.
     */
    void playSound(UUID playerId, String soundId, float volume, float pitch);
    
    /**
     * Set player's health.
     */
    void setHealth(UUID playerId, double health);
    
    /**
     * Heal player by amount.
     */
    void heal(UUID playerId, double amount);
    
    /**
     * Damage player.
     */
    void damage(UUID playerId, double amount, String damageSource);
}
```

### AA-021: Player Data Transfer Object

```java
/**
 * Immutable snapshot of player data.
 * Contains no platform-specific types.
 */
public record PlayerData(
    UUID playerId,
    String name,
    String displayName,
    int level,
    double experience,
    LocationData location,
    double health,
    double maxHealth,
    double mana,
    double maxMana,
    boolean isOnline,
    Instant lastSeen,
    Map<String, Object> metadata
) {
    /**
     * Create player data from essential fields.
     */
    public static PlayerData of(UUID playerId, String name) {
        return new PlayerData(
            playerId, name, name, 1, 0,
            LocationData.ORIGIN, 100, 100, 50, 50,
            true, Instant.now(), Map.of()
        );
    }
}
```

---

### AA-030: Entity Accessor

```java
/**
 * Platform-agnostic entity operations.
 */
public interface EntityAccessor {
    
    // === Query ===
    
    Optional<EntityData> getEntity(UUID entityId);
    
    List<EntityData> getEntitiesInRadius(LocationData center, double radius);
    
    List<EntityData> getEntitiesByType(String entityType, LocationData center, double radius);
    
    List<EntityData> getEntitiesInZone(String zoneId);
    
    // === Properties ===
    
    LocationData getLocation(UUID entityId);
    
    double getHealth(UUID entityId);
    
    boolean isAlive(UUID entityId);
    
    String getEntityType(UUID entityId);
    
    Set<String> getEntityTags(UUID entityId);
    
    boolean hasTag(UUID entityId, String tag);
    
    // === Actions ===
    
    void teleport(UUID entityId, LocationData destination);
    
    void damage(UUID entityId, double amount, UUID sourceId, String damageType);
    
    void heal(UUID entityId, double amount);
    
    void kill(UUID entityId, UUID killerId, String cause);
    
    void despawn(UUID entityId);
    
    /**
     * Spawn an entity and return its ID.
     */
    UUID spawn(String entityType, LocationData location, Map<String, Object> properties);
}

/**
 * Immutable entity data snapshot.
 */
public record EntityData(
    UUID entityId,
    String entityType,
    String displayName,
    LocationData location,
    double health,
    double maxHealth,
    boolean isAlive,
    Set<String> tags,
    Map<String, Object> metadata
) {}
```

---

### AA-040: Item Accessor

```java
/**
 * Platform-agnostic item operations.
 */
public interface ItemAccessor {
    
    /**
     * Get item definition by ID.
     */
    Optional<ItemDefinition> getItemDefinition(String itemId);
    
    /**
     * Check if item ID exists.
     */
    boolean itemExists(String itemId);
    
    /**
     * Get items by tag.
     */
    List<ItemDefinition> getItemsByTag(String tag);
    
    /**
     * Check if an item has a tag.
     */
    boolean itemHasTag(String itemId, String tag);
    
    /**
     * Get all tags for an item.
     */
    Set<String> getItemTags(String itemId);
    
    /**
     * Get item's base value for economy calculations.
     */
    int getItemValue(String itemId);
    
    /**
     * Create item data from ID and count.
     */
    ItemData createItem(String itemId, int count);
    
    /**
     * Create item data with metadata.
     */
    ItemData createItem(String itemId, int count, Map<String, Object> metadata);
}

/**
 * Item definition (template/blueprint).
 */
public record ItemDefinition(
    String itemId,
    String displayName,
    String description,
    Set<String> tags,
    int maxStackSize,
    int baseValue,
    ItemCategory category,
    Map<String, Object> defaultMetadata
) {}

/**
 * Item instance data.
 * 
 * Note: Durability uses double to match Hytale's ItemStack API.
 */
public record ItemData(
    String itemId,
    int count,
    int quality,
    double durability,      // Changed to double (Hytale uses double)
    double maxDurability,   // Changed to double (Hytale uses double)
    Map<String, Object> metadata
) {
    /** No durability constant for items that don't use durability */
    public static final double NO_DURABILITY = -1.0;
    
    public static ItemData of(String itemId, int count) {
        return new ItemData(itemId, count, 1, NO_DURABILITY, NO_DURABILITY, Map.of());
    }
    
    public static ItemData withDurability(String itemId, int count, double durability, double maxDurability) {
        return new ItemData(itemId, count, 1, durability, maxDurability, Map.of());
    }
    
    public ItemData withCount(int newCount) {
        return new ItemData(itemId, newCount, quality, durability, maxDurability, metadata);
    }
    
    public ItemData withDurability(double newDurability) {
        return new ItemData(itemId, count, quality, newDurability, maxDurability, metadata);
    }
    
    public ItemData withMetadata(String key, Object value) {
        var newMeta = new java.util.HashMap<>(metadata);
        newMeta.put(key, value);
        return new ItemData(itemId, count, quality, durability, maxDurability, Map.copyOf(newMeta));
    }
    
    public boolean hasDurability() {
        return maxDurability > 0;
    }
    
    public double getDurabilityPercent() {
        if (!hasDurability()) return 1.0;
        return durability / maxDurability;
    }
}

public enum ItemCategory {
    WEAPON,
    ARMOR,
    CONSUMABLE,
    MATERIAL,
    QUEST_ITEM,
    CURRENCY,
    TOOL,
    MISC
}
```

---

### AA-050: Inventory Accessor

```java
/**
 * Platform-agnostic inventory operations.
 */
public interface InventoryAccessor {
    
    // === Query ===
    
    /**
     * Get all items in player's inventory.
     */
    List<ItemData> getItems(UUID playerId);
    
    /**
     * Check if player has item.
     */
    boolean hasItem(UUID playerId, String itemId, int count);
    
    /**
     * Check if player has item with specific tag.
     */
    boolean hasItemWithTag(UUID playerId, String tag, int count);
    
    /**
     * Count how many of an item the player has.
     */
    int countItem(UUID playerId, String itemId);
    
    /**
     * Get number of empty slots.
     */
    int getEmptySlotCount(UUID playerId);
    
    /**
     * Check if inventory has space for items.
     */
    boolean hasSpace(UUID playerId, int slotsNeeded);
    
    // === Modifications ===
    
    /**
     * Add item to player's inventory.
     * Returns items that couldn't fit.
     */
    List<ItemData> addItem(UUID playerId, ItemData item);
    
    /**
     * Add multiple items.
     */
    List<ItemData> addItems(UUID playerId, List<ItemData> items);
    
    /**
     * Remove item from inventory.
     * Returns true if successful.
     */
    boolean removeItem(UUID playerId, String itemId, int count);
    
    /**
     * Remove specific item instance.
     */
    boolean removeItem(UUID playerId, ItemData item);
    
    /**
     * Clear entire inventory.
     */
    void clearInventory(UUID playerId);
    
    // === Currency ===
    
    /**
     * Get currency amount.
     */
    long getCurrency(UUID playerId, String currencyId);
    
    /**
     * Add currency.
     */
    void addCurrency(UUID playerId, String currencyId, long amount);
    
    /**
     * Remove currency.
     * Returns true if player had enough.
     */
    boolean removeCurrency(UUID playerId, String currencyId, long amount);
    
    /**
     * Check if player has currency.
     */
    boolean hasCurrency(UUID playerId, String currencyId, long amount);
}
```

---

### AA-060: World Accessor

```java
/**
 * Platform-agnostic world operations.
 */
public interface WorldAccessor {
    
    // === World Info ===
    
    /**
     * Get current world ID for a location.
     */
    String getWorldId(LocationData location);
    
    /**
     * Get list of all world IDs.
     */
    List<String> getWorldIds();
    
    // === Biome & Zone ===
    
    /**
     * Get biome at location.
     */
    String getBiome(LocationData location);
    
    /**
     * Get zone at location (if zones are defined).
     */
    Optional<String> getZone(LocationData location);
    
    /**
     * Get all zones a location is in (can be multiple).
     */
    Set<String> getZones(LocationData location);
    
    /**
     * Check if location is in specific zone.
     */
    boolean isInZone(LocationData location, String zoneId);
    
    // === Time & Weather ===
    
    /**
     * Get game time (ticks or time-of-day value).
     */
    long getGameTime(String worldId);
    
    /**
     * Get time of day category.
     */
    TimeOfDay getTimeOfDay(String worldId);
    
    /**
     * Get current weather.
     */
    Weather getWeather(String worldId);
    
    // === Blocks ===
    
    /**
     * Get block type at location.
     */
    String getBlockType(LocationData location);
    
    /**
     * Check if location is passable (air, water, etc).
     */
    boolean isPassable(LocationData location);
    
    /**
     * Check if there's solid ground below.
     */
    boolean hasSolidGround(LocationData location);
    
    // === Distance & Navigation ===
    
    /**
     * Calculate distance between two locations.
     */
    double distance(LocationData from, LocationData to);
    
    /**
     * Check if location is within radius.
     */
    boolean isWithinRadius(LocationData center, LocationData target, double radius);
    
    /**
     * Find a safe spawn location near target.
     */
    Optional<LocationData> findSafeLocation(LocationData near, double radius);
}

public enum TimeOfDay {
    DAWN,       // 6:00 - 8:00
    MORNING,    // 8:00 - 12:00
    AFTERNOON,  // 12:00 - 17:00
    DUSK,       // 17:00 - 19:00
    EVENING,    // 19:00 - 22:00
    NIGHT       // 22:00 - 6:00
}

public enum Weather {
    CLEAR,
    CLOUDY,
    RAIN,
    STORM,
    SNOW,
    FOG
}
```

### AA-061: Location Data Transfer Object

```java
/**
 * Immutable location data.
 * Contains no platform-specific types.
 */
public record LocationData(
    String worldId,
    double x,
    double y,
    double z,
    float yaw,
    float pitch
) {
    public static final LocationData ORIGIN = new LocationData("world", 0, 0, 0, 0, 0);
    
    public LocationData(String worldId, double x, double y, double z) {
        this(worldId, x, y, z, 0, 0);
    }
    
    public LocationData withPosition(double x, double y, double z) {
        return new LocationData(worldId, x, y, z, yaw, pitch);
    }
    
    public LocationData withRotation(float yaw, float pitch) {
        return new LocationData(worldId, x, y, z, yaw, pitch);
    }
    
    public LocationData offset(double dx, double dy, double dz) {
        return new LocationData(worldId, x + dx, y + dy, z + dz, yaw, pitch);
    }
    
    public double distanceTo(LocationData other) {
        double dx = x - other.x;
        double dy = y - other.y;
        double dz = z - other.z;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }
    
    public double distanceXZ(LocationData other) {
        double dx = x - other.x;
        double dz = z - other.z;
        return Math.sqrt(dx * dx + dz * dz);
    }
}
```

---

### AA-070: Event Accessor

> [!note] Hytale Discovery: Dual Event Systems
> Hytale has TWO event systems:
> 1. **Global Events** (simple): `PlayerReadyEvent`, `PlayerChatEvent`
> 2. **ECS Events** (complex): `CraftRecipeEvent.Pre`, entity system events
> 
> The adapter handles both internally - business logic uses this unified API.

```java
/**
 * Platform-agnostic event system.
 * Translates platform events to generic EventData.
 * 
 * Implementation Note (Hytale):
 * - Global events use EventRegistry.registerGlobal()
 * - ECS events use EntityEventSystem pattern
 * - This accessor unifies both under one API
 */
public interface EventAccessor {
    
    /**
     * Register handler for an event type.
     * The adapter determines if this maps to Global or ECS event system.
     */
    void registerHandler(String eventType, EventHandler handler);
    
    /**
     * Register handler with priority.
     */
    void registerHandler(String eventType, EventHandler handler, EventPriority priority);
    
    /**
     * Register a cancellable handler that can prevent the event.
     * Only works for events that support cancellation (Pre events).
     */
    void registerCancellableHandler(String eventType, CancellableEventHandler handler);
    
    /**
     * Unregister a specific handler.
     */
    void unregisterHandler(String eventType, EventHandler handler);
    
    /**
     * Unregister all handlers for an owner.
     */
    void unregisterAll(Object owner);
    
    /**
     * Emit a custom event.
     */
    void emit(EventData event);
    
    /**
     * Emit and check if cancelled.
     */
    boolean emitCancellable(EventData event);
}

/**
 * Handler that can cancel events.
 */
@FunctionalInterface
public interface CancellableEventHandler {
    /**
     * @return true to CANCEL the event, false to allow it
     */
    boolean handle(EventData event);
}

/**
 * Standard event types that all platforms should translate.
 * 
 * Naming convention:
 * - ".pre" suffix = cancellable, before action
 * - ".post" suffix = non-cancellable, after action
 * - No suffix = notification only
 */
public final class EventTypes {
    private EventTypes() {}
    
    // Player events
    public static final String PLAYER_JOIN = "player.join";           // PlayerReadyEvent
    public static final String PLAYER_QUIT = "player.quit";           // Player disconnect
    public static final String PLAYER_MOVE = "player.move";
    public static final String PLAYER_INTERACT = "player.interact";   // SyncInteractionChains
    public static final String PLAYER_CHAT = "player.chat";           // PlayerChatEvent
    public static final String PLAYER_CHAT_PRE = "player.chat.pre";   // Cancellable
    public static final String PLAYER_DEATH = "player.death";
    public static final String PLAYER_RESPAWN = "player.respawn";
    public static final String PLAYER_LEVEL_UP = "player.level_up";
    
    // Entity events
    public static final String ENTITY_SPAWN = "entity.spawn";
    public static final String ENTITY_DEATH = "entity.death";
    public static final String ENTITY_DAMAGE = "entity.damage";
    public static final String ENTITY_DAMAGE_PRE = "entity.damage.pre";  // Cancellable
    
    // Item events
    public static final String ITEM_PICKUP = "item.pickup";
    public static final String ITEM_DROP = "item.drop";
    public static final String ITEM_USE = "item.use";
    public static final String ITEM_USE_PRE = "item.use.pre";      // Cancellable (SimpleInstantInteraction)
    public static final String ITEM_CRAFT = "item.craft";
    public static final String ITEM_CRAFT_PRE = "item.craft.pre";  // Cancellable (CraftRecipeEvent.Pre)
    
    // Block events
    public static final String BLOCK_BREAK = "block.break";
    public static final String BLOCK_BREAK_PRE = "block.break.pre";  // Cancellable
    public static final String BLOCK_PLACE = "block.place";
    public static final String BLOCK_PLACE_PRE = "block.place.pre";  // Cancellable (ClientPlaceBlock)
    
    // Zone events
    public static final String ZONE_ENTER = "zone.enter";
    public static final String ZONE_EXIT = "zone.exit";
    
    // Inventory events (NEW - Hytale specific)
    public static final String INVENTORY_OPEN = "inventory.open";
    public static final String INVENTORY_CLOSE = "inventory.close";
    public static final String SLOT_CHANGE = "inventory.slot_change";
    
    // Interaction events (NEW - Hytale SyncInteractionChains)
    public static final String HOTBAR_SWAP = "interaction.hotbar_swap";
    public static final String PRIMARY_ATTACK = "interaction.primary";
    public static final String SECONDARY_USE = "interaction.secondary";
}

/**
 * Platform-agnostic event data.
 */
public record EventData(
    String eventType,
    UUID playerId,
    UUID entityId,
    LocationData location,
    Map<String, Object> data,
    Instant timestamp,
    boolean cancellable,
    boolean cancelled
) {
    public EventData withCancelled(boolean cancelled) {
        return new EventData(eventType, playerId, entityId, location, data, timestamp, cancellable, cancelled);
    }
    
    @SuppressWarnings("unchecked")
    public <T> T getData(String key, Class<T> type) {
        Object value = data.get(key);
        if (value == null) return null;
        if (type.isInstance(value)) return (T) value;
        throw new ClassCastException("Expected " + type + " but got " + value.getClass());
    }
    
    public <T> Optional<T> getOptionalData(String key, Class<T> type) {
        return Optional.ofNullable(getData(key, type));
    }
    
    public static Builder builder(String eventType) {
        return new Builder(eventType);
    }
    
    public static class Builder {
        private final String eventType;
        private UUID playerId;
        private UUID entityId;
        private LocationData location;
        private Map<String, Object> data = new java.util.HashMap<>();
        private boolean cancellable = false;
        
        private Builder(String eventType) {
            this.eventType = eventType;
        }
        
        public Builder playerId(UUID id) { this.playerId = id; return this; }
        public Builder entityId(UUID id) { this.entityId = id; return this; }
        public Builder location(LocationData loc) { this.location = loc; return this; }
        public Builder data(String key, Object value) { this.data.put(key, value); return this; }
        public Builder cancellable(boolean c) { this.cancellable = c; return this; }
        
        public EventData build() {
            return new EventData(eventType, playerId, entityId, location, 
                Map.copyOf(data), Instant.now(), cancellable, false);
        }
    }
}

@FunctionalInterface
public interface EventHandler {
    void handle(EventData event);
}

public enum EventPriority {
    LOWEST,
    LOW,
    NORMAL,
    HIGH,
    HIGHEST,
    MONITOR  // Read-only, cannot cancel
}
```

---

### AA-080: Scheduler Accessor

```java
/**
 * Platform-agnostic task scheduling.
 */
public interface SchedulerAccessor {
    
    /**
     * Run task synchronously on main thread.
     */
    void runSync(Runnable task);
    
    /**
     * Run task asynchronously.
     */
    void runAsync(Runnable task);
    
    /**
     * Run task after delay.
     */
    TaskHandle runLater(Runnable task, Duration delay);
    
    /**
     * Run task repeatedly.
     */
    TaskHandle runRepeating(Runnable task, Duration delay, Duration period);
    
    /**
     * Run async task after delay.
     */
    TaskHandle runLaterAsync(Runnable task, Duration delay);
    
    /**
     * Run async task repeatedly.
     */
    TaskHandle runRepeatingAsync(Runnable task, Duration delay, Duration period);
    
    /**
     * Cancel a scheduled task.
     */
    void cancel(TaskHandle handle);
    
    /**
     * Cancel all tasks for an owner.
     */
    void cancelAll(Object owner);
}

/**
 * Handle to a scheduled task.
 */
public interface TaskHandle {
    String getId();
    boolean isCancelled();
    void cancel();
}
```

---

### AA-090: Storage Accessor

```java
/**
 * Platform-agnostic persistent storage.
 */
public interface StorageAccessor {
    
    /**
     * Get a data store for a namespace.
     */
    <T> DataStore<T> getStore(String namespace, Class<T> type);
    
    /**
     * Get player-specific data store.
     */
    <T> PlayerDataStore<T> getPlayerStore(String namespace, Class<T> type);
}

/**
 * Generic data store.
 */
public interface DataStore<T> {
    
    CompletableFuture<Optional<T>> get(String key);
    
    CompletableFuture<Void> save(String key, T value);
    
    CompletableFuture<Boolean> delete(String key);
    
    CompletableFuture<Boolean> exists(String key);
    
    CompletableFuture<List<String>> keys();
    
    CompletableFuture<List<T>> values();
}

/**
 * Player-keyed data store.
 */
public interface PlayerDataStore<T> {
    
    CompletableFuture<Optional<T>> get(UUID playerId);
    
    CompletableFuture<Void> save(UUID playerId, T value);
    
    CompletableFuture<Boolean> delete(UUID playerId);
    
    CompletableFuture<Boolean> exists(UUID playerId);
}
```

---

### AA-100: UI Accessor

```java
/**
 * Platform-agnostic UI operations.
 */
public interface UIAccessor {
    
    /**
     * Send title to player.
     */
    void showTitle(UUID playerId, TitleData title);
    
    /**
     * Send action bar message.
     */
    void showActionBar(UUID playerId, String message);
    
    /**
     * Show toast notification.
     */
    void showToast(UUID playerId, ToastData toast);
    
    /**
     * Open a custom UI.
     */
    void openUI(UUID playerId, String uiId, Map<String, Object> data);
    
    /**
     * Close any open UI.
     */
    void closeUI(UUID playerId);
    
    /**
     * Update an open UI.
     */
    void updateUI(UUID playerId, Map<String, Object> updates);
}

public record TitleData(
    String title,
    String subtitle,
    Duration fadeIn,
    Duration stay,
    Duration fadeOut
) {
    public static TitleData of(String title) {
        return new TitleData(title, "", Duration.ofMillis(500), Duration.ofSeconds(3), Duration.ofMillis(500));
    }
    
    public static TitleData of(String title, String subtitle) {
        return new TitleData(title, subtitle, Duration.ofMillis(500), Duration.ofSeconds(3), Duration.ofMillis(500));
    }
}

public record ToastData(
    String title,
    String message,
    ToastType type,
    Duration duration,
    String iconId
) {
    public enum ToastType {
        INFO,
        SUCCESS,
        WARNING,
        ERROR,
        ACHIEVEMENT
    }
    
    public static ToastData info(String title, String message) {
        return new ToastData(title, message, ToastType.INFO, Duration.ofSeconds(3), null);
    }
    
    public static ToastData success(String title, String message) {
        return new ToastData(title, message, ToastType.SUCCESS, Duration.ofSeconds(3), null);
    }
}

public record MessageData(
    String text,
    MessageStyle style,
    Map<String, String> placeholders
) {
    public enum MessageStyle {
        PLAIN,
        INFO,
        SUCCESS,
        WARNING,
        ERROR
    }
    
    public static MessageData plain(String text) {
        return new MessageData(text, MessageStyle.PLAIN, Map.of());
    }
}
```

---

### AA-110: Sound Accessor (NEW - Hytale Pattern)

> [!note] Hytale Discovery
> Hytale uses `SoundUtil.playSoundEvent3dToPlayer()` with sound indices from `SoundEvent.getAssetMap()`. This accessor abstracts that pattern.

```java
/**
 * Platform-agnostic sound operations.
 * Hytale uses a separate SoundUtil system, not player.playSound().
 */
public interface SoundAccessor {
    
    /**
     * Play a 3D positioned sound to a specific player.
     * @param playerId Target player
     * @param soundId Sound identifier (e.g., "SFX_UI_Click")
     * @param category Sound category for volume mixing
     * @param position 3D world position of the sound
     */
    void playSound3D(UUID playerId, String soundId, SoundCategory category, LocationData position);
    
    /**
     * Play a 3D sound to all players in range.
     */
    void playSoundGlobal(String soundId, SoundCategory category, LocationData position, double range);
    
    /**
     * Play a 2D UI sound to a player (no position).
     */
    void playSoundUI(UUID playerId, String soundId);
    
    /**
     * Check if a sound ID exists.
     */
    boolean soundExists(String soundId);
    
    /**
     * Get all available sound IDs matching a pattern.
     */
    List<String> getSoundIds(String pattern);
}

/**
 * Sound category for volume mixing.
 * Based on Hytale's SoundCategory enum.
 */
public enum SoundCategory {
    MASTER,
    MUSIC,
    AMBIENT,
    PLAYER,
    BLOCKS,
    HOSTILE,
    NEUTRAL,
    WEATHER,
    VOICE,
    UI
}
```

---

### AA-120: Notification Accessor (NEW - Hytale Pattern)

> [!note] Hytale Discovery
> Hytale uses `NotificationUtil.sendNotification()` for toast-style notifications with icons. This is separate from the UI system.

```java
/**
 * Platform-agnostic notification operations.
 * For Hytale-style pop-up notifications (not chat messages).
 */
public interface NotificationAccessor {
    
    /**
     * Send a notification to a player.
     */
    void sendNotification(UUID playerId, NotificationData notification);
    
    /**
     * Send a simple text notification.
     */
    default void sendNotification(UUID playerId, String title, String message) {
        sendNotification(playerId, NotificationData.of(title, message));
    }
    
    /**
     * Send a notification with an icon.
     */
    default void sendNotification(UUID playerId, String title, String message, String iconId) {
        sendNotification(playerId, new NotificationData(title, message, iconId, null));
    }
}

/**
 * Notification data for pop-up notifications.
 */
public record NotificationData(
    String primaryText,
    String secondaryText,
    String iconId,
    String color
) {
    public static NotificationData of(String primary, String secondary) {
        return new NotificationData(primary, secondary, null, null);
    }
    
    public NotificationData withIcon(String iconId) {
        return new NotificationData(primaryText, secondaryText, iconId, color);
    }
    
    public NotificationData withColor(String hexColor) {
        return new NotificationData(primaryText, secondaryText, iconId, hexColor);
    }
}
```

---

### AA-130: Hologram Accessor (NEW - Hytale Pattern)

> [!note] Hytale Discovery
> Text holograms in Hytale use the entity system with `Nameplate` components. This accessor provides a simple API.

```java
/**
 * Platform-agnostic hologram/floating text operations.
 */
public interface HologramAccessor {
    
    /**
     * Create a hologram at a location.
     * @return Hologram ID for future operations
     */
    String createHologram(LocationData location, List<String> lines);
    
    /**
     * Create a hologram visible only to specific players.
     */
    String createHologram(LocationData location, List<String> lines, Set<UUID> viewers);
    
    /**
     * Update hologram text.
     */
    void updateHologram(String hologramId, List<String> lines);
    
    /**
     * Move hologram to new location.
     */
    void moveHologram(String hologramId, LocationData newLocation);
    
    /**
     * Remove hologram.
     */
    void removeHologram(String hologramId);
    
    /**
     * Show hologram to a player.
     */
    void showToPlayer(String hologramId, UUID playerId);
    
    /**
     * Hide hologram from a player.
     */
    void hideFromPlayer(String hologramId, UUID playerId);
    
    /**
     * Check if hologram exists.
     */
    boolean exists(String hologramId);
}
```

---

### AA-140: World Executor (NEW - Critical for Hytale ECS)

> [!danger] Critical Pattern
> Hytale's ECS requires ALL entity operations to run on the world thread via `world.execute()`. This interface abstracts that requirement so business logic stays clean.

```java
/**
 * Thread-safe execution context for entity operations.
 * 
 * Hytale's Entity Component System (ECS) requires all entity operations
 * to run on the world thread. This interface hides that complexity.
 * 
 * Business logic code should NOT need to use this directly - the
 * accessor implementations handle it internally. This is exposed for
 * advanced use cases requiring explicit thread control.
 */
public interface WorldExecutor {
    
    /**
     * Execute an action on the world thread, blocking until complete.
     * Use for operations that need immediate results.
     */
    void executeSync(Runnable action);
    
    /**
     * Execute an action on the world thread and return a result, blocking.
     */
    <T> T executeSync(Supplier<T> action);
    
    /**
     * Execute an action on the world thread asynchronously.
     * Returns immediately, action runs when world thread is available.
     */
    CompletableFuture<Void> executeAsync(Runnable action);
    
    /**
     * Execute an action and get result asynchronously.
     */
    <T> CompletableFuture<T> executeAsync(Supplier<T> action);
    
    /**
     * Check if current thread is the world thread.
     * If true, operations can run directly without execute().
     */
    boolean isWorldThread();
    
    /**
     * Execute only if not already on world thread.
     * Optimizes by skipping thread switch when unnecessary.
     */
    default void executeSmart(Runnable action) {
        if (isWorldThread()) {
            action.run();
        } else {
            executeSync(action);
        }
    }
    
    /**
     * Execute with result, smart thread handling.
     */
    default <T> T executeSmart(Supplier<T> action) {
        if (isWorldThread()) {
            return action.get();
        } else {
            return executeSync(action);
        }
    }
}
```

---

## Module Structure

```
sm-accessor-api/
├── pom.xml (or build.gradle)
├── src/main/java/com/lotr/accessor/
│   ├── AccessorProvider.java
│   ├── player/
│   │   ├── PlayerAccessor.java
│   │   └── PlayerData.java
│   ├── entity/
│   │   ├── EntityAccessor.java
│   │   └── EntityData.java
│   ├── item/
│   │   ├── ItemAccessor.java
│   │   ├── ItemData.java
│   │   └── ItemDefinition.java
│   ├── inventory/
│   │   └── InventoryAccessor.java
│   ├── world/
│   │   ├── WorldAccessor.java
│   │   ├── WorldExecutor.java
│   │   ├── LocationData.java
│   │   ├── TimeOfDay.java
│   │   └── Weather.java
│   ├── event/
│   │   ├── EventAccessor.java
│   │   ├── EventData.java
│   │   ├── EventHandler.java
│   │   ├── EventPriority.java
│   │   └── EventTypes.java
│   ├── scheduler/
│   │   ├── SchedulerAccessor.java
│   │   └── TaskHandle.java
│   ├── storage/
│   │   ├── StorageAccessor.java
│   │   ├── DataStore.java
│   │   └── PlayerDataStore.java
│   ├── sound/
│   │   ├── SoundAccessor.java
│   │   └── SoundCategory.java
│   ├── notification/
│   │   ├── NotificationAccessor.java
│   │   └── NotificationData.java
│   ├── hologram/
│   │   └── HologramAccessor.java
│   └── ui/
│       ├── UIAccessor.java
│       ├── TitleData.java
│       ├── ToastData.java
│       └── MessageData.java
└── src/test/java/
    └── (unit tests for DTOs)
```

---

## Usage Example

```java
// In any standalone mod - NO Hytale imports!
public class QuestProgressService {
    
    private final PlayerAccessor playerAccessor;
    private final InventoryAccessor inventoryAccessor;
    private final EventAccessor eventAccessor;
    
    public QuestProgressService(AccessorProvider provider) {
        this.playerAccessor = provider.getPlayerAccessor();
        this.inventoryAccessor = provider.getInventoryAccessor();
        this.eventAccessor = provider.getEventAccessor();
        
        // Register for events
        eventAccessor.registerHandler(EventTypes.ITEM_PICKUP, this::onItemPickup);
        eventAccessor.registerHandler(EventTypes.ENTITY_DEATH, this::onEntityDeath);
    }
    
    private void onItemPickup(EventData event) {
        UUID playerId = event.playerId();
        String itemId = event.getData("itemId", String.class);
        int count = event.getData("count", Integer.class);
        
        // Update quest progress - pure business logic
        updateGatherObjectives(playerId, itemId, count);
    }
    
    private void onEntityDeath(EventData event) {
        UUID killerId = event.getData("killerId", UUID.class);
        String entityType = event.getData("entityType", String.class);
        
        if (killerId != null) {
            updateKillObjectives(killerId, entityType);
        }
    }
    
    public boolean checkQuestRequirements(UUID playerId, QuestRequirements reqs) {
        // All through accessors - testable without game engine
        int level = playerAccessor.getLevel(playerId);
        if (level < reqs.minLevel()) {
            return false;
        }
        
        if (reqs.requiredItem() != null) {
            if (!inventoryAccessor.hasItem(playerId, reqs.requiredItem(), 1)) {
                return false;
            }
        }
        
        return true;
    }
}
```

---

## Testing

With accessor interfaces, unit testing is trivial:

```java
@Test
void testQuestRequirements() {
    // Create mock accessor
    PlayerAccessor mockPlayer = mock(PlayerAccessor.class);
    when(mockPlayer.getLevel(PLAYER_ID)).thenReturn(25);
    
    InventoryAccessor mockInventory = mock(InventoryAccessor.class);
    when(mockInventory.hasItem(PLAYER_ID, "quest_key", 1)).thenReturn(true);
    
    AccessorProvider provider = mock(AccessorProvider.class);
    when(provider.getPlayerAccessor()).thenReturn(mockPlayer);
    when(provider.getInventoryAccessor()).thenReturn(mockInventory);
    
    QuestProgressService service = new QuestProgressService(provider);
    
    QuestRequirements reqs = new QuestRequirements(20, "quest_key");
    assertTrue(service.checkQuestRequirements(PLAYER_ID, reqs));
}
```

---

## Related Documents

- [SM-11: Hytale Adapter](SM-11-hytale-adapter.md) - Hytale implementation
- [SM-12: Core Library](SM-12-core-lib.md) - Common utilities using accessors
- [SF-01: Accessor API](../00-Argonath-Specifications/00-Architecture/SF-01-accessor-api.md) - This is the specification document (includes full PAL)
- [SM-REVIEW: Incoherences](SM-REVIEW-incoherences-and-coupling.md) - Why this module is needed

## Design

### Component Context

![Component Diagram for SF-01: Accessor API - Detailed](../docs/diagrams/02-framework-accessor_plantuml_2.png)

*Detailed component breakdown showing all accessor interfaces and their relationships*

---

## 📚 Documentation

- 🌐 [**Documentation Website**](https://argonath-systems.github.io/00-Argonath-Wiki)
- 📖 [**Accessor API Guide**](https://argonath-systems.github.io/00-Argonath-Wiki/docs/api/accessor-api.html)
- 🏗️ [**Architecture Guide**](https://argonath-systems.github.io/00-Argonath-Wiki/docs/architecture/overview.html)

## 🤝 Contributing

See [CONTRIBUTING.md](../CONTRIBUTING.md) for development guidelines.

**Special Note**: This module must remain 100% platform-agnostic. No Hytale imports allowed.

## 💬 Community

- 💬 [**Discord**](https://discord.gg/RK3MtpyH) - Chat and support
- 🐛 [**Issues**](https://github.com/orgs/Argonath-Systems/issues) - Bug reports
- 📖 [**Discussions**](https://github.com/orgs/Argonath-Systems/discussions) - Q&A

## 📄 License

MIT License - Copyright © 2025 Argonath Systems. See [LICENSE](../LICENSE) for details.

---

<div align="center">

Part of the [**Argonath Systems**](https://github.com/orgs/Argonath-Systems/) ecosystem

[Documentation](https://argonath-systems.github.io/00-Argonath-Wiki) • [Discord](https://discord.gg/RK3MtpyH) • [GitHub](https://github.com/orgs/Argonath-Systems/)

</div>

---

## 🆕 DataValue Type System (v2.0.0)

### Overview

Version 2.0.0 introduces the `DataValue` sealed interface to replace generic `Object` types throughout the API. This provides compile-time type safety and eliminates runtime ClassCastException errors.

### The DataValue Sealed Interface

```java
public sealed interface DataValue permits
    DataValue.StringValue,
    DataValue.IntValue,
    DataValue.LongValue,
    DataValue.DoubleValue,
    DataValue.BoolValue,
    DataValue.ListValue,
    DataValue.MapValue {
    
    // Factory methods
    static DataValue of(String value) { ... }
    static DataValue of(int value) { ... }
    static DataValue of(long value) { ... }
    static DataValue of(double value) { ... }
    static DataValue of(boolean value) { ... }
    static DataValue of(List<DataValue> value) { ... }
    static DataValue of(Map<String, DataValue> value) { ... }
    
    // Safe extraction methods
    Optional<String> asString();
    Optional<Integer> asInt();
    Optional<Long> asLong();
    Optional<Double> asDouble();
    Optional<Boolean> asBool();
    Optional<List<DataValue>> asList();
    Optional<Map<String, DataValue>> asMap();
    
    // Convenience methods with defaults
    String asStringOr(String defaultValue);
    int asIntOr(int defaultValue);
    long asLongOr(long defaultValue);
    double asDoubleOr(double defaultValue);
    boolean asBoolOr(boolean defaultValue);
}
```

### Usage Examples

#### Creating DataValue Instances

```java
// Primitive values
DataValue name = DataValue.of("Excalibur");
DataValue damage = DataValue.of(50);
DataValue weight = DataValue.of(3.5);
DataValue magical = DataValue.of(true);

// Collections
List<DataValue> enchantments = List.of(
    DataValue.of("sharpness"),
    DataValue.of("durability")
);
DataValue enchants = DataValue.of(enchantments);

Map<String, DataValue> itemData = Map.of(
    "name", DataValue.of("Excalibur"),
    "damage", DataValue.of(50),
    "enchantments", DataValue.of(enchantments)
);
DataValue metadata = DataValue.of(itemData);
```

#### Extracting Values Safely

```java
// Using Optional
DataValue value = DataValue.of("hello");
Optional<String> str = value.asString();  // Present
Optional<Integer> num = value.asInt();    // Empty (wrong type)

str.ifPresent(s -> System.out.println("String: " + s));

// Using defaults
String text = value.asStringOr("default");
int number = value.asIntOr(0);

// Pattern matching (exhaustive!)
String description = switch (value) {
    case DataValue.StringValue(String s) -> "String: " + s;
    case DataValue.IntValue(int i) -> "Integer: " + i;
    case DataValue.LongValue(long l) -> "Long: " + l;
    case DataValue.DoubleValue(double d) -> "Double: " + d;
    case DataValue.BoolValue(boolean b) -> "Boolean: " + b;
    case DataValue.ListValue(List<DataValue> list) -> "List with " + list.size() + " items";
    case DataValue.MapValue(Map<String, DataValue> map) -> "Map with " + map.size() + " entries";
};
```

#### Working with Entity Metadata

```java
// ❌ OLD (v1.x) - Unsafe casting
Object health = entityAccessor.getMetadata(entity, "health");
if (health instanceof Integer hp) {
    entityAccessor.setMetadata(entity, "health", hp - damage);
}

// ✅ NEW (v2.0.0) - Type-safe
Optional<Integer> health = entityAccessor.getMetadataInt(entity, "health");
health.ifPresent(hp -> {
    entityAccessor.setMetadataInt(entity, "health", hp - damage);
});

// Or use convenience methods
int currentHealth = entityAccessor.getMetadataInt(entity, "health").orElse(100);
entityAccessor.setMetadataInt(entity, "health", currentHealth - damage);
```

#### Working with Item Custom Data

```java
// ❌ OLD (v1.x)
Map<String, Object> customData = itemData.getCustomData();
String enchantment = (String) customData.get("enchantment");

// ✅ NEW (v2.0.0) - Type-safe access
Map<String, DataValue> customData = itemData.getCustomData();
String enchantment = itemData.getCustomDataString("enchantment").orElse("none");

// Multiple properties
Optional<String> type = itemData.getCustomDataString("type");
Optional<Integer> level = itemData.getCustomDataInt("level");
Optional<Boolean> soulbound = itemData.getCustomDataBool("soulbound");
```

#### Working with Event Data

```java
// ❌ OLD (v1.x)
Map<String, Object> eventData = event.getData();
Object damageObj = eventData.get("damage");
if (damageObj instanceof Integer dmg) {
    // Handle damage
}

// ✅ NEW (v2.0.0)
Optional<Integer> damage = event.getDataInt("damage");
Optional<String> damageType = event.getDataString("damageType");
Optional<Boolean> isCritical = event.getDataBool("critical");

damage.ifPresent(dmg -> {
    if (isCritical.orElse(false)) {
        handleCriticalDamage(dmg * 2);
    } else {
        handleNormalDamage(dmg);
    }
});
```

### Why DataValue?

#### ❌ Problems with Object

```java
// Runtime errors
Map<String, Object> data = new HashMap<>();
data.put("level", 50);

String level = (String) data.get("level");  // ClassCastException!

// No IDE autocomplete
Object value = data.get("key");
// What methods can I call?
// What type is this?
```

#### ✅ Benefits of DataValue

```java
// Compile-time safety
Map<String, DataValue> data = new HashMap<>();
data.put("level", DataValue.of(50));

Optional<String> level = data.get("level").flatMap(DataValue::asString);
// Empty - wrong type, no exception!

Optional<Integer> levelNum = data.get("level").flatMap(DataValue::asInt);
// Present with value 50

// Full IDE support
DataValue value = data.get("key");
value.asString();  // Autocomplete shows all methods
value.asInt();     // Type hints available
value.asBool();    // Documentation in tooltips
```

### Migration from v1.x to v2.0.0

See the comprehensive [DataValue Migration Guide](../../00-Argonath-Specifications/00-Architecture/DATAVALUE_MIGRATION_GUIDE.md) for:
- Complete API change reference
- Step-by-step migration examples
- Common patterns and solutions
- YAML serialization helpers
- Testing strategies

**Quick Migration Checklist:**
1. Replace `Map<String, Object>` with `Map<String, DataValue>`
2. Use `DataValue.of()` when storing values
3. Use `asString()`, `asInt()`, etc. when retrieving
4. Use convenience methods like `getDataString()` in DTOs
5. Replace `getData(key, Class<T>)` with `getDataString(key)`
6. Remove `getDataOrDefault()` calls, use `.orElse()` instead

### Performance Notes

- **Zero overhead:** DataValue records compile to efficient bytecode
- **No boxing:** Primitive variants avoid boxing in most cases  
- **Sealed interface:** Enables JVM optimizations
- **Pattern matching:** Compiler generates optimal switch bytecode

### Further Reading

- [OBJECT_TYPE_REMEDIATION_PLAN.md](../../00-Argonath-Specifications/00-Architecture/OBJECT_TYPE_REMEDIATION_PLAN.md) - Technical design document
- [OBJECT_TYPE_REMEDIATION_PROGRESS.md](../../00-Argonath-Specifications/00-Architecture/OBJECT_TYPE_REMEDIATION_PROGRESS.md) - Implementation progress
- [DATAVALUE_MIGRATION_GUIDE.md](../../00-Argonath-Specifications/00-Architecture/DATAVALUE_MIGRATION_GUIDE.md) - Complete migration guide
- [DataValue.java](src/main/java/com/argonathsystems/framework/accessorapi/data/DataValue.java) - Source code with full JavaDoc

---

