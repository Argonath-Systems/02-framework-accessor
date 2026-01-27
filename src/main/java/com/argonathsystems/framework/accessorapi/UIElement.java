package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.data.DataValue;

import java.util.Map;
import java.util.Optional;

/**
 * Represents a UI element for testing purposes.
 * Contains metadata about the element's state, properties, and location.
 * 
 * @version 2.0.0 - Changed value and properties to use DataValue
 */
public record UIElement(
    String id,
    String type,
    boolean visible,
    boolean enabled,
    DataValue value,
    Map<String, DataValue> properties,
    int x,
    int y,
    int width,
    int height
) {
    
    /**
     * Creates a basic UI element with minimal information.
     */
    public static UIElement simple(String id, String type, boolean visible) {
        return new UIElement(id, type, visible, true, null, Map.of(), 0, 0, 0, 0);
    }
    
    /**
     * Creates a UI element with value.
     */
    public static UIElement withValue(String id, String type, DataValue value) {
        return new UIElement(id, type, true, true, value, Map.of(), 0, 0, 0, 0);
    }
    
    /**
     * Get string value.
     */
    public Optional<String> getStringValue() {
        return value != null ? value.asString() : Optional.empty();
    }
    
    /**
     * Get int value.
     */
    public Optional<Integer> getIntValue() {
        return value != null ? value.asInt() : Optional.empty();
    }
    
    /**
     * Get boolean value.
     */
    public Optional<Boolean> getBoolValue() {
        return value != null ? value.asBool() : Optional.empty();
    }
    
    /**
     * Get string property.
     */
    public Optional<String> getProperty(String key) {
        DataValue prop = properties.get(key);
        return prop != null ? prop.asString() : Optional.empty();
    }
    
    /**
     * Get int property.
     */
    public Optional<Integer> getIntProperty(String key) {
        DataValue prop = properties.get(key);
        return prop != null ? prop.asInt() : Optional.empty();
    }
    
    /**
     * Get boolean property.
     */
    public Optional<Boolean> getBoolProperty(String key) {
        DataValue prop = properties.get(key);
        return prop != null ? prop.asBool() : Optional.empty();
    }
}
