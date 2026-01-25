package com.argonathsystems.framework.accessorapi.thread;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;

/**
 * Executor for running code on the main game loop thread in a thread-safe manner.
 * Critical for ECS architectures like Hytale where entity operations must be synchronized.
 */
public interface WorldExecutor {
    
    /**
     * execute a task on the main server thread.
     * Uses a CompletableFuture to return result or handle implementation execution.
     */
    <T> CompletableFuture<T> execute(Callable<T> task);
    
    /**
     * Execute a void task on the main server thread.
     */
    CompletableFuture<Void> execute(Runnable task);
    
    /**
     * Check if the current thread is the main thread.
     */
    boolean isMainThread();
}
