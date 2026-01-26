package com.argonathsystems.framework.accessorapi;

import java.util.List;
import java.util.UUID;

/**
 * Accessor for social features (friends, parties, etc).
 * Used for testing multiplayer social features.
 */
public interface SocialAccessor {
    
    /**
     * Adds a friend relationship between players.
     * 
     * @param playerId The player UUID
     * @param friendId The friend's UUID
     */
    void addFriend(UUID playerId, UUID friendId);
    
    /**
     * Removes a friend relationship.
     * 
     * @param playerId The player UUID
     * @param friendId The friend's UUID
     */
    void removeFriend(UUID playerId, UUID friendId);
    
    /**
     * Gets a player's friend list.
     * 
     * @param playerId The player UUID
     * @return List of friend UUIDs
     */
    List<UUID> getFriends(UUID playerId);
    
    /**
     * Creates a party.
     * 
     * @param leaderId The party leader's UUID
     * @return The party UUID
     */
    UUID createParty(UUID leaderId);
    
    /**
     * Adds a player to a party.
     * 
     * @param partyId The party UUID
     * @param playerId The player UUID
     */
    void addToParty(UUID partyId, UUID playerId);
}
