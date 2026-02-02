/**
 * Cycling keybind system for hotbar slot command binding.
 * 
 * <p>This package provides a configurable system that hijacks hotbar slots
 * (keys 7, 8, 9, 0 by default) to cycle through registered commands or
 * menu actions. Each slot can have its own independent cycle.</p>
 * 
 * <h2>Architecture Overview</h2>
 * <pre>
 * ┌─────────────────────────────────────────────────────────────────────┐
 * │                        Cycling Keybind System                        │
 * ├─────────────────────────────────────────────────────────────────────┤
 * │                                                                       │
 * │  [Player Key Press]                                                  │
 * │         ↓                                                             │
 * │  [SyncInteractionChains Packet]  (ID 290)                           │
 * │         ↓                                                             │
 * │  [HytaleCyclingPacketFilter]     (Adapter Layer)                    │
 * │         ↓                                                             │
 * │  ┌──────────────────────────────────────────────────────────┐       │
 * │  │              CyclingKeybindService                        │       │
 * │  │  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐      │       │
 * │  │  │ CycleConfig │  │ CycleState  │  │ CycleGroup  │      │       │
 * │  │  │  (YAML)     │  │ (Per-Player)│  │  (Actions)  │      │       │
 * │  │  └─────────────┘  └─────────────┘  └─────────────┘      │       │
 * │  └──────────────────────────────────────────────────────────┘       │
 * │         ↓                                                             │
 * │  ┌──────────────────────────────────────────────────────────┐       │
 * │  │              Action Executor                              │       │
 * │  │  - CommandAccessor (commands)                            │       │
 * │  │  - UIAccessor (menus)                                    │       │
 * │  │  - Handler Registry (custom handlers)                    │       │
 * │  └──────────────────────────────────────────────────────────┘       │
 * │         ↓                                                             │
 * │  [SetActiveSlot Packet]  (ID 177)  ← Prevents client desync         │
 * │                                                                       │
 * └─────────────────────────────────────────────────────────────────────┘
 * </pre>
 * 
 * <h2>Key Classes</h2>
 * <ul>
 *   <li>{@link CycleAction} - Single action in a cycle (command, menu, or handler)</li>
 *   <li>{@link CycleGroup} - Group of actions assigned to a slot</li>
 *   <li>{@link CycleState} - Per-player, per-slot cycling state</li>
 *   <li>{@link CycleConfig} - YAML configuration model</li>
 *   <li>{@link CyclingKeybindService} - Main service interface</li>
 * </ul>
 * 
 * <h2>Usage Example</h2>
 * <pre>{@code
 * // Get the service
 * CyclingKeybindService service = AccessorRegistry.get(InputAccessor.class)
 *     .getCyclingService();
 * 
 * // Register a custom handler
 * service.registerHandler("mount.summon_last", playerId -> {
 *     mountService.summonLastMount(playerId);
 * });
 * 
 * // Programmatically register a cycle
 * service.registerCycleGroup(CycleGroup.builder("combat")
 *     .slotIndex(7)  // Key "8"
 *     .displayName("Combat Actions")
 *     .actions(
 *         CycleAction.command("/ability 1", "⚔️ Strike"),
 *         CycleAction.command("/ability 2", "🛡️ Block"),
 *         CycleAction.handler("ability.heal", "💚 Heal")
 *     )
 *     .build());
 * }</pre>
 * 
 * <h2>Configuration (keybind-cycling.yml)</h2>
 * <pre>{@code
 * cycling:
 *   enabled: true
 *   slots:
 *     slot_9:  # Key "0"
 *       enabled: true
 *       id: "utility"
 *       actions:
 *         - type: command
 *           value: "/quest journal"
 *           display: "📜 Quest Journal"
 *         - type: menu
 *           value: "settings"
 *           display: "⚙️ Settings"
 *   feedback:
 *     type: actionbar
 *     format: "&e[Cycle] &f{current} &7→ &8{next}"
 * }</pre>
 * 
 * @author Argonath Systems Team
 * @version 1.0.0
 * @since SF-ARCHITECTURE-028
 * @see <a href="../../../../../../../../../00-Argonath-Specifications/SF-ARCHITECTURE-028-hotbar-keybind-cycling-system.md">Specification</a>
 */
package com.argonathsystems.framework.accessorapi.keybind;
