package com.argonathsystems.framework.accessorapi;

import java.util.concurrent.atomic.AtomicReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Static registry for accessing the AccessorProvider.
 * This is the Service Locator for the LordOfTheTales framework.
 */
public class AccessorRegistry {
    private static final Logger LOGGER = LoggerFactory.getLogger(AccessorRegistry.class);
    private static final AtomicReference<AccessorProvider> providerRef = new AtomicReference<>();

    /**
     * Private constructor to prevent instantiation.
     */
    private AccessorRegistry() {
        // Utility class
    }

    /**
     * Registers the platform provider.
     * @param provider The provider implementation.
     */
    public static void registerProvider(AccessorProvider provider) {
        LOGGER.info("Registering AccessorProvider: {}", provider);
        providerRef.set(provider);
    }
    
    /**
     * Gets the registered provider.
     * @return The provider.
     * @throws IllegalStateException If no provider is registered.
     */
    public static AccessorProvider getProvider() {
        AccessorProvider provider = providerRef.get();
        if (provider == null) {
            String msg = "AccessorProvider not registered! Platform adapter failed to initialize.";
            LOGGER.error(msg);
            throw new IllegalStateException(msg);
        }
        return provider;
    }
    
    /**
     * Resets the provider reference (for testing purposes only).
     * 
     * <p>This method should only be used in test environments to clean up
     * between test cases. Using this in production code may lead to
     * undefined behavior.
     */
    public static void reset() {
        LOGGER.debug("Resetting AccessorProvider");
        providerRef.set(null);
    }
}
