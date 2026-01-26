package com.argonathsystems.framework.accessorapi;

import java.io.InputStream;
import java.util.Optional;

/**
 * Accessor for asset-related operations.
 * 
 * <p>Provides platform-agnostic access to game assets like textures, models, etc.
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 */
public interface AssetAccessor {

    /**
     * Get an asset as an input stream.
     * 
     * @param path Path to the asset (e.g. "textures/blocks/stone.png")
     * @return Optional InputStream of the asset, empty if not found
     */
    Optional<InputStream> getAsset(String path);
}
