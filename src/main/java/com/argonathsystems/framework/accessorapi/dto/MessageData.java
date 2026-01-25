package com.argonathsystems.framework.accessorapi.dto;

/**
 * Platform-agnostic message data.
 * 
 * @param text Raw text content
 * @param color Color code/name
 * @param bold Bold style
 * @param italic Italic style
 */
public record MessageData(
    String text,
    String color,
    boolean bold,
    boolean italic
) {
    public static MessageData of(String text) {
        return new MessageData(text, null, false, false);
    }
    
    public static MessageData error(String text) {
        return new MessageData(text, "red", false, false);
    }
    
    public static MessageData success(String text) {
        return new MessageData(text, "green", false, false);
    }
}
