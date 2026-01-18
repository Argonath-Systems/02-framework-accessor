package com.argonathsystems.framework.accessorapi;

/**
 * Accessor for registering commands.
 */
public interface CommandAccessor {
    
    interface CommandExecutor {
        boolean execute(Object sender, String[] args);
    }

    /**
     * Register a command handler.
     * @param command The command name.
     * @param executor The logic to execute.
     */
    void register(String command, CommandExecutor executor);
}
