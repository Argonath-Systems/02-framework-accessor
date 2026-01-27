package com.argonathsystems.framework.accessorapi.data;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Type-safe sealed interface for data values.
 * Replaces generic Object types with compile-time type safety.
 * 
 * <p>Use this instead of Object for storage, metadata, and configuration values.
 * 
 * @author Argonath Systems Team
 * @version 2.0.0
 * @since 2.0.0
 */
public sealed interface DataValue permits 
    DataValue.StringValue, 
    DataValue.IntValue, 
    DataValue.LongValue,
    DataValue.DoubleValue,
    DataValue.BoolValue,
    DataValue.ListValue,
    DataValue.MapValue {
    
    /**
     * String data value.
     */
    record StringValue(String value) implements DataValue {}
    
    /**
     * Integer data value.
     */
    record IntValue(int value) implements DataValue {}
    
    /**
     * Long data value.
     */
    record LongValue(long value) implements DataValue {}
    
    /**
     * Double data value.
     */
    record DoubleValue(double value) implements DataValue {}
    
    /**
     * Boolean data value.
     */
    record BoolValue(boolean value) implements DataValue {}
    
    /**
     * List data value.
     */
    record ListValue(List<DataValue> value) implements DataValue {}
    
    /**
     * Map data value.
     */
    record MapValue(Map<String, DataValue> value) implements DataValue {}
    
    // Factory methods
    
    /**
     * Create a string value.
     */
    static DataValue of(String value) { 
        return new StringValue(value); 
    }
    
    /**
     * Create an integer value.
     */
    static DataValue of(int value) { 
        return new IntValue(value); 
    }
    
    /**
     * Create a long value.
     */
    static DataValue of(long value) { 
        return new LongValue(value); 
    }
    
    /**
     * Create a double value.
     */
    static DataValue of(double value) { 
        return new DoubleValue(value); 
    }
    
    /**
     * Create a boolean value.
     */
    static DataValue of(boolean value) { 
        return new BoolValue(value); 
    }
    
    /**
     * Create a list value.
     */
    static DataValue of(List<DataValue> value) { 
        return new ListValue(value); 
    }
    
    /**
     * Create a map value.
     */
    static DataValue of(Map<String, DataValue> value) { 
        return new MapValue(value); 
    }
    
    // Type-safe getters
    
    /**
     * Get as string if this is a StringValue.
     */
    default Optional<String> asString() {
        return this instanceof StringValue s ? Optional.of(s.value()) : Optional.empty();
    }
    
    /**
     * Get as int if this is an IntValue.
     */
    default Optional<Integer> asInt() {
        return this instanceof IntValue i ? Optional.of(i.value()) : Optional.empty();
    }
    
    /**
     * Get as long if this is a LongValue.
     */
    default Optional<Long> asLong() {
        return this instanceof LongValue l ? Optional.of(l.value()) : Optional.empty();
    }
    
    /**
     * Get as double if this is a DoubleValue.
     */
    default Optional<Double> asDouble() {
        return this instanceof DoubleValue d ? Optional.of(d.value()) : Optional.empty();
    }
    
    /**
     * Get as boolean if this is a BoolValue.
     */
    default Optional<Boolean> asBool() {
        return this instanceof BoolValue b ? Optional.of(b.value()) : Optional.empty();
    }
    
    /**
     * Get as list if this is a ListValue.
     */
    default Optional<List<DataValue>> asList() {
        return this instanceof ListValue l ? Optional.of(l.value()) : Optional.empty();
    }
    
    /**
     * Get as map if this is a MapValue.
     */
    default Optional<Map<String, DataValue>> asMap() {
        return this instanceof MapValue m ? Optional.of(m.value()) : Optional.empty();
    }
    
    /**
     * Get string value or default.
     */
    default String asStringOr(String defaultValue) {
        return asString().orElse(defaultValue);
    }
    
    /**
     * Get int value or default.
     */
    default int asIntOr(int defaultValue) {
        return asInt().orElse(defaultValue);
    }
    
    /**
     * Get long value or default.
     */
    default long asLongOr(long defaultValue) {
        return asLong().orElse(defaultValue);
    }
    
    /**
     * Get double value or default.
     */
    default double asDoubleOr(double defaultValue) {
        return asDouble().orElse(defaultValue);
    }
    
    /**
     * Get boolean value or default.
     */
    default boolean asBoolOr(boolean defaultValue) {
        return asBool().orElse(defaultValue);
    }
}
