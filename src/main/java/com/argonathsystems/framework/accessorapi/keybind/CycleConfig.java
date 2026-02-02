package com.argonathsystems.framework.accessorapi.keybind;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Configuration model for the cycling keybind system.
 * 
 * <p>This configuration defines which hotbar slots are used for cycling,
 * what actions are available in each cycle, and feedback settings.</p>
 * 
 * <h2>Example YAML</h2>
 * <pre>{@code
 * cycling:
 *   enabled: true
 *   
 *   slots:
 *     slot_6:  # Key "7"
 *       enabled: true
 *       id: "quest_cycle"
 *       display_name: "Quest Actions"
 *       actions:
 *         - type: command
 *           value: "/quest journal"
 *           display: "📜 Quest Journal"
 *     slot_9:  # Key "0"
 *       enabled: true
 *       id: "utility_cycle"
 *       display_name: "Utilities"
 *       actions:
 *         - type: command
 *           value: "/settings"
 *           display: "⚙️ Settings"
 *   
 *   feedback:
 *     type: actionbar
 *     show_next: true
 *     format: "&e[Cycle] &f{current} &7→ &8{next}"
 *     sound:
 *       enabled: true
 *       sound_id: "ui.click"
 *   
 *   advanced:
 *     double_tap_ms: 300
 *     cooldown_ms: 100
 * }</pre>
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since SF-ARCHITECTURE-028
 */
public record CycleConfig(
    boolean enabled,
    Map<Integer, SlotConfig> slots,
    FeedbackConfig feedback,
    AdvancedConfig advanced
) {
    
    /**
     * Default configuration.
     */
    public static CycleConfig defaults() {
        return new CycleConfig(
            true,
            Map.of(),
            FeedbackConfig.defaults(),
            AdvancedConfig.defaults()
        );
    }
    
    /**
     * Get enabled slot indices.
     */
    public Set<Integer> getEnabledSlots() {
        return slots.entrySet().stream()
            .filter(e -> e.getValue().enabled())
            .map(Map.Entry::getKey)
            .collect(java.util.stream.Collectors.toSet());
    }
    
    /**
     * Check if a slot is enabled.
     */
    public boolean isSlotEnabled(int slotIndex) {
        SlotConfig config = slots.get(slotIndex);
        return config != null && config.enabled();
    }
    
    /**
     * Get slot config.
     */
    public SlotConfig getSlotConfig(int slotIndex) {
        return slots.get(slotIndex);
    }
    
    /**
     * Configuration for a single slot.
     */
    public record SlotConfig(
        boolean enabled,
        String id,
        String displayName,
        String permission,
        List<ActionConfig> actions
    ) {
        public static SlotConfig disabled() {
            return new SlotConfig(false, "", "", null, List.of());
        }
        
        /**
         * Convert to CycleGroup.
         */
        public CycleGroup toCycleGroup(int slotIndex) {
            List<CycleAction> cycleActions = actions.stream()
                .map(ActionConfig::toCycleAction)
                .toList();
            
            return new CycleGroup(id, displayName, cycleActions, permission, slotIndex);
        }
    }
    
    /**
     * Configuration for a single action.
     */
    public record ActionConfig(
        String type,
        String value,
        String display,
        String icon
    ) {
        /**
         * Convert to CycleAction.
         */
        public CycleAction toCycleAction() {
            CycleAction.ActionType actionType = switch (type.toLowerCase()) {
                case "command" -> CycleAction.ActionType.COMMAND;
                case "menu", "ui" -> CycleAction.ActionType.MENU;
                case "handler" -> CycleAction.ActionType.HANDLER;
                default -> throw new IllegalArgumentException("Unknown action type: " + type);
            };
            
            return new CycleAction(actionType, value, display, icon);
        }
    }
    
    /**
     * Feedback configuration.
     */
    public record FeedbackConfig(
        FeedbackType type,
        boolean showNext,
        String format,
        SoundConfig sound
    ) {
        public static FeedbackConfig defaults() {
            return new FeedbackConfig(
                FeedbackType.ACTIONBAR,
                true,
                "&e[Cycle] &f{current} &7→ &8{next}",
                SoundConfig.defaults()
            );
        }
    }
    
    /**
     * Type of feedback to show.
     */
    public enum FeedbackType {
        /** Show in action bar (above hotbar) */
        ACTIONBAR,
        /** Show in chat */
        CHAT,
        /** Show as title */
        TITLE,
        /** Show as toast notification (HyUI) */
        TOAST,
        /** No visual feedback */
        NONE
    }
    
    /**
     * Sound configuration.
     */
    public record SoundConfig(
        boolean enabled,
        String soundId,
        float volume,
        float pitch
    ) {
        public static SoundConfig defaults() {
            return new SoundConfig(true, "ui.click", 0.5f, 1.2f);
        }
    }
    
    /**
     * Advanced configuration options.
     */
    public record AdvancedConfig(
        long doubleTapMs,
        long cooldownMs,
        boolean resetOnDisconnect,
        boolean persistPosition
    ) {
        public static AdvancedConfig defaults() {
            return new AdvancedConfig(300, 100, true, false);
        }
    }
    
    /**
     * Builder for CycleConfig.
     */
    public static class Builder {
        private boolean enabled = true;
        private Map<Integer, SlotConfig> slots = new java.util.HashMap<>();
        private FeedbackConfig feedback = FeedbackConfig.defaults();
        private AdvancedConfig advanced = AdvancedConfig.defaults();
        
        public Builder enabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        
        public Builder slot(int slotIndex, SlotConfig config) {
            this.slots.put(slotIndex, config);
            return this;
        }
        
        public Builder feedback(FeedbackConfig feedback) {
            this.feedback = feedback;
            return this;
        }
        
        public Builder advanced(AdvancedConfig advanced) {
            this.advanced = advanced;
            return this;
        }
        
        public CycleConfig build() {
            return new CycleConfig(enabled, Map.copyOf(slots), feedback, advanced);
        }
    }
    
    public static Builder builder() {
        return new Builder();
    }
}
