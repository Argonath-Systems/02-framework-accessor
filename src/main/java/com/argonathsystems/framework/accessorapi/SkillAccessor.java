package com.argonathsystems.framework.accessorapi;

import java.util.UUID;

/**
 * Accessor for player skill/ability operations.
 * Used for testing skill progression features.
 */
public interface SkillAccessor {
    
    /**
     * Gets a player's skill level.
     * 
     * @param playerId The player UUID
     * @param skillId The skill identifier
     * @return The skill level
     */
    int getSkillLevel(UUID playerId, String skillId);
    
    /**
     * Sets a player's skill level.
     * 
     * @param playerId The player UUID
     * @param skillId The skill identifier
     * @param level The skill level
     */
    void setSkillLevel(UUID playerId, String skillId, int level);
    
    /**
     * Grants skill experience to a player.
     * 
     * @param playerId The player UUID
     * @param skillId The skill identifier
     * @param experience The experience amount
     */
    void grantSkillExperience(UUID playerId, String skillId, int experience);
}
