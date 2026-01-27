package com.argonathsystems.framework.accessorapi.ui;

import java.util.Map;

/**
 * Type-safe HUD layout data.
 * 
 * <p>Replaces {@code Map<String, Object>} for HUD layout updates.
 * 
 * @param elements Map of HUD element IDs to their positions
 * 
 * @author Argonath Systems Team
 * @version 2.0.0
 * @since 2.0.0
 */
public record HudLayoutData(
    Map<String, HudElementPosition> elements
) {
    /**
     * Position and visibility of a HUD element.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     * @param width Element width
     * @param height Element height
     * @param anchor Anchor point (e.g., "top-left", "center")
     * @param visible Whether element is visible
     */
    public record HudElementPosition(
        int x, 
        int y, 
        int width, 
        int height,
        String anchor,
        boolean visible
    ) {}
}
