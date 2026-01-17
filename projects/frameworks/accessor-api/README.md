# SF-01: Accessor API

> Platform-agnostic API layer for game engine interaction. **ZERO Hytale imports allowed.**

---

## 📋 Overview

| Attribute | Value |
|-----------|-------|
| **Module ID** | `sf-accessor-api` |
| **Maven Artifact** | `com.lordofthetales.framework:accessor-api` |
| **License** | MIT |
| **Dependencies** | None (zero dependencies) |
| **Java Version** | 25+ |

### Value Proposition

- **Abstraction**: Defines platform-agnostic interfaces for all game interactions
- **Testability**: Enables mock implementations for unit testing without game engine
- **Portability**: Isolates all platform code to adapter modules
- **Stability**: Protects business logic from Hytale Alpha API changes

---

## 🏗️ C4 Architecture

### C1: System Context

```
┌─────────────────────────────────────────────────────────────────────────┐
│                              CONSUMERS                                  │
├─────────────────────────────────────────────────────────────────────────┤
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐   │
│  │ Quest Book  │  │ Loot Engine │  │ PoE Items   │  │ LOTR Core   │   │
│  │ (SM-04)     │  │ (SM-07)     │  │ (SM-08)     │  │             │   │
│  └──────┬──────┘  └──────┬──────┘  └──────┬──────┘  └──────┬──────┘   │
│         │                │                │                │          │
└─────────┼────────────────┼────────────────┼────────────────┼──────────┘
          │                │                │                │
          ▼                ▼                ▼                ▼
┌─────────────────────────────────────────────────────────────────────────┐
│                                                                         │
│                    ╔═══════════════════════════════╗                   │
│                    ║   SF-01: ACCESSOR API         ║                   │
│                    ║   ** ZERO HYTALE IMPORTS **   ║                   │
│                    ╚═══════════════════════════════╝                   │
│                                                                         │
└───────────────────────────────────────────────────────────────────────┬─┘
                                    │ implemented by
                                    ▼
┌─────────────────────────────────────────────────────────────────────────┐
│                    SA-01: Hytale Adapter                                │
│                    ** ONLY HYTALE IMPORTS HERE **                       │
└───────────────────────────────────┬─────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────────────┐
│                    Hytale Game Engine API (Alpha)                       │
└─────────────────────────────────────────────────────────────────────────┘
```

### C2: Container View

```
┌──────────────────────────────────────────────────────────────────────────────┐
│                         SF-01: ACCESSOR API                                  │
├──────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌────────────────────────────────────────────────────────────────────────┐ │
│  │                         ACCESSOR INTERFACES                            │ │
│  │                                                                        │ │
│  │  ┌────────────────┐  ┌────────────────┐  ┌────────────────┐           │ │
│  │  │ PlayerAccessor │  │ EntityAccessor │  │  ItemAccessor  │           │ │
│  │  └────────────────┘  └────────────────┘  └────────────────┘           │ │
│  │                                                                        │ │
│  │  ┌────────────────┐  ┌────────────────┐  ┌────────────────┐           │ │
│  │  │InventoryAccess │  │ WorldAccessor  │  │ EventAccessor  │           │ │
│  │  └────────────────┘  └────────────────┘  └────────────────┘           │ │
│  │                                                                        │ │
│  │  ┌────────────────┐  ┌────────────────┐  ┌────────────────┐           │ │
│  │  │SchedulerAccess │  │ StorageAccessor│  │  UIAccessor    │           │ │
│  │  └────────────────┘  └────────────────┘  └────────────────┘           │ │
│  │                                                                        │ │
│  │  ┌────────────────┐  ┌────────────────┐  ┌────────────────┐           │ │
│  │  │ SoundAccessor  │  │ NotifyAccessor │  │HologramAccessor│  [NEW]    │ │
│  │  └────────────────┘  └────────────────┘  └────────────────┘           │ │
│  │                                                                        │ │
│  │  ┌──────────────────────────────────────────────────────────────────┐ │ │
│  │  │                    WorldExecutor [CRITICAL]                      │ │ │
│  │  │         Thread-safe execution for Hytale ECS pattern             │ │ │
│  │  └──────────────────────────────────────────────────────────────────┘ │ │
│  └────────────────────────────────────────────────────────────────────────┘ │
│                                                                              │
│  ┌────────────────────────────────────────────────────────────────────────┐ │
│  │                     DATA TRANSFER OBJECTS (DTOs)                       │ │
│  │                                                                        │ │
│  │  PlayerData │ EntityData │ ItemData │ LocationData │ InventoryData    │ │
│  │  EventData │ MessageData │ SoundData │ NotificationData │ HologramData│ │
│  └────────────────────────────────────────────────────────────────────────┘ │
│                                                                              │
│  ┌────────────────────────────────────────────────────────────────────────┐ │
│  │                           EVENT TYPES                                  │ │
│  │                                                                        │ │
│  │  GameEvent (base) │ PlayerJoinEvent │ EntityKillEvent │ ItemPickupEvent│ │
│  │  BlockBreakEvent │ CraftEvent │ DialogueEvent │ ZoneEnterEvent        │ │
│  └────────────────────────────────────────────────────────────────────────┘ │
│                                                                              │
└──────────────────────────────────────────────────────────────────────────────┘
```

