package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.dto.LocationData;

import java.util.UUID;

/**
 * Accessor for playing sounds.
 */
public interface SoundAccessor {
    
    /**
     * Play a sound at a location for everyone.
     */
    void playSound(String soundId, LocationData location, float volume, float pitch);
    
    /**
     * Play a sound only to a specific player.
     */
    void playSoundTo(UUID playerId, String soundId, float volume, float pitch);
    
    /**
     * Stop a sound (if supported).
     */
    void stopSound(UUID playerId, String soundId);
}
