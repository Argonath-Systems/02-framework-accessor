package com.argonathsystems.framework.accessorapi;

public enum GuildRank {
    LEADER(1),
    CO_LEADER(2),
    OFFICER(3),
    VETERAN(4),
    MEMBER(5);

    private final int level;

    GuildRank(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }

    public boolean isHigherThan(GuildRank other) {
        return this.level < other.level;
    }

    public boolean isLowerThan(GuildRank other) {
        return this.level > other.level;
    }

    public boolean isAtLeast(GuildRank other) {
        return this.level <= other.level;
    }

    public static GuildRank fromLevel(int level) {
        for (GuildRank rank : values()) {
            if (rank.level == level) return rank;
        }
        return MEMBER; // Default fallback
    }
}
