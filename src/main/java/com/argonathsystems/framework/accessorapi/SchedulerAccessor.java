package com.argonathsystems.framework.accessorapi;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

/**
 * Accessor for task scheduling.
 * 
 * <p>Provides platform-agnostic task scheduling for delayed and repeating tasks.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 */
public interface SchedulerAccessor {

    /**
     * Run a task on the main thread.
     * 
     * @param task Task to run
     * @return Task handle
     */
    ScheduledTask runTask(Runnable task);

    /**
     * Run a task after a delay.
     * 
     * @param task Task to run
     * @param delay Delay before running
     * @param unit Time unit for delay
     * @return Task handle
     */
    ScheduledTask runTaskLater(Runnable task, long delay, TimeUnit unit);

    /**
     * Run a task after a delay.
     * 
     * @param task Task to run
     * @param delay Delay duration
     * @return Task handle
     */
    default ScheduledTask runTaskLater(Runnable task, Duration delay) {
        return runTaskLater(task, delay.toMillis(), TimeUnit.MILLISECONDS);
    }

    /**
     * Run a task repeatedly at a fixed rate.
     * 
     * @param task Task to run
     * @param initialDelay Delay before first run
     * @param period Time between runs
     * @param unit Time unit for delays
     * @return Task handle
     */
    ScheduledTask runTaskTimer(Runnable task, long initialDelay, long period, TimeUnit unit);

    /**
     * Run a task repeatedly at a fixed rate.
     * 
     * @param task Task to run
     * @param initialDelay Delay before first run
     * @param period Time between runs
     * @return Task handle
     */
    default ScheduledTask runTaskTimer(Runnable task, Duration initialDelay, Duration period) {
        return runTaskTimer(task, initialDelay.toMillis(), period.toMillis(), TimeUnit.MILLISECONDS);
    }

    /**
     * Run a task asynchronously (off the main thread).
     * 
     * @param task Task to run
     * @return Task handle
     */
    ScheduledTask runTaskAsync(Runnable task);

    /**
     * Run a task asynchronously after a delay.
     * 
     * @param task Task to run
     * @param delay Delay before running
     * @param unit Time unit for delay
     * @return Task handle
     */
    ScheduledTask runTaskLaterAsync(Runnable task, long delay, TimeUnit unit);

    /**
     * Run a task on the world thread for a specific player.
     * 
     * <p>This is required for operations that access player components or entity data,
     * as Hytale's ECS requires such operations to run on the world thread.
     * 
     * @param playerId The player's UUID to determine the world context
     * @param task Task to run on the world thread
     */
    void runOnWorldThread(java.util.UUID playerId, Runnable task);
    
    /**
     * Run a task on the world thread for a specific player after a delay.
     * 
     * <p>The delay is handled on a separate thread, then the task is submitted
     * to the world thread for execution.
     * 
     * @param playerId The player's UUID to determine the world context
     * @param task Task to run on the world thread
     * @param delay Delay before running
     * @param unit Time unit for delay
     */
    default void runOnWorldThreadLater(java.util.UUID playerId, Runnable task, long delay, TimeUnit unit) {
        runTaskLaterAsync(() -> runOnWorldThread(playerId, task), delay, unit);
    }

    /**
     * Cancel all scheduled tasks.
     */
    void cancelAll();

    /**
     * Handle for a scheduled task.
     */
    interface ScheduledTask {
        /**
         * Get the task ID.
         * 
         * @return Unique task identifier
         */
        int getTaskId();

        /**
         * Check if the task is cancelled.
         * 
         * @return true if cancelled
         */
        boolean isCancelled();

        /**
         * Cancel this task.
         */
        void cancel();
    }
}
