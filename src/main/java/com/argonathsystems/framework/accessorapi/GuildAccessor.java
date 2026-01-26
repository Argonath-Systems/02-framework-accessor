package com.argonathsystems.framework.accessorapi;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface GuildAccessor {

    Optional<UUID> getPlayerGuildId(UUID playerId);

    boolean isNameTaken(String name);

    boolean isTagTaken(String tag);

    boolean createGuild(UUID guildId, String name, String tag, UUID founderId);

    void addMember(UUID guildId, UUID playerId, GuildRank rank);

    List<UUID> getMemberIds(UUID guildId);

    UUID createInvitation(UUID guildId, UUID inviterId, UUID inviteeId, long expiresAt);

    boolean acceptInvitation(UUID invitationId);

    Optional<MemberData> getMember(UUID guildId, UUID playerId);

    boolean removeMember(UUID guildId, UUID playerId);

    void setMemberRank(UUID guildId, UUID playerId, GuildRank newRank);

    boolean deleteGuild(UUID guildId);

    Optional<GuildData> getGuild(UUID guildId);

    // Bank operations
    long getBankBalance(UUID guildId, String currency);
    boolean deposit(UUID guildId, String currency, UUID playerId, long amount, String reason);
    boolean withdraw(UUID guildId, String currency, UUID playerId, long amount, String reason);
    List<TransactionData> getRecentTransactions(UUID guildId, String currency, int limit);

    // Territory operations
    List<String> getControlledZones(UUID guildId);
    boolean claimZone(UUID guildId, String zoneId);
    boolean releaseZone(UUID guildId, String zoneId);
    double getZoneInfluence(UUID guildId, String zoneId);
    void addInfluence(UUID guildId, String zoneId, double amount);

    // Rank management
    void createRank(UUID guildId, String name, int level, java.util.Set<String> permissions);
    void deleteRank(UUID guildId, UUID rankId);
    void updateRank(UUID guildId, UUID rankId, String name, int level, java.util.Set<String> permissions);
    Object getRank(UUID guildId, UUID rankId);
    List<Object> getRanks(UUID guildId);

    // Metadata
    void setGuildMotd(UUID guildId, String motd);
    void setGuildDescription(UUID guildId, String description);
    void setRecruitmentStatus(UUID guildId, String status);
    void setGuildEmblem(UUID guildId, String shape, String icon, String primaryColor, String secondaryColor);
}
