package com.argonathsystems.framework.accessorapi.dto;

import java.util.Objects;

/**
 * Result of a teleportation operation.
 * 
 * <p>Represents the outcome of teleporting a player, including success/failure
 * status and relevant details.
 * 
 * @param success Whether the teleportation succeeded
 * @param destination The final destination (null if failed)
 * @param message Human-readable message (error message if failed)
 * @param cancelled Whether the teleport was cancelled by an event
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since 2.2.0
 */
public record TeleportResult(
    boolean success,
    LocationData destination,
    String message,
    boolean cancelled
) {
    /**
     * Create a successful teleport result.
     * 
     * @param destination The destination location
     * @return Success result
     */
    public static TeleportResult success(LocationData destination) {
        return new TeleportResult(true, destination, "Teleported successfully", false);
    }

    /**
     * Create a successful teleport result with custom message.
     * 
     * @param destination The destination location
     * @param message Success message
     * @return Success result
     */
    public static TeleportResult success(LocationData destination, String message) {
        return new TeleportResult(true, destination, message, false);
    }

    /**
     * Create a failed teleport result.
     * 
     * @param reason The failure reason
     * @return Failure result
     */
    public static TeleportResult failure(String reason) {
        return new TeleportResult(false, null, reason, false);
    }

    /**
     * Create a cancelled teleport result.
     * 
     * @param reason The cancellation reason
     * @return Cancelled result
     */
    public static TeleportResult cancelled(String reason) {
        return new TeleportResult(false, null, reason, true);
    }

    /**
     * Create a result for player not found.
     * 
     * @return Player not found result
     */
    public static TeleportResult playerNotFound() {
        return failure("Player not found or offline");
    }

    /**
     * Create a result for world not found.
     * 
     * @param worldName The world that wasn't found
     * @return World not found result
     */
    public static TeleportResult worldNotFound(String worldName) {
        return failure("World not found: " + worldName);
    }

    /**
     * Create a result for world not loaded.
     * 
     * @param worldName The world that isn't loaded
     * @return World not loaded result
     */
    public static TeleportResult worldNotLoaded(String worldName) {
        return failure("World is not loaded: " + worldName);
    }

    /**
     * Create a result for access denied.
     * 
     * @return Access denied result
     */
    public static TeleportResult accessDenied() {
        return failure("You do not have permission to teleport there");
    }

    /**
     * Create a result for cooldown active.
     * 
     * @param remainingSeconds Seconds remaining
     * @return Cooldown result
     */
    public static TeleportResult cooldown(int remainingSeconds) {
        return failure("Please wait " + remainingSeconds + " seconds before teleporting again");
    }

    /**
     * Create a result for unsafe destination.
     * 
     * @return Unsafe destination result
     */
    public static TeleportResult unsafeDestination() {
        return failure("Destination is not safe");
    }

    /**
     * Check if this result indicates success.
     * 
     * @return true if teleport succeeded
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * Check if this result indicates failure.
     * 
     * @return true if teleport failed
     */
    public boolean isFailure() {
        return !success;
    }

    /**
     * Check if this result was cancelled by an event.
     * 
     * @return true if cancelled
     */
    public boolean isCancelled() {
        return cancelled;
    }

    /**
     * Get the destination world name if available.
     * 
     * @return World name or null
     */
    public String getWorldName() {
        return destination != null ? destination.world() : null;
    }
}
