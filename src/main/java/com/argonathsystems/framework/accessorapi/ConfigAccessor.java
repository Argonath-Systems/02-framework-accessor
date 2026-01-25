package com.argonathsystems.framework.accessorapi;

import java.util.Optional;

/**
 * Accessor for loading/saving configuration files.
 */
public interface ConfigAccessor {
    /**
     * Load a configuration object.
     * @param <T> The type of the config object.
     * @param name Config identifier/filename.
     * @param type Class to map to.
     * @return The config object if found.
     */
    <T> Optional<T> load(String name, Class<T> type);

    /**
     * Save a configuration object.
     * @param <T> The type of the config object.
     * @param name Config identifier/filename.
     * @param config The object to save.
     */
    <T> void save(String name, T config);
}
