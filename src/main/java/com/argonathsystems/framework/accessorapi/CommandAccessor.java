package com.argonathsystems.framework.accessorapi;

import com.argonathsystems.framework.accessorapi.command.CommandSender;

/**
 * Accessor for registering commands.
 * 
 * @version 2.0.0 - Removed Object parameter methods, added type-safe CommandSender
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
}
