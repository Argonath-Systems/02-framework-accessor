package com.argonathsystems.framework.accessorapi.ui;

import java.util.UUID;
import java.util.function.BiConsumer;

/**
 * Represents an event binding for a UI element.
 * 
 * <p>This is a platform-agnostic representation of UI event handlers that can be
 * translated to HyUI's CustomUIEventBindingType in the adapter layer.
 * 
 * <h2>Usage Example</h2>
 * <pre>{@code
 * UIEventBinding.on("btn-confirm", UIEventType.CLICK, (playerId, ctx) -> {
 *     // Handle button click
 * });
 * }</pre>
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.1.0
 */
public record UIEventBinding(
    String elementId,
    UIEventType eventType,
    BiConsumer<UUID, UIEventContext> handler
) {
    
    /**
     * Creates a new event binding for the specified element and event type.
     * 
     * @param elementId The ID of the UI element to bind to
     * @param eventType The type of event to listen for
     * @param handler The handler to invoke when the event occurs
     * @return A new UIEventBinding
     */
    public static UIEventBinding on(String elementId, UIEventType eventType, BiConsumer<UUID, UIEventContext> handler) {
        return new UIEventBinding(elementId, eventType, handler);
    }
    
    /**
     * Creates a click (Activating) event binding.
     * 
     * @param elementId The ID of the UI element
     * @param handler The handler to invoke
     * @return A new UIEventBinding for click events
     */
    public static UIEventBinding onClick(String elementId, BiConsumer<UUID, UIEventContext> handler) {
        return new UIEventBinding(elementId, UIEventType.CLICK, handler);
    }
    
    /**
     * Creates a value changed event binding.
     * 
     * @param elementId The ID of the UI element
     * @param handler The handler to invoke
     * @return A new UIEventBinding for value change events
     */
    public static UIEventBinding onValueChanged(String elementId, BiConsumer<UUID, UIEventContext> handler) {
        return new UIEventBinding(elementId, UIEventType.VALUE_CHANGED, handler);
    }
    
    /**
     * UI event types supported by the accessor API.
     */
    public enum UIEventType {
        /** Button click / element activation */
        CLICK,
        /** Value changed (input, dropdown, slider) */
        VALUE_CHANGED,
        /** Focus gained */
        FOCUS_GAINED,
        /** Focus lost */
        FOCUS_LOST,
        /** Selection changed */
        SELECTION_CHANGED,
        /** Hover started */
        HOVER_ENTER,
        /** Hover ended */
        HOVER_EXIT
    }
    
    /**
     * Context provided to event handlers.
     */
    public interface UIEventContext {
        /**
         * Gets the value of a UI element by ID.
         * 
         * @param elementId The ID of the element
         * @return The current value, or null if not found
         */
        String getValue(String elementId);
        
        /**
         * Gets the value of a UI element by ID, cast to the specified type.
         * 
         * @param elementId The ID of the element
         * @param type The expected type
         * @param <T> The type parameter
         * @return The current value, or null if not found or type mismatch
         */
        <T> T getValue(String elementId, Class<T> type);
        
        /**
         * Closes the current UI.
         */
        void closeUI();
        
        /**
         * Updates an element in the current UI.
         * 
         * @param elementId The ID of the element to update
         * @param data The update data
         */
        void updateElement(String elementId, UIUpdateData data);
    }
}
