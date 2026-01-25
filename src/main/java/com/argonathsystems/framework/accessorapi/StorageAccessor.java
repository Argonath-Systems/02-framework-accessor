package com.argonathsystems.framework.accessorapi;

import java.util.Optional;
import java.util.Set;

/**
 * Accessor for persistent storage operations.
 * Allows mods to save/load data without worrying about file I/O or databases.
 */
public interface StorageAccessor {
    
    /**
     * Save a string value.
     */
    void setString(String namespace, String key, String value);
    
    /**
     * Get a string value.
     */
    Optional<String> getString(String namespace, String key);
    
    /**
     * Save an integer value.
     */
    void setInt(String namespace, String key, int value);
    
    /**
     * Get an integer value.
     */
    Optional<Integer> getInt(String namespace, String key);
    
    /**
     * Remove a value.
     */
    void remove(String namespace, String key);
    
    /**
     * Check if a key exists.
     */
    boolean has(String namespace, String key);
    
    /**
     * Get all keys for a namespace.
     */
    Set<String> getKeys(String namespace);
}
