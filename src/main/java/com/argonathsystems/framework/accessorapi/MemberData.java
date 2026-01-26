package com.argonathsystems.framework.accessorapi;

import java.util.UUID;

public record MemberData(
    UUID guildId,
    UUID playerId,
    GuildRank rank,
    long joinedAt,
    long lastActiveAt,
    String playerName,
    boolean isOnline,
    int level,
    long contribution
) {
    public int rankLevel() {
        return rank.getLevel();
    }
    
    public String rankName() {
        return rank.name();
    }
}
