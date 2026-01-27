package com.argonathsystems.framework.accessorapi.ui;

/**
 * Marker interface for UI context objects.
 * 
 * <p>All UI contexts passed to {@link com.argonathsystems.framework.accessorapi.UIAccessor#openUI}
 * must implement this interface.
 * 
 * <p>This replaces the generic Object type to provide compile-time type safety.
 * 
 * <h2>Example</h2>
 * <pre>{@code
 * public record GuildUIContext(
 *     UUID guildId,
 *     String initialTab
 * ) implements UIContext {}
 * 
 * uiAccessor.openUI(playerId, "guild-ui", new GuildUIContext(guildId, "roster"));
 * }</pre>
 * 
 * @author Argonath Systems Team
 * @version 2.0.0
 * @since 2.0.0
 */
public interface UIContext {
    // Marker interface - no methods required
}
