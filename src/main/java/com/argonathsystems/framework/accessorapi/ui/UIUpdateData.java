package com.argonathsystems.framework.accessorapi.ui;

import java.util.List;
import java.util.Map;

/**
 * Type-safe sealed interface for UI update data.
 * 
 * <p>Replaces generic Object type in {@link com.argonathsystems.framework.accessorapi.UIAccessor#sendUIUpdate}.
 * 
 * @author Argonath Systems Team
 * @version 2.0.0
 * @since 2.0.0
 */
public sealed interface UIUpdateData permits 
    UIUpdateData.Visibility,
    UIUpdateData.Text,
    UIUpdateData.Value,
    UIUpdateData.Progress,
    UIUpdateData.ListData,
    UIUpdateData.MapData,
    UIUpdateData.HtmlContent {
    
    /**
     * Update element visibility and enabled state.
     */
    record Visibility(boolean visible, boolean enabled) implements UIUpdateData {}
    
    /**
     * Update text content.
     */
    record Text(String value) implements UIUpdateData {}
    
    /**
     * Update generic value (for inputs, etc).
     */
    record Value(String value) implements UIUpdateData {}
    
    /**
     * Update progress bar.
     */
    record Progress(int current, int max) implements UIUpdateData {}
    
    /**
     * Update list data.
     */
    record ListData(List<Map<String, String>> items) implements UIUpdateData {}
    
    /**
     * Update with arbitrary map data (for complex updates).
     */
    record MapData(Map<String, Object> data) implements UIUpdateData {}
    
    /**
     * Update element innerHTML content (for dynamic HTML replacement).
     */
    record HtmlContent(String html) implements UIUpdateData {}
    
    // Factory methods
    
    static UIUpdateData visible(boolean visible) {
        return new Visibility(visible, true);
    }
    
    static UIUpdateData visibility(boolean visible, boolean enabled) {
        return new Visibility(visible, enabled);
    }
    
    static UIUpdateData text(String text) {
        return new Text(text);
    }
    
    static UIUpdateData value(String value) {
        return new Value(value);
    }
    
    static UIUpdateData progress(int current, int max) {
        return new Progress(current, max);
    }
    
    static UIUpdateData list(List<Map<String, String>> items) {
        return new ListData(items);
    }
    
    static UIUpdateData map(Map<String, Object> data) {
        return new MapData(data);
    }
    
    static UIUpdateData html(String html) {
        return new HtmlContent(html);
    }
}
