# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added
- **BlockAccessor Extensions** for container and block operations (2026-01-31):
  - `getBlockType(worldId, x, y, z)` - World-aware block type query
  - `setBlock(worldId, x, y, z, blockType)` - World-aware block modification
  - `isContainer(worldId, x, y, z)` - Check if block is a container
  - `getContainerType(worldId, x, y, z)` - Get container type (chest, barrel, etc.)
  - `getContainerSize(worldId, x, y, z)` - Get container slot count
  - `getContainersInChunk(worldId, chunkX, chunkZ)` - Find containers in chunk
  - `getContainersInRadius(worldId, x, y, z, radius)` - Find containers in radius
  - `getContainerTypes()` - Get known container type identifiers
  - `isAir(worldId, x, y, z)` - Check if block is air
  - `isSolid(worldId, x, y, z)` - Check if block is solid
  - Default methods for `LocationData` overloads

- **StorageAccessor Extensions** for async object persistence (2026-01-31):
  - `saveAsync(namespace, key, value, serializer)` - Async object save with serialization
  - `loadAsync(namespace, key, deserializer)` - Async object load with deserialization
  - `deleteAsync(namespace, key)` - Async object deletion
  - `existsAsync(namespace, key)` - Async existence check
  - `findKeysAsync(namespace, keyPrefix)` - Find keys by prefix
  - `setLong(namespace, key, value)` - Long value storage
  - `getLong(namespace, key)` - Long value retrieval
  - Sync wrappers: `save()`, `load()`, `delete()` as default methods

- **AccessorProvider.getBlockAccessor()** method for block/voxel operations

- **RenderAccessor** interface for UI-space 3D preview operations:
  - `showEntityPreview(UUID, String, Map)` - Show 3D entity preview in UI
  - `updateEntityPreview(UUID, String, Map)` - Update existing preview
  - `hideEntityPreview(UUID, String)` - Hide and remove preview
  - `setPreviewRotation(UUID, String, float)` - Rotate preview
  - `setPreviewEquipment(UUID, String, Map)` - Set equipment on preview
  - `setPreviewAnimation(UUID, String, String, boolean)` - Play animation on preview
  - `setPreviewScale(UUID, String, float)` - Scale preview entity
  - `setPreviewLighting(UUID, String, String)` - Set lighting preset
  - `setPreviewBackground(UUID, String, String)` - Set preview background
  - `hasActivePreview(UUID, String)` - Check if preview is active
  - Added `RENDER_PREVIEW` to `AccessorProvider.Capability` enum
  - Added `getRenderAccessor()` to `AccessorProvider` interface

- **AccessorRegistry.reset()** method for testing purposes:
  - Clears the registered provider reference
  - Allows proper test isolation between test cases
  - Should only be used in test environments

- **CameraAccessor** interface for platform-agnostic camera control:
  - `getCameraState(UUID)` / `setCameraState(UUID, CameraState)` - State management
  - `setCameraPosition(UUID, Vector3)` / `setCameraRotation(UUID, Vector2)` - Position/rotation control
  - `applyShake(UUID, float, long)` - Camera shake effects
  - `setLetterboxMode(UUID, boolean)` - Cinematic letterbox
  - `setDepthOfField(UUID, float, float)` / `resetDepthOfField(UUID)` - Depth of field effects
  - `setFieldOfView(UUID, float)` / `resetFieldOfView(UUID)` - FOV control
  - `enableCinematicMode(UUID)` / `disableCinematicMode(UUID)` - Cinematic mode toggle
  - Nested records: `CameraState`, `Vector3`, `Vector2` with lerp support
  - Specification: SF-NPC-044, IMPL-PLAN-2026-Q1-NPC-QUEST-ANIMATION Phase 6

- **Modal Operations** in `UIAccessor`:
  - `openModal(UUID playerId, String modalId, String content, UIContext context)` - Open a modal dialog
  - `closeModal(UUID playerId, String modalId)` - Close a modal dialog
  - `updateModal(UUID playerId, String modalId, String elementId, UIUpdateData data)` - Update modal data
  - `hasModalOpen(UUID playerId, String modalId)` - Check if modal is open

- **Page Operations** in `UIAccessor`:
  - `openPage(UUID playerId, String pageId, String content, UIContext context)` - Open a full-screen page
  - `closePage(UUID playerId, String pageId)` - Close a page
  - `updatePage(UUID playerId, String pageId, String elementId, UIUpdateData data)` - Update page data

- **Mount/Riding Operations** in `EntityAccessor`:
  - `mountEntity(UUID riderId, UUID mountId)` - Mount a rider onto a mount entity
  - `dismountEntity(UUID riderId)` - Dismount a rider from their current mount
  - `getMountedEntity(UUID riderId)` - Get the entity a rider is currently mounted on
  - `getPassengers(UUID mountId)` - Get all passengers currently riding a mount
  - `isMounted(UUID entityId)` - Default method to check if entity is mounted
  - `hasPassengers(UUID entityId)` - Default method to check if entity has passengers

### Changed

### Deprecated

### Removed

### Fixed

### Security

## [2.0.0] - 2026-01-27

### Added
- **BREAKING**: New `DataValue` sealed interface with 7 type-safe variants (StringValue, IntValue, LongValue, DoubleValue, BoolValue, ListValue, MapValue)
- **BREAKING**: New `UIContext` marker interface for type-safe UI context objects
- **BREAKING**: New `UIUpdateData` sealed interface with 6 variants for UI updates
- **BREAKING**: New `CommandSender` interface replacing Object in command execution
- **BREAKING**: New `HudLayoutData` record for type-safe HUD layouts
- **BREAKING**: New `PlatformEntity` interface for platform-specific entity wrappers
- Type-safe factory methods: `DataValue.of()` overloads for all primitive types
- Convenience getter methods: `asString()`, `asInt()`, `asLong()`, etc. returning `Optional<T>`
- Default methods with fallback: `asStringOr(default)`, `asIntOr(default)`, etc.

### Changed
- **BREAKING**: `CommandAccessor.execute()` now uses `CommandSender` instead of Object
- **BREAKING**: `UIAccessor.openUI()` parameter changed from `Object context` to `UIContext`
- **BREAKING**: `UIAccessor.sendUIUpdate()` parameter changed from `Object data` to `UIUpdateData`
- **BREAKING**: `UIAccessor.updateHudLayout()` parameter changed from `Map<String, Object>` to `HudLayoutData`
- **BREAKING**: `EntityAccessor.getMetadata()/setMetadata()` now use `DataValue` instead of Object
- **BREAKING**: `PlayerAccessor.getPlayerId()` now uses `PlatformEntity` instead of Object
- **BREAKING**: `ItemData.customData` changed from `Map<String, Object>` to `Map<String, DataValue>`
- **BREAKING**: `EventData.data` changed from `Map<String, Object>` to `Map<String, DataValue>`
- **BREAKING**: `UIElement.value` and `properties` now use `DataValue`
- Added type-safe convenience methods to all DTOs (getCustomDataString(), getDataInt(), etc.)

### Removed
- **BREAKING**: `CommandAccessor.register(Object command)` method removed
- **BREAKING**: Generic type parameters from metadata and data methods

## [1.0.0] - 2026-01-25

### Added
- Initial release
- Core functionality implemented
- Documentation and examples
- Build system configured

[Unreleased]: https://github.com/Argonath-Systems/02-framework-accessor/compare/v1.0.0...HEAD
[1.0.0]: https://github.com/Argonath-Systems/02-framework-accessor/releases/tag/v1.0.0
