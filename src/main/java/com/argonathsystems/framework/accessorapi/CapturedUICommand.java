package com.argonathsystems.framework.accessorapi;

/**
 * Represents a captured UI command during E2E testing.
 * Used for validating that the correct UI actions were performed.
 */
public record CapturedUICommand(
    String action,
    String targetElementId,
    String value,
    long timestamp
) {
    
    /**
     * Creates a captured command with current timestamp.
     */
    public static CapturedUICommand now(String action, String targetElementId, String value) {
        return new CapturedUICommand(action, targetElementId, value, System.currentTimeMillis());
    }
}
