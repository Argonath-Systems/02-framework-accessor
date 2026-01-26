package com.argonathsystems.framework.accessorapi;

import java.util.UUID;

public record GuildData(
    UUID id, 
    String name, 
    String tag, 
    UUID founderId, 
    String motd, 
    long createdAt,
    int level,
    String description,
    String recruitmentStatus,
    String emblemShape,
    String emblemIcon,
    String emblemPrimaryColor,
    String emblemSecondaryColor
) {}
