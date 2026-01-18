package com.argonathsystems.framework.accessorapi.event;

import java.util.UUID;

public class DialogueEvent extends PlayerEvent {
    private final UUID npcId;
    private final String dialogueId;
    
    public DialogueEvent(UUID playerId, UUID npcId, String dialogueId) {
        super(playerId);
        this.npcId = npcId;
        this.dialogueId = dialogueId;
    }
    
    public UUID getNpcId() {
        return npcId;
    }
    
    public String getDialogueId() {
        return dialogueId;
    }
}
