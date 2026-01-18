package com.argonathsystems.framework.accessorapi.dto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("ItemData Tests")
class ItemDataTest {

    @Test
    @DisplayName("Should create simple item")
    void shouldCreateSimpleItem() {
        var item = new ItemData("minecraft:diamond", 64);
        
        assertThat(item.itemId()).isEqualTo("minecraft:diamond");
        assertThat(item.amount()).isEqualTo(64);
        assertThat(item.hasDurability()).isFalse();
    }

    @Test
    @DisplayName("Should detect durability")
    void shouldDetectDurability() {
        var item = new ItemData(UUID.randomUUID(), "minecraft:sword", 1, 100, 200, Map.of());
        
        assertThat(item.hasDurability()).isTrue();
        assertThat(item.isDamaged()).isTrue();
        assertThat(item.durabilityPercent()).isEqualTo(0.5);
    }

    @Test
    @DisplayName("Should match item type")
    void shouldMatchItemType() {
        var item = new ItemData("minecraft:diamond", 1);
        
        assertThat(item.isType("minecraft:diamond")).isTrue();
        assertThat(item.isType("minecraft:gold")).isFalse();
    }

    @Test
    @DisplayName("Should create copy with new amount")
    void shouldCreateCopyWithNewAmount() {
        var item = new ItemData("minecraft:diamond", 64);
        var copy = item.withAmount(32);
        
        assertThat(copy.amount()).isEqualTo(32);
        assertThat(copy.itemId()).isEqualTo(item.itemId());
        assertThat(copy.instanceId()).isEqualTo(item.instanceId());
    }
}
