# Framework Accessor API - Platform Abstraction Layer

## 📋 Project Information

**Title:** Framework Accessor API - High-Level Game Engine Abstraction  
**Project Type:** Library / API Framework  
**Current Version:** 1.0.0  
**Hytale Version:** Alpha 1.0+  
**License:** All Rights Reserved

## 🎯 Purpose

The **Framework Accessor API** provides high-level accessor interfaces that abstract away platform-specific implementations, enabling framework and mod code to remain completely platform-agnostic. This is the cornerstone of the "Zero Hytale Imports" architecture.

## 📦 What's Included

- **PlayerAccessor**: Player entity operations and management
- **WorldAccessor**: World and location manipulation
- **ItemAccessor**: Item creation and inventory management
- **UIAccessor**: User interface (HUD, pages, modals)
- **CommandSender**: Command execution interface
- **EntityAccessor**: Entity interactions and spawning
- **EventAccessor**: Event handling and registration

## ✨ Key Features

### 🏛️ Zero Hytale Imports Architecture
```
Mods/Features → Accessor API → Hytale Adapter → Hytale API
  (No imports)   (Interfaces)   (Implementation)  (Platform)
```

### 🎨 Comprehensive UI Management
```java
uiAccessor.showPage(player, "quest-tracker");
uiAccessor.addHud(player, "quest-hud", hyuimlContent);
uiAccessor.openModal(player, "confirmation-dialog");
```

### 🎭 Entity Management
```java
EntityRef entityRef = entityAccessor.spawnEntity(type, location);
Entity entity = entityRef.get();
```

### 📦 Modern API Patterns
- ECS (Entity Component System) support
- Reference-based entity handling
- Registry pattern for game assets
- Event-driven architecture

## 🚀 Installation

### Maven
```xml
<dependency>
    <groupId>com.argonathsystems</groupId>
    <artifactId>framework-accessor-api</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

## 📖 Usage Examples

### UI Management
```java
public class QuestUI {
    private final UIAccessor uiAccessor;
    
    public void showQuestTracker(Player player) {
        uiAccessor.showPage(player, "quest-tracker");
    }
    
    public void updateQuestHUD(Player player, Quest quest) {
        String hyuiml = buildQuestHUDML(quest);
        uiAccessor.updateHud(player, "quest-hud", hyuiml);
    }
}
```

### Command Execution
```java
public class QuestCommand {
    public void execute(CommandSender sender, String[] args) {
        if (!sender.hasPermission("quests.view")) {
            sender.sendMessage("No permission!");
            return;
        }
        
        if (sender.isPlayer()) {
            Player player = sender.asPlayer();
            // Execute player-specific logic
        }
    }
}
```

## 📸 Screenshots

![Architecture Diagram](screenshots/accessor-architecture.png)
![Interface Overview](screenshots/interface-overview.png)

## 🏷️ Tags

`accessor-pattern` `api` `abstraction-layer` `platform-agnostic` `zero-imports` `hytale` `lord-of-the-tales` `framework` `library`

## 🔗 Dependencies

- [Platform SDK](https://github.com/Argonath-Systems/01-platform-sdk)

## 🌐 Links

- **GitHub**: https://github.com/Argonath-Systems/02-framework-accessor
- **JavaDoc**: https://argonath-systems.github.io/02-framework-accessor

## 📝 Changelog

### Version 1.0.0 (2026-01-25)
- Initial release with all core accessors
- UI accessor with HUD management
- CommandSender interface
- ECS pattern support

## 📄 License

Copyright © 2025 Argonath Systems. All rights reserved.
