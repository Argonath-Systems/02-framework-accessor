package com.argonathsystems.framework.accessorapi.dto;

import java.time.Instant;
import java.util.Map;

/**
 * Platform-agnostic event data wrapper.
 * 
 * @param eventName Name of the event
 * @param timestamp When the event occurred
 * @param source Source of the event (player ID, entity ID, etc.)
 * @param cancelled Whether the event is cancelled
 * @param data Additional event data
 */
public record EventData(
    String eventName,
    Instant timestamp,
    String source,
    boolean cancelled,
    Map<String, Object> data
) {
    public EventData(String eventName, String source, Map<String, Object> data) {
        this(eventName, Instant.now(), source, false, data);
    }
    
    public EventData withCancelled(boolean cancelled) {
        return new EventData(eventName, timestamp, source, cancelled, data);
    }
}
