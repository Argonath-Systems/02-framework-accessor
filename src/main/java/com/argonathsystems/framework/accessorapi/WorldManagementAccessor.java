package com.argonathsystems.framework.accessorapi;

import java.util.Optional;

/**
 * Accessor for managing world lifecycles (dynamic creation, unloading).
 * Separated from {@link WorldAccessor} to isolate heavy administrative operations.
 */
public interface WorldManagementAccessor {

    /**
     * Create a new world by copying a template.
     * Use "VOID" as template name to create an empty void world.
     *
     * @param newWorldName The name for the new world (must be unique).
     * @param templateName The name of the world/template to copy.
     * @return Optional containing the new WorldAccessor if successful, empty if failed.
     */
    Optional<WorldAccessor> createDynamicWorld(String newWorldName, String templateName);

    /**
     * Unload and delete a dynamic world.
     * WARNING: This is destructive and irreversible.
     *
     * @param worldName The name of the world to unload.
     * @return true if unloaded successfully or didn't exist, false if failed.
     */
    boolean unloadDynamicWorld(String worldName);

    /**
     * Check if a world is currently loaded.
     * 
     * @param worldName World name to check
     * @return true if loaded
     */
    boolean isWorldLoaded(String worldName);
}
