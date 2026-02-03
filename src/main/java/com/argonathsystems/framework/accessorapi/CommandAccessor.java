package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.command.CommandSender;

import java.util.UUID;

/**
 * Accessor for registering and executing commands.
 * 
 * @version 2.1.0 - Added executeAsPlayer for player-context command execution
 */
public interface CommandAccessor {
    
    /**
     * Interface for command execution logic.
     */
    interface CommandExecutor {
        /**
         * Execute the command.
         * @param sender The sender of the command (player or console).
         * @param args The command arguments.
         * @return true if successful, false otherwise.
         */
        boolean execute(CommandSender sender, String[] args);
    }

    /**
     * Register a command handler.
     * @param command The command name.
     * @param executor The logic to execute.
     */
    void register(String command, CommandExecutor executor);
    
    /**
     * Execute a command as a player.
     * 
     * <p>This method executes a command string as if the specified player
     * had typed it. Used by action systems (hotbar, menus) that need to
     * trigger command-based actions on behalf of players.</p>
     * 
     * <p>The command string should NOT include the leading slash.</p>
     * 
     * @param playerId The player to execute the command as
     * @param command The command to execute (without leading slash)
     * @return true if the command was dispatched successfully
     * @since 2.1.0
     */
    default boolean executeAsPlayer(UUID playerId, String command) {
        // Default implementation returns false - adapters should override
        return false;
    }
}
