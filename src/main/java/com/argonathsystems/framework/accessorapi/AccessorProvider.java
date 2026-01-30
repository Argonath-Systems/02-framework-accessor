package com.argonathsystems.framework.accessorapi;

/**
 * Main entry point for accessing platform-agnostic game accessors.
 * 
 * <p>Implementations of this interface are provided by platform adapters
 * (e.g., HytaleAdapterProvider) and injected into mods at runtime.
 * 
 * <h2>Usage</h2>
 * <pre>{@code
 * public class MyMod {
 *     private final PlayerAccessor playerAccessor;
 *     
 *     public MyMod(AccessorProvider provider) {
 *         this.playerAccessor = provider.getPlayerAccessor();
 *     }
 * }
 * }</pre>
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 */
public interface AccessorProvider {

    /**
     * Get the player accessor for player-related operations.
     * 
     * @return PlayerAccessor instance
     */
    PlayerAccessor getPlayerAccessor();

    /**
     * Get the item accessor for item-related operations.
     * 
     * @return ItemAccessor instance
     */
    ItemAccessor getItemAccessor();

    /**
     * Get the world accessor for world/zone operations.
     * 
     * @return WorldAccessor instance
     */
    WorldAccessor getWorldAccessor();

    /**
     * Get the world management accessor (dynamic world creation).
     * @return WorldManagementAccessor instance
     */
    WorldManagementAccessor getWorldManagementAccessor();

    /**
     * Get the event accessor for event registration and emission.
     * 
     * @return EventAccessor instance
     */
    EventAccessor getEventAccessor();

    /**
     * Get the inventory accessor for inventory operations.
     * 
     * @return InventoryAccessor instance
     */
    InventoryAccessor getInventoryAccessor();

    /**
     * Get the scheduler accessor for task scheduling.
     * 
     * @return SchedulerAccessor instance
     */
    SchedulerAccessor getSchedulerAccessor();

    /**
     * Get the entity accessor for entity-related operations.
     * 
     * @return EntityAccessor instance
     */
    EntityAccessor getEntityAccessor();

    /**
     * Get the storage accessor for data persistence.
     * 
     * @return StorageAccessor instance
     */
    StorageAccessor getStorageAccessor();

    /**
     * Get the UI accessor for custom user interfaces.
     * 
     * @return UIAccessor instance
     */
    UIAccessor getUIAccessor();

    /**
     * Get the sound accessor for playing sounds.
     * 
     * @return SoundAccessor instance
     */
    SoundAccessor getSoundAccessor();

    /**
     * Get the notification accessor for toast/notifications.
     *
     * @return NotificationAccessor instance
     */
    NotificationAccessor getNotificationAccessor();
    
    /**
     * Get the command accessor for registering commands.
     * @return CommandAccessor instance
     */
    CommandAccessor getCommandAccessor();

    /**
     * Get the config accessor for loading configs.
     * @return ConfigAccessor instance
     */
    ConfigAccessor getConfigAccessor();

    /**
     * Get the hologram accessor for floating text.
     * 
     * @return HologramAccessor instance
     */
    HologramAccessor getHologramAccessor();

    /**
     * Get the asset accessor for accessing game assets.
     * 
     * @return AssetAccessor instance
     */
    AssetAccessor getAssetAccessor();

    /**
     * Get the guild accessor for guild management.
     * 
     * @return GuildAccessor instance
     */
    GuildAccessor getGuildAccessor();

    /**
     * Get the world executor for thread-safe operations.
     * 
     * @return WorldExecutor instance
     */
    com.argonathsystems.framework.accessorapi.thread.WorldExecutor getWorldExecutor();

    /**
     * Get the instance accessor for instanced world management.
     * 
     * <p>Used for dungeons, raids, housing, and other isolated world instances.
     * 
     * @return InstanceAccessor instance
     * @since 2.1.0
     */
    InstanceAccessor getInstanceAccessor();

    /**
     * Get the model animation accessor for animation discovery.
     * 
     * <p>Used to query model assets for their available animations
     * and discover native animation-sound pairings.
     * 
     * @return ModelAnimationAccessor instance
     * @since 2.2.0
     */
    ModelAnimationAccessor getModelAnimationAccessor();

    /**
     * Get current platform identifier.
     * @return Platform ID string (e.g. "hytale", "mock")
     */
    String getPlatformId();

    /**
     * Check if a capability is currently supported.
     * @param capability The capability to check.
     * @return true if supported, false otherwise.
     */
    boolean supports(Capability capability);

    /**
     * Enumeration of platform capabilities.
     */
    enum Capability {
        /** Custom UI support. */
        CUSTOM_UI,
        /** Particle effects support. */
        PARTICLE_EFFECTS,
        /** Custom sounds support. */
        CUSTOM_SOUNDS,
        /** Persistent storage support. */
        PERSISTENT_STORAGE,
        /** Network synchronization support. */
        NETWORK_SYNC,
        /** Hologram support. */
        HOLOGRAMS,
        /** Notification support. */
        NOTIFICATIONS,
        /** Instance/world management support. */
        INSTANCE_MANAGEMENT,
        /** Model animation discovery support. */
        MODEL_ANIMATION
    }
}