### C3: Component Detail

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              AccessorProvider                                   │
│                          (Central Factory Interface)                            │
├─────────────────────────────────────────────────────────────────────────────────┤
│                                                                                 │
│  + getPlayerAccessor(): PlayerAccessor                                          │
│  + getEntityAccessor(): EntityAccessor                                          │
│  + getItemAccessor(): ItemAccessor                                              │
│  + getInventoryAccessor(): InventoryAccessor                                    │
│  + getWorldAccessor(): WorldAccessor                                            │
│  + getEventAccessor(): EventAccessor                                            │
│  + getSchedulerAccessor(): SchedulerAccessor                                    │
│  + getStorageAccessor(): StorageAccessor                                        │
│  + getUIAccessor(): UIAccessor                                                  │
│  + getSoundAccessor(): SoundAccessor                                            │
│  + getNotificationAccessor(): NotificationAccessor                              │
│  + getHologramAccessor(): HologramAccessor                                      │
│  + getWorldExecutor(): WorldExecutor                                            │
│  + getPlatformId(): String                                                      │
│  + supports(Capability): boolean                                                │
│                                                                                 │
│  enum Capability { CUSTOM_UI, PARTICLES, SOUNDS, STORAGE, HOLOGRAMS, ... }     │
│                                                                                 │
└─────────────────────────────────────────────────────────────────────────────────┘
          │
          ├──► PlayerAccessor
          │    ├── getPlayer(UUID): Optional<PlayerData>
          │    ├── getPlayerByName(String): Optional<PlayerData>
          │    ├── getOnlinePlayers(): List<PlayerData>
          │    ├── getLevel(UUID): int
          │    ├── getHealth(UUID): double
          │    ├── getLocation(UUID): LocationData
          │    ├── hasPermission(UUID, String): boolean
          │    ├── getFlag(UUID, String, Class<T>): Optional<T>
          │    ├── setFlag(UUID, String, Object): void
          │    ├── teleport(UUID, LocationData): void
          │    ├── sendMessage(UUID, MessageData): void
          │    └── playSound(UUID, String, float, float): void
          │
          ├──► EntityAccessor
          │    ├── getEntity(UUID): Optional<EntityData>
          │    ├── getEntitiesInRadius(LocationData, double): List<EntityData>
          │    ├── spawn(String, LocationData, Map<String,Object>): UUID
          │    ├── damage(UUID, double, UUID, String): void
          │    ├── heal(UUID, double): void
          │    └── despawn(UUID): void
          │
          ├──► InventoryAccessor
          │    ├── getContents(UUID): List<ItemData>
          │    ├── getItem(UUID, int): Optional<ItemData>
          │    ├── addItem(UUID, ItemData): Optional<ItemData>
          │    ├── removeItem(UUID, String, int): boolean
          │    ├── hasItem(UUID, String, int): boolean
          │    └── countItem(UUID, String): int
          │
          ├──► WorldExecutor [CRITICAL FOR HYTALE]
          │    ├── executeSync(Runnable): void
          │    ├── executeSync(Supplier<T>): T
          │    ├── executeAsync(Runnable): CompletableFuture<Void>
          │    ├── executeAsync(Supplier<T>): CompletableFuture<T>
          │    └── isWorldThread(): boolean
          │
          └──► [Other Accessors...]
```

---

## ⚠️ Hytale API Challenges

### Challenge 1: ECS Architecture (Not Traditional OOP)

**Problem:** Hytale uses Entity-Component-System (ECS), not traditional OOP objects.

```java
// ❌ WHAT YOU MIGHT EXPECT (Traditional OOP)
Player player = server.getPlayer(uuid);
player.setHealth(100);
player.teleport(location);

// ✅ WHAT HYTALE ACTUALLY USES (ECS)
PlayerRef playerRef = /* obtained from event */;
Ref<EntityStore> entityRef = playerRef.getReference();
Store<EntityStore> store = entityRef.getStore();

world.execute(() -> {  // MUST run on world thread!
    Player playerComponent = store.getComponent(entityRef, Player.getComponentType());
    TransformComponent transform = store.getComponent(entityRef, TransformComponent.getComponentType());
    // ... work with components
});
```

**Solution:** The `WorldExecutor` interface abstracts thread-safe ECS access.

### Challenge 2: No Direct Player Lookup

**Problem:** Hytale has NO `server.getPlayer(UUID)` method.

```java
// ❌ THIS DOES NOT EXIST IN HYTALE
Player player = server.getPlayer(playerId);

