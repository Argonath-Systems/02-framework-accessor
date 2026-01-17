# Accessor API

> Platform-agnostic API layer for game engine interaction.

## ⚠️ CRITICAL Architecture Rule

**ZERO HYTALE IMPORTS ALLOWED** in this module.

This is the foundation abstraction layer. All other frameworks and mods depend on this module.

## Purpose

- Define platform-agnostic interfaces for all game interactions
- Use Data Transfer Objects (DTOs) instead of engine types
- Enable mock implementations for testing
- Isolate all Hytale-specific code to adapter modules
- Allow potential portability to other platforms

## Maven Coordinates

```xml
<dependency>
    <groupId>com.lordofthetales.framework</groupId>
    <artifactId>accessor-api</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

## Quick Start

```bash
just build
just test
just install
```

## Interfaces

### Core Accessors

| Interface | Description |
|-----------|-------------|
| `AccessorProvider` | Main entry point, provides all accessors |
| `PlayerAccessor` | Player information and actions |
| `ItemAccessor` | Item definitions and manipulation |
| `WorldAccessor` | World/zone information |
| `EventAccessor` | Event registration and emission |
| `InventoryAccessor` | Inventory management |
| `SchedulerAccessor` | Task scheduling |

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
