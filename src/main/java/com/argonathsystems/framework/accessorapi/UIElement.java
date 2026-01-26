package com.argonathsystems.framework.accessorapi;

import java.util.Map;

/**
 * Represents a UI element for testing purposes.
 * Contains metadata about the element's state, properties, and location.
 */
public record UIElement(
    String id,
    String type,
    boolean visible,
    boolean enabled,
    Object value,
    Map<String, Object> properties,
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
    public static UIElement withValue(String id, String type, Object value) {
        return new UIElement(id, type, true, true, value, Map.of(), 0, 0, 0, 0);
    }
}
