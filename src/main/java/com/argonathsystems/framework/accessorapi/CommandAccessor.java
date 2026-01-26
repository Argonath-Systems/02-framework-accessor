package com.argonathsystems.framework.accessorapi;

/**
 * Accessor for registering commands.
 */
public interface CommandAccessor {
    
    /**
     * Interface for command execution logic.
     */
    interface CommandExecutor {
        /**
         * Execute the command.
         * @param sender The sender of the command.
         * @param args The command arguments.
         * @return true if successful, false otherwise.
         */
        boolean execute(Object sender, String[] args);
    }

    /**
     * Register a command handler.
     * @param command The command name.
     * @param executor The logic to execute.
     */
    void register(String command, CommandExecutor executor);
    
    /**
     * Register a platform-specific command object.
     * @param command Platform command object
     */
    void register(Object command); // Just NO, no "Object" usage. Full Strong typing.
}
