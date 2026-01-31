package com.argonathsystems.framework.accessorapi.dto;

/**
 * World generation types.
 * 
 * <p>Defines the available world generation modes for new worlds.
 * Each type maps to a specific Hytale WorldGenProvider.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.2.0
 */
public enum WorldType {
    /**
     * Default procedural world generation with biomes.
     */
    NORMAL("normal", "Default procedural generation with biomes"),
    
    /**
     * Superflat world with configurable layers.
     * Maps to FlatWorldGenProvider in Hytale.
     */
    FLAT("flat", "Superflat world with configurable layers"),
    
    /**
     * Empty void world, useful for building or schematic paste.
     * Maps to VoidWorldGenProvider in Hytale.
     */
    VOID("void", "Empty void world"),
    
    /**
     * Nether-style generation (if available).
     */
    NETHER("nether", "Nether-style generation"),
    
    /**
     * End-style generation (if available).
     */
    END("end", "End-style generation"),
    
    /**
     * Custom generator configuration via JSON.
     */
    CUSTOM("custom", "Custom generator configuration");

    private final String id;
    private final String description;

    WorldType(String id, String description) {
        this.id = id;
        this.description = description;
    }

    /**
     * Get the type identifier.
     * 
     * @return Type ID string
     */
    public String getId() {
        return id;
    }

    /**
     * Get human-readable description.
     * 
     * @return Description text
     */
    public String getDescription() {
        return description;
    }

    /**
     * Parse a world type from string.
     * 
     * @param value String value (case-insensitive)
     * @return Matching WorldType or NORMAL if not found
     */
    public static WorldType fromString(String value) {
        if (value == null) return NORMAL;
        
        for (WorldType type : values()) {
            if (type.id.equalsIgnoreCase(value) || type.name().equalsIgnoreCase(value)) {
                return type;
            }
        }
        return NORMAL;
    }
}
