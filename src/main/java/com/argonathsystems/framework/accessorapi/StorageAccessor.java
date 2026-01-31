package com.argonathsystems.framework.accessorapi;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

/**
 * Accessor for persistent storage operations.
 * 
 * <p>Allows mods to save/load data without worrying about file I/O or databases.
 * Supports both primitive values and complex objects via serialization.
 * 
 * @author Argonath Systems Team
 * @version 2.0.0
 */
public interface StorageAccessor {
    
    // ============================================================
    // Primitive Storage (Legacy API)
    // ============================================================
    
    /**
     * Save a string value.
     * 
     * @param namespace The namespace (mod ID or feature ID)
     * @param key The key
     * @param value The value
     */
    void setString(String namespace, String key, String value);
    
    /**
     * Get a string value.
     * 
     * @param namespace The namespace
     * @param key The key
     * @return The value, or empty if not found
     */
    Optional<String> getString(String namespace, String key);
    
    /**
     * Save an integer value.
     * 
     * @param namespace The namespace
     * @param key The key
     * @param value The value
     */
    void setInt(String namespace, String key, int value);
    
    /**
     * Get an integer value.
     * 
     * @param namespace The namespace
     * @param key The key
     * @return The value, or empty if not found
     */
    Optional<Integer> getInt(String namespace, String key);
    
    /**
     * Save a long value.
     * 
     * @param namespace The namespace
     * @param key The key
     * @param value The value
     */
    void setLong(String namespace, String key, long value);
    
    /**
     * Get a long value.
     * 
     * @param namespace The namespace
     * @param key The key
     * @return The value, or empty if not found
     */
    Optional<Long> getLong(String namespace, String key);
    
    /**
     * Remove a value.
     * 
     * @param namespace The namespace
     * @param key The key
     */
    void remove(String namespace, String key);
    
    /**
     * Check if a key exists.
     * 
     * @param namespace The namespace
     * @param key The key
     * @return true if the key exists
     */
    boolean has(String namespace, String key);
    
    /**
     * Get all keys for a namespace.
     * 
     * @param namespace The namespace
     * @return Set of keys
     */
    Set<String> getKeys(String namespace);
    
    // ============================================================
    // Object Storage API (for complex objects)
    // ============================================================
    
    /**
     * Save an object asynchronously.
     * 
     * <p>The object will be serialized and stored persistently.
     * The serialization format is implementation-dependent (JSON, binary, etc.).
     * 
     * @param namespace The namespace (mod ID or feature ID)
     * @param key The unique key for this object
     * @param value The object to save (must be serializable)
     * @param serializer Function to serialize the object to a string
     * @param <T> The object type
     * @return CompletableFuture that completes when save is done
     */
    <T> CompletableFuture<Void> saveAsync(String namespace, String key, T value, Function<T, String> serializer);
    
    /**
     * Load an object asynchronously.
     * 
     * @param namespace The namespace
     * @param key The key
     * @param deserializer Function to deserialize from string
     * @param <T> The object type
     * @return CompletableFuture containing the object, or empty if not found
     */
    <T> CompletableFuture<Optional<T>> loadAsync(String namespace, String key, Function<String, T> deserializer);
    
    /**
     * Delete an object asynchronously.
     * 
     * @param namespace The namespace
     * @param key The key
     * @return CompletableFuture that completes when delete is done, returning true if deleted
     */
    CompletableFuture<Boolean> deleteAsync(String namespace, String key);
    
    /**
     * Check if an object exists asynchronously.
     * 
     * @param namespace The namespace
     * @param key The key
     * @return CompletableFuture containing true if exists
     */
    CompletableFuture<Boolean> existsAsync(String namespace, String key);
    
    /**
     * Find all keys matching a pattern asynchronously.
     * 
     * @param namespace The namespace
     * @param keyPrefix Key prefix to match
     * @return CompletableFuture containing list of matching keys
     */
    CompletableFuture<List<String>> findKeysAsync(String namespace, String keyPrefix);
    
    // ============================================================
    // Synchronous Object Storage (blocking)
    // ============================================================
    
    /**
     * Save an object synchronously (blocking).
     * 
     * @param namespace The namespace
     * @param key The key
     * @param value The object
     * @param serializer Serialization function
     * @param <T> The object type
     */
    default <T> void save(String namespace, String key, T value, Function<T, String> serializer) {
        saveAsync(namespace, key, value, serializer).join();
    }
    
    /**
     * Load an object synchronously (blocking).
     * 
     * @param namespace The namespace
     * @param key The key
     * @param deserializer Deserialization function
     * @param <T> The object type
     * @return The object, or empty if not found
     */
    default <T> Optional<T> load(String namespace, String key, Function<String, T> deserializer) {
        return loadAsync(namespace, key, deserializer).join();
    }
    
    /**
     * Delete an object synchronously (blocking).
     * 
     * @param namespace The namespace
     * @param key The key
     * @return true if deleted
     */
    default boolean delete(String namespace, String key) {
        return deleteAsync(namespace, key).join();
    }
}
