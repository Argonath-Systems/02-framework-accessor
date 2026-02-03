package com.argonathsystems.framework.accessorapi;

import java.util.List;
import java.util.UUID;

/**
 * Extended command accessor for E2E testing.
 * Provides methods to execute commands as players and capture their results.
 */
public interface CommandTestAccessor extends CommandAccessor {
    
    /**
     * Executes a command as a specific player and captures the result with full details.
     * 
     * <p>This is the test variant that returns a rich result object.
     * For simple execution, use {@link CommandAccessor#executeAsPlayer(UUID, String)}.</p>
     * 
     * @param playerId The player to execute as
     * @param command The command to execute (without leading /)
     * @return The command result with full execution details
     */
    CommandResult executeAsPlayerWithCapture(UUID playerId, String command);
    
    /**
     * Executes a command as console and captures the result.
     * 
     * @param command The command to execute
     * @return The command result
     */
    CommandResult executeAsConsole(String command);
    
    /**
     * Gets the command output for a player.
     * 
     * @param playerId The player ID
     * @return List of output messages
     */
    List<String> getCommandOutput(UUID playerId);
    
    /**
     * Gets the last N command output messages for a player.
     * 
     * @param playerId The player ID
     * @param lastN Number of recent messages to retrieve
     * @return List of output messages
     */
    List<String> getCommandOutput(UUID playerId, int lastN);
    
    /**
     * Clears the command output for a player.
     * 
     * @param playerId The player ID
     */
    void clearCommandOutput(UUID playerId);
    
    /**
     * Gets all commands executed during testing.
     * 
     * @return List of executed commands
     */
    List<CapturedCommand> getCapturedCommands();
    
    /**
     * Clears the captured command history.
     */
    void clearCapturedCommands();
    
    /**
     * Represents the result of a command execution.
     */
    record CommandResult(
        boolean success,
        String output,
        List<String> messages,
        long executionTimeMs
    ) {
        
        /**
         * Creates a successful result.
         */
        public static CommandResult success(String output, long executionTimeMs) {
            return new CommandResult(true, output, List.of(output), executionTimeMs);
        }
        
        /**
         * Creates a failed result.
         */
        public static CommandResult failure(String error, long executionTimeMs) {
            return new CommandResult(false, error, List.of(error), executionTimeMs);
        }
    }
    
    /**
     * Represents a captured command during testing.
     */
    record CapturedCommand(
        String command,
        UUID executorId,
        boolean isConsole,
        CommandResult result,
        long timestamp
    ) {
        
        /**
         * Creates a captured command with current timestamp.
         */
        public static CapturedCommand now(String command, UUID executorId, boolean isConsole, CommandResult result) {
            return new CapturedCommand(command, executorId, isConsole, result, System.currentTimeMillis());
        }
    }
}
