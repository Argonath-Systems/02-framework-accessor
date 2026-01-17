package com.lordofthetales.framework.accessorapi;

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
 * @author LordOfTheTales Team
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
}
