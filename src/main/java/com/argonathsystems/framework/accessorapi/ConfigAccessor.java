package com.argonathsystems.framework.accessorapi;

import java.util.Map;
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
    
    /**
     * Load a YAML file as a raw Map structure.
     * 
     * <p>This is useful for loading localization files or other
     * flexible configuration that doesn't map to a specific type.
     * 
     * @param path The path to the YAML file
     * @return The YAML content as a Map, or empty if not found
     */
    default Optional<Map<String, Object>> loadYamlOptional(String path) {
        @SuppressWarnings("unchecked")
        Optional<Map<String, Object>> result = (Optional<Map<String, Object>>) (Optional<?>) load(path, Map.class);
        return result;
    }
}