// ✅ MUST TRACK PLAYERS OURSELVES
// Listen to PlayerReadyEvent, cache PlayerRef
// Clean cache on disconnect
```

**Solution:** The adapter maintains a `PlayerRefCache`.

### Challenge 3: Thread Safety Requirements

**Problem:** ALL entity operations MUST run on the world thread.

```java
// ❌ WILL CAUSE CRASHES
public void teleportPlayer(UUID playerId, LocationData location) {
    PlayerRef ref = playerCache.get(playerId);
    ref.getReference().getStore().getComponent(...);  // Wrong thread!
}

// ✅ CORRECT PATTERN
public void teleportPlayer(UUID playerId, LocationData location) {
    worldExecutor.executeSync(() -> {
        // Safe to access components here
    });
}
```

### Challenge 4: Players Can Disconnect Mid-Operation

**Problem:** Player may disconnect while operation is queued for world thread.

```java
// ❌ WILL THROW NullPointerException
worldExecutor.executeSync(() -> {
    Player player = getPlayerComponent(playerId);
    player.setHealth(100);  // player may be null!
});

// ✅ ALWAYS NULL-CHECK
worldExecutor.executeSync(() -> {
    Player player = getPlayerComponent(playerId);
    if (player == null) return;  // Player disconnected
    player.setHealth(100);
});
```

### Challenge 5: Component Data vs DTOs

**Problem:** Hytale components are mutable references, not snapshots.

**Solution:** All accessors return DTOs (records), never engine types.

### Challenge 6: Event System Differences

**Problem:** Hytale events are different from traditional event systems.

**Solution:** `EventAccessor` translates between event systems.

---

## 📦 Package Structure

```
com.lordofthetales.framework.accessorapi/
├── AccessorProvider.java           # Central factory interface
├── Capability.java                 # Platform capability enum
│
├── player/
│   └── PlayerAccessor.java         # Player operations interface
│
├── entity/
│   └── EntityAccessor.java         # Entity CRUD interface
│
├── item/
│   └── ItemAccessor.java           # Item definition interface
│
├── inventory/
│   └── InventoryAccessor.java      # Inventory management interface
│
├── world/
│   ├── WorldAccessor.java          # World/zone queries interface
│   └── WorldExecutor.java          # Thread-safe execution [CRITICAL]
│
├── event/
│   ├── EventAccessor.java          # Event system interface
│   └── events/                     # Event type definitions
│
├── scheduler/
│   └── SchedulerAccessor.java      # Task scheduling interface
│
├── storage/
│   └── StorageAccessor.java        # Persistent storage interface
│
├── ui/
│   └── UIAccessor.java             # UI rendering interface
│
├── sound/
│   └── SoundAccessor.java          # Sound playback interface
│
├── notification/
│   └── NotificationAccessor.java   # Toast notifications interface
│
├── hologram/
│   └── HologramAccessor.java       # Floating text interface
│
└── dto/
    ├── PlayerData.java             # Player snapshot record
    ├── EntityData.java             # Entity snapshot record
    ├── ItemData.java               # Item instance record
    ├── LocationData.java           # Position/rotation record
    └── ...                         # Other DTOs
```

---

## 🔧 Usage

### Maven Coordinates

```xml
<dependency>
    <groupId>com.lordofthetales.framework</groupId>
    <artifactId>accessor-api</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

### Quick Start

```bash
just build
just test
just install
```

### Interfaces

| Interface | Description |
|-----------|-------------|
| `AccessorProvider` | Main entry point, provides all accessors |
| `PlayerAccessor` | Player information and actions |
| `EntityAccessor` | Entity CRUD operations |
| `ItemAccessor` | Item definitions and manipulation |
| `WorldAccessor` | World/zone information |
| `EventAccessor` | Event registration and emission |
| `InventoryAccessor` | Inventory management |
| `SchedulerAccessor` | Task scheduling |
| `StorageAccessor` | Persistent data storage |
| `UIAccessor` | UI rendering operations |
| `SoundAccessor` | Sound playback |
| `NotificationAccessor` | Toast notifications |
| `HologramAccessor` | Floating text entities |
| `WorldExecutor` | Thread-safe ECS execution |

### DTOs (Data Transfer Objects)

| DTO | Description |
|-----|-------------|
| `PlayerData` | Platform-agnostic player info |
| `LocationData` | Position in the world |
| `ItemData` | Item instance data |
| `ItemDefinitionData` | Item type definition |
| `EventData` | Event information |

## Usage

```java
// ✅ CORRECT - Use accessor interfaces
public class MyFeature {
    private final PlayerAccessor playerAccessor;
    
    public MyFeature(AccessorProvider provider) {
        this.playerAccessor = provider.getPlayerAccessor();
    }
    
    public void doSomething(UUID playerId) {
        Optional<PlayerData> player = playerAccessor.getPlayer(playerId);
        // Business logic here
    }
}

// ❌ FORBIDDEN - Direct Hytale import
// import com.hytale.api.Player;  // COMPILE ERROR!
```

## License

MIT
