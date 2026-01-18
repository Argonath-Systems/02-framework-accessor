package com.argonathsystems.framework.accessorapi;

import java.util.concurrent.atomic.AtomicReference;

/**
 * Static registry for accessing the AccessorProvider.
 * This is the Service Locator for the LordOfTheTales framework.
 */
public class AccessorRegistry {
    private static final AtomicReference<AccessorProvider> providerRef = new AtomicReference<>();

    /**
     * Registers the platform provider.
     * @param provider The provider implementation.
     */
    public static void registerProvider(AccessorProvider provider) {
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
            throw new IllegalStateException("AccessorProvider not registered! Platform adapter failed to initialize.");
        }
        return provider;
    }
}
