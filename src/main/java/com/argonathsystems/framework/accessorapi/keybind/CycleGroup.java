package com.argonathsystems.framework.accessorapi.keybind;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * A group of actions that cycle together on a single hotbar slot.
 * 
 * <p>Each cycle group is assigned to a specific hotbar slot and contains
 * a list of actions that the player cycles through when pressing that key.</p>
 * 
 * <h2>Example Configuration</h2>
 * <pre>{@code
 * slots:
 *   slot_9:  # Key "0"
 *     id: "quest_cycle"
 *     display_name: "Quest Actions"
 *     permission: null  # Available to all
 *     actions:
 *       - { type: command, value: "/quest journal", display: "📜 Journal" }
 *       - { type: command, value: "/quest log", display: "📋 Log" }
 * }</pre>
 * 
 * @param id Unique identifier for this cycle group
 * @param displayName Human-readable name shown in feedback
 * @param actions List of actions in the cycle (order matters)
 * @param permission Optional permission required to use this cycle (null = all players)
 * @param slotIndex The hotbar slot index this group is assigned to (0-9)
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since SF-ARCHITECTURE-028
 */
public record CycleGroup(
    String id,
    String displayName,
    List<CycleAction> actions,
    String permission,
    int slotIndex
) {
    
    /**
     * Construct a CycleGroup with validation.
     */
    public CycleGroup {
        Objects.requireNonNull(id, "id cannot be null");
        Objects.requireNonNull(actions, "actions cannot be null");
        if (id.isBlank()) {
            throw new IllegalArgumentException("id cannot be blank");
        }
        if (actions.isEmpty()) {
            throw new IllegalArgumentException("actions cannot be empty");
        }
        if (slotIndex < 0 || slotIndex > 9) {
            throw new IllegalArgumentException("slotIndex must be 0-9, got: " + slotIndex);
        }
        if (displayName == null || displayName.isBlank()) {
            displayName = id;
        }
        // Make actions immutable
        actions = Collections.unmodifiableList(List.copyOf(actions));
    }
    
    /**
     * Create a builder for CycleGroup.
     */
    public static Builder builder(String id) {
        return new Builder(id);
    }
    
    /**
     * Get the action at a specific index, wrapping around if needed.
     * 
     * @param index The index (can be any int, will wrap)
     * @return The action at that position
     */
    public CycleAction getActionAt(int index) {
        int wrappedIndex = Math.floorMod(index, actions.size());
        return actions.get(wrappedIndex);
    }
    
    /**
     * Get the number of actions in this cycle.
     */
    public int size() {
        return actions.size();
    }
    
    /**
     * Check if this cycle requires a permission.
     */
    public boolean hasPermission() {
        return permission != null && !permission.isBlank();
    }
    
    /**
     * Check if this is a single-action cycle (no cycling needed, instant execute).
     */
    public boolean isSingleAction() {
        return actions.size() == 1;
    }
    
    /**
     * Builder for CycleGroup.
     */
    public static class Builder {
        private final String id;
        private String displayName;
        private List<CycleAction> actions = List.of();
        private String permission;
        private int slotIndex = 9; // Default to "0" key
        
        private Builder(String id) {
            this.id = id;
        }
        
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        
        public Builder actions(List<CycleAction> actions) {
            this.actions = actions;
            return this;
        }
        
        public Builder actions(CycleAction... actions) {
            this.actions = List.of(actions);
            return this;
        }
        
        public Builder permission(String permission) {
            this.permission = permission;
            return this;
        }
        
        public Builder slotIndex(int slotIndex) {
            this.slotIndex = slotIndex;
            return this;
        }
        
        /**
         * Set slot by key (1-0, where 0 = 10th slot).
         */
        public Builder key(int key) {
            if (key == 0) {
                this.slotIndex = 9;
            } else if (key >= 1 && key <= 9) {
                this.slotIndex = key - 1;
            } else {
                throw new IllegalArgumentException("Key must be 0-9, got: " + key);
            }
            return this;
        }
        
        public CycleGroup build() {
            return new CycleGroup(id, displayName, actions, permission, slotIndex);
        }
    }
}
