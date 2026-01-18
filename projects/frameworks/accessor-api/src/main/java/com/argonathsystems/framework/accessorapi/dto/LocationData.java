package com.argonathsystems.framework.accessorapi.dto;

/**
 * Platform-agnostic location data.
 * 
 * @param world World/dimension name
 * @param x X coordinate
 * @param y Y coordinate
 * @param z Z coordinate
 * @param yaw Horizontal rotation (0-360)
 * @param pitch Vertical rotation (-90 to 90)
 */
public record LocationData(
    String world,
    double x,
    double y,
    double z,
    float yaw,
    float pitch
) {
    /**
     * Create a location with default rotation.
     * 
     * @param world World name
     * @param x X coordinate
     * @param y Y coordinate
     * @param z Z coordinate
     */
    public LocationData(String world, double x, double y, double z) {
        this(world, x, y, z, 0f, 0f);
    }

    /**
     * Get the distance to another location.
     * 
     * @param other Other location
     * @return Distance, or -1 if in different worlds
     */
    public double distance(LocationData other) {
        if (!world.equals(other.world)) {
            return -1;
        }
        double dx = x - other.x;
        double dy = y - other.y;
        double dz = z - other.z;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    /**
     * Get the horizontal distance to another location (ignoring Y).
     * 
     * @param other Other location
     * @return Horizontal distance, or -1 if in different worlds
     */
    public double distanceHorizontal(LocationData other) {
        if (!world.equals(other.world)) {
            return -1;
        }
        double dx = x - other.x;
        double dz = z - other.z;
        return Math.sqrt(dx * dx + dz * dz);
    }

    /**
     * Create a new location offset from this one.
     * 
     * @param dx X offset
     * @param dy Y offset
     * @param dz Z offset
     * @return New location
     */
    public LocationData add(double dx, double dy, double dz) {
        return new LocationData(world, x + dx, y + dy, z + dz, yaw, pitch);
    }

    /**
     * Get block coordinates.
     * 
     * @return Location with integer coordinates
     */
    public LocationData toBlock() {
        return new LocationData(world, 
            Math.floor(x), 
            Math.floor(y), 
            Math.floor(z), 
            yaw, 
            pitch);
    }
}
