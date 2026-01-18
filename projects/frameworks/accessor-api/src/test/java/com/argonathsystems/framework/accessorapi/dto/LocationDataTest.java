package com.argonathsystems.framework.accessorapi.dto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

@DisplayName("LocationData Tests")
class LocationDataTest {

    @Nested
    @DisplayName("Distance calculations")
    class DistanceTests {

        @Test
        @DisplayName("Should calculate distance in same world")
        void shouldCalculateDistance() {
            var loc1 = new LocationData("world", 0, 0, 0);
            var loc2 = new LocationData("world", 3, 4, 0);
            
            assertThat(loc1.distance(loc2)).isCloseTo(5.0, within(0.001));
        }

        @Test
        @DisplayName("Should return -1 for different worlds")
        void shouldReturnNegativeForDifferentWorlds() {
            var loc1 = new LocationData("world1", 0, 0, 0);
            var loc2 = new LocationData("world2", 3, 4, 0);
            
            assertThat(loc1.distance(loc2)).isEqualTo(-1);
        }

        @Test
        @DisplayName("Should calculate horizontal distance")
        void shouldCalculateHorizontalDistance() {
            var loc1 = new LocationData("world", 0, 0, 0);
            var loc2 = new LocationData("world", 3, 100, 4);
            
            assertThat(loc1.distanceHorizontal(loc2)).isCloseTo(5.0, within(0.001));
        }
    }

    @Nested
    @DisplayName("Location operations")
    class OperationTests {

        @Test
        @DisplayName("Should add offset to location")
        void shouldAddOffset() {
            var loc = new LocationData("world", 10, 20, 30);
            var result = loc.add(5, -5, 10);
            
            assertThat(result.x()).isEqualTo(15);
            assertThat(result.y()).isEqualTo(15);
            assertThat(result.z()).isEqualTo(40);
            assertThat(result.world()).isEqualTo("world");
        }

        @Test
        @DisplayName("Should convert to block coordinates")
        void shouldConvertToBlock() {
            var loc = new LocationData("world", 10.7, 20.3, 30.9);
            var block = loc.toBlock();
            
            assertThat(block.x()).isEqualTo(10);
            assertThat(block.y()).isEqualTo(20);
            assertThat(block.z()).isEqualTo(30);
        }
    }
}
