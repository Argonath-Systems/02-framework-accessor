package com.argonathsystems.framework.accessorapi.dto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("PlayerData Tests")
class PlayerDataTest {

    @Nested
    @DisplayName("Health calculations")
    class HealthTests {

        @Test
        @DisplayName("Should detect full health")
        void shouldDetectFullHealth() {
            var player = new PlayerData(UUID.randomUUID(), "TestPlayer", 100, 100);
            assertThat(player.isFullHealth()).isTrue();
        }

        @Test
        @DisplayName("Should detect not full health")
        void shouldDetectNotFullHealth() {
            var player = new PlayerData(UUID.randomUUID(), "TestPlayer", 50, 100);
            assertThat(player.isFullHealth()).isFalse();
        }

        @Test
        @DisplayName("Should detect dead player")
        void shouldDetectDead() {
            var player = new PlayerData(UUID.randomUUID(), "TestPlayer", 0, 100);
            assertThat(player.isDead()).isTrue();
        }

        @Test
        @DisplayName("Should calculate health percentage")
        void shouldCalculateHealthPercent() {
            var player = new PlayerData(UUID.randomUUID(), "TestPlayer", 75, 100);
            assertThat(player.healthPercent()).isEqualTo(0.75);
        }

        @Test
        @DisplayName("Should handle zero max health")
        void shouldHandleZeroMaxHealth() {
            var player = new PlayerData(UUID.randomUUID(), "TestPlayer", 0, 0);
            assertThat(player.healthPercent()).isEqualTo(0.0);
        }
    }
}
