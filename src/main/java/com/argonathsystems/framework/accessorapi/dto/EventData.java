package com.argonathsystems.framework.accessorapi.dto;

import com.argonathsystems.framework.accessorapi.data.DataValue;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;

/**
 * Platform-agnostic event data wrapper.
 * 
 * @param eventName Name of the event
 * @param timestamp When the event occurred
 * @param source Source of the event (player ID, entity ID, etc.)
 * @param cancelled Whether the event is cancelled
 * @param data Additional event data (type-safe)
 * 
 * @version 2.0.0 - Changed data from Map<String, Object> to Map<String, DataValue>
 */
public record EventData(
    String eventName,
    Instant timestamp,
    String source,
    boolean cancelled,
    Map<String, DataValue> data
) {
    public EventData(String eventName, String source, Map<String, DataValue> data) {
        this(eventName, Instant.now(), source, false, data);
    }
    
    public EventData withCancelled(boolean cancelled) {
        return new EventData(eventName, timestamp, source, cancelled, data);
    }
    
    /**
     * Get string data value.
     */
    public Optional<String> getString(String key) {
        DataValue v = data.get(key);
        return v != null ? v.asString() : Optional.empty();
    }
    
    /**
     * Get integer data value.
     */
    public Optional<Integer> getInt(String key) {
        DataValue v = data.get(key);
        return v != null ? v.asInt() : Optional.empty();
    }
    
    /**
     * Get boolean data value.
     */
    public Optional<Boolean> getBool(String key) {
        DataValue v = data.get(key);
        return v != null ? v.asBool() : Optional.empty();
    }
    
    /**
     * Get double data value.
     */
    public Optional<Double> getDouble(String key) {
        DataValue v = data.get(key);
        return v != null ? v.asDouble() : Optional.empty();
    }
}
