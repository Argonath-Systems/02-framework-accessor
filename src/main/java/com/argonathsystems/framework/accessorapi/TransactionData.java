package com.argonathsystems.framework.accessorapi;

import java.util.UUID;

public record TransactionData(
    UUID id,
    UUID guildId,
    UUID playerId,
    String memberName,
    long amount,
    String type,
    String reason,
    long timestamp
) {}