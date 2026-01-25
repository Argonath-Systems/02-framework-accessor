package com.argonathsystems.framework.accessorapi;

import java.util.UUID;

/**
 * Accessor for sending notifications/toasts.
 */
public interface NotificationAccessor {
    
    /**
     * Send a simple notification.
     */
    void sendNotification(UUID playerId, String title, String message);
    
    /**
     * Send a notification with an icon/type.
     * @param type e.g., "INFO", "WARNING", "ACHIEVEMENT"
     */
    void sendNotification(UUID playerId, String title, String message, String type);
}
