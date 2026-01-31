package com.argonathsystems.framework.accessorapi.dto;

/**
 * World lifecycle states.
 * 
 * <p>Represents the current operational state of a world in the server.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.2.0
 */
public enum WorldState {
    /**
     * World exists on disk but is not loaded into memory.
     */
    UNLOADED,
    
    /**
     * World is currently being loaded.
     */
    LOADING,
    
    /**
     * World is loaded and ready for players.
     */
    READY,
    
    /**
     * World is loaded and has active players.
     */
    ACTIVE,
    
    /**
     * World is currently saving data.
     */
    SAVING,
    
    /**
     * World is being unloaded from memory.
     */
    UNLOADING,
    
    /**
     * World is in an error state.
     */
    ERROR;

    /**
     * Check if this state represents a loaded world.
     * 
     * @return true if world is accessible
     */
    public boolean isLoaded() {
        return this == READY || this == ACTIVE || this == SAVING;
    }

    /**
     * Check if this state allows new players to join.
     * 
     * @return true if players can enter
     */
    public boolean canJoin() {
        return this == READY || this == ACTIVE;
    }

    /**
     * Check if this state is transitional.
     * 
     * @return true if world is transitioning between states
     */
    public boolean isTransitioning() {
        return this == LOADING || this == UNLOADING || this == SAVING;
    }
}
