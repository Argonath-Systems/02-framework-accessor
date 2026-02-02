package com.argonathsystems.framework.accessorapi.keybind;

import java.util.UUID;

/**
 * Tracks per-player cycling state for a specific hotbar slot.
 * 
 * <p>Each player maintains independent state for each active cycle slot,
 * allowing them to be at different positions in different cycles.</p>
 * 
 * <h2>State Lifecycle</h2>
 * <ol>
 *   <li>Created when player first presses a cycle slot</li>
 *   <li>Updated on each press (advance index, update timestamp)</li>
 *   <li>Optionally persisted across sessions</li>
 *   <li>Reset on group change or explicit reset command</li>
 * </ol>
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since SF-ARCHITECTURE-028
 */
public class CycleState {
    
    private final UUID playerId;
    private final int slotIndex;
    
    private int currentIndex;
    private long lastPressTime;
    private String currentGroupId;
    
    /**
     * Create a new cycle state for a player and slot.
     * 
     * @param playerId The player's UUID
     * @param slotIndex The hotbar slot index (0-9)
     * @param groupId The initial group ID
     */
    public CycleState(UUID playerId, int slotIndex, String groupId) {
        this.playerId = playerId;
        this.slotIndex = slotIndex;
        this.currentIndex = 0;
        this.lastPressTime = 0;
        this.currentGroupId = groupId;
    }
    
    /**
     * Get the player this state belongs to.
     */
    public UUID getPlayerId() {
        return playerId;
    }
    
    /**
     * Get the slot index this state is for.
     */
    public int getSlotIndex() {
        return slotIndex;
    }
    
    /**
     * Get the current position in the cycle.
     */
    public int getCurrentIndex() {
        return currentIndex;
    }
    
    /**
     * Get the timestamp of the last key press.
     */
    public long getLastPressTime() {
        return lastPressTime;
    }
    
    /**
     * Get the current group ID.
     */
    public String getCurrentGroupId() {
        return currentGroupId;
    }
    
    /**
     * Advance to the next action in the cycle.
     * 
     * @param group The cycle group to advance within
     * @return The new current action
     */
    public CycleAction advance(CycleGroup group) {
        currentIndex = (currentIndex + 1) % group.size();
        lastPressTime = System.currentTimeMillis();
        return group.getActionAt(currentIndex);
    }
    
    /**
     * Get the current action without advancing.
     * 
     * @param group The cycle group
     * @return The current action
     */
    public CycleAction getCurrent(CycleGroup group) {
        return group.getActionAt(currentIndex);
    }
    
    /**
     * Get the next action (what will be selected after advance).
     * 
     * @param group The cycle group
     * @return The next action
     */
    public CycleAction getNext(CycleGroup group) {
        int nextIndex = (currentIndex + 1) % group.size();
        return group.getActionAt(nextIndex);
    }
    
    /**
     * Get the previous action.
     * 
     * @param group The cycle group
     * @return The previous action
     */
    public CycleAction getPrevious(CycleGroup group) {
        int prevIndex = Math.floorMod(currentIndex - 1, group.size());
        return group.getActionAt(prevIndex);
    }
    
    /**
     * Check if the last press was within the double-tap threshold.
     * 
     * @param thresholdMs The threshold in milliseconds
     * @return true if this is a double-tap
     */
    public boolean isDoubleTap(long thresholdMs) {
        return System.currentTimeMillis() - lastPressTime < thresholdMs;
    }
    
    /**
     * Reset the cycle to the first action.
     */
    public void reset() {
        currentIndex = 0;
        lastPressTime = 0;
    }
    
    /**
     * Go to a specific index in the cycle.
     * 
     * @param index The index to go to (will wrap)
     * @param groupSize The size of the current group
     */
    public void goTo(int index, int groupSize) {
        currentIndex = Math.floorMod(index, groupSize);
        lastPressTime = System.currentTimeMillis();
    }
    
    /**
     * Go to the previous action.
     * 
     * @param group The cycle group
     * @return The new current action
     */
    public CycleAction goBack(CycleGroup group) {
        currentIndex = Math.floorMod(currentIndex - 1, group.size());
        lastPressTime = System.currentTimeMillis();
        return group.getActionAt(currentIndex);
    }
    
    /**
     * Switch to a different cycle group, resetting position.
     * 
     * @param newGroupId The new group ID
     */
    public void switchGroup(String newGroupId) {
        this.currentGroupId = newGroupId;
        this.currentIndex = 0;
        this.lastPressTime = 0;
    }
    
    /**
     * Update the last press time without advancing.
     * Used for double-tap detection reset.
     */
    public void touch() {
        this.lastPressTime = System.currentTimeMillis();
    }
    
    @Override
    public String toString() {
        return String.format("CycleState[player=%s, slot=%d, index=%d, group=%s]",
            playerId.toString().substring(0, 8), slotIndex, currentIndex, currentGroupId);
    }
}
